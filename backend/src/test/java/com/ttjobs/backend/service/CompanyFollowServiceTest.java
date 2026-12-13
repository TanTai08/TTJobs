package com.ttjobs.backend.service;

import com.ttjobs.backend.dto.company.CompanyFollowStatusDTO;
import com.ttjobs.backend.entity.Company;
import com.ttjobs.backend.entity.CompanyFollow;
import com.ttjobs.backend.entity.Job;
import com.ttjobs.backend.entity.User;
import com.ttjobs.backend.repository.CompanyFollowRepository;
import com.ttjobs.backend.repository.CompanyRepository;
import com.ttjobs.backend.repository.JobRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CompanyFollowServiceTest {

    @Mock
    private CompanyFollowRepository companyFollowRepository;

    @Mock
    private CompanyRepository companyRepository;

    @Mock
    private JobRepository jobRepository;

    @Mock
    private NotificationService notificationService;

    @Mock
    private AuthContextService authContextService;

    @InjectMocks
    private CompanyFollowService companyFollowService;

    @Test
    void followCompany_shouldRejectNonCandidate() {
        User recruiter = user(2L, User.Role.RECRUITER);
        when(authContextService.requireCurrentUser()).thenReturn(recruiter);

        ResponseStatusException ex = assertThrows(
                ResponseStatusException.class,
                () -> companyFollowService.followCompany(10L)
        );

        assertEquals(403, ex.getStatusCode().value());
        verifyNoInteractions(companyFollowRepository);
    }

    @Test
    void followCompany_shouldSaveFollowAndReturnStatus_whenNotYetFollowed() {
        User candidate = user(1L, User.Role.CANDIDATE);
        Company company = company(10L, "Acme Tech");

        when(authContextService.requireCurrentUser()).thenReturn(candidate);
        when(companyRepository.findByIdAndDeletedAtIsNull(10L)).thenReturn(Optional.of(company));
        when(companyFollowRepository.existsByUserIdAndCompanyId(1L, 10L)).thenReturn(false, true);
        when(authContextService.getCurrentUserOptional()).thenReturn(Optional.of(candidate));
        when(companyFollowRepository.countByCompanyId(10L)).thenReturn(1L);

        CompanyFollowStatusDTO status = companyFollowService.followCompany(10L);

        verify(companyFollowRepository).save(any(CompanyFollow.class));
        assertEquals(10L, status.getCompanyId());
        assertEquals(1L, status.getFollowerCount());
        assertTrue(status.isFollowed());
    }

    @Test
    void unfollowCompany_shouldDeleteExistingFollowAndReturnUpdatedStatus() {
        User candidate = user(1L, User.Role.CANDIDATE);
        Company company = company(10L, "Acme Tech");
        CompanyFollow existing = new CompanyFollow();
        existing.setId(5L);
        existing.setUser(candidate);
        existing.setCompany(company);

        when(authContextService.requireCurrentUser()).thenReturn(candidate);
        when(companyRepository.findByIdAndDeletedAtIsNull(10L)).thenReturn(Optional.of(company));
        when(companyFollowRepository.findByUserIdAndCompanyId(1L, 10L)).thenReturn(Optional.of(existing));
        when(authContextService.getCurrentUserOptional()).thenReturn(Optional.of(candidate));
        when(companyFollowRepository.countByCompanyId(10L)).thenReturn(0L);
        when(companyFollowRepository.existsByUserIdAndCompanyId(1L, 10L)).thenReturn(false);

        CompanyFollowStatusDTO status = companyFollowService.unfollowCompany(10L);

        verify(companyFollowRepository).delete(existing);
        assertFalse(status.isFollowed());
        assertEquals(0L, status.getFollowerCount());
    }

    @Test
    void notifyFollowersAboutNewJob_shouldNotifyOnlyForOpenJobs() {
        Company company = company(10L, "Acme Tech");
        User follower = user(3L, User.Role.CANDIDATE);

        Job draftJob = new Job();
        draftJob.setId(100L);
        draftJob.setCompany(company);
        draftJob.setTitle("Draft Engineer");
        draftJob.setStatus("draft");
        companyFollowService.notifyFollowersAboutNewJob(draftJob);
        verifyNoInteractions(notificationService);

        Job openJob = new Job();
        openJob.setId(101L);
        openJob.setCompany(company);
        openJob.setTitle("Java Backend");
        openJob.setStatus("open");

        CompanyFollow follow = new CompanyFollow();
        follow.setUser(follower);
        follow.setCompany(company);
        when(companyFollowRepository.findByCompanyId(10L)).thenReturn(List.of(follow));

        companyFollowService.notifyFollowersAboutNewJob(openJob);

        verify(notificationService).createNotification(
                eq(follower),
                any(String.class),
                eq("Acme Tech đang tuyển Java Backend."),
                eq("company_job"),
                eq("/jobs/101")
        );
        verify(companyFollowRepository, never()).save(any());
    }

    private User user(Long id, User.Role role) {
        User u = new User();
        u.setId(id);
        u.setRole(role);
        return u;
    }

    private Company company(Long id, String name) {
        Company c = new Company();
        c.setId(id);
        c.setName(name);
        return c;
    }
}
