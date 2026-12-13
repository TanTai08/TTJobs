package com.ttjobs.backend.service;

import com.ttjobs.backend.entity.Company;
import com.ttjobs.backend.entity.CompanyMember;
import com.ttjobs.backend.entity.User;
import com.ttjobs.backend.repository.CompanyMemberRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CompanyAuthorizationServiceTest {

    @Mock
    private AuthContextService authContextService;

    @Mock
    private CompanyMemberRepository companyMemberRepository;

    @InjectMocks
    private CompanyAuthorizationService authorizationService;

    @Test
    void canManageCompany_shouldAllowSystemAdminEvenForDeletedCompany() {
        User admin = user(1L, User.Role.ADMIN);
        Company deletedCompany = company(10L, null, LocalDateTime.now());
        when(authContextService.isAdmin(admin)).thenReturn(true);

        assertTrue(authorizationService.canManageCompany(admin, deletedCompany));
        assertTrue(authorizationService.canAdministerCompany(admin, deletedCompany));
        verifyNoInteractions(companyMemberRepository);
    }

    @Test
    void canManageCompany_shouldAllowCompanyCreator() {
        User creator = user(2L, User.Role.RECRUITER);
        Company company = company(20L, creator, null);
        when(authContextService.isAdmin(creator)).thenReturn(false);

        assertTrue(authorizationService.canManageCompany(creator, company));
        assertTrue(authorizationService.canAdministerCompany(creator, company));
        verifyNoInteractions(companyMemberRepository);
    }

    @Test
    void canManageAndAdminister_shouldRejectDeletedCompanyForNonAdmin() {
        User recruiter = user(3L, User.Role.RECRUITER);
        Company deleted = company(30L, recruiter, LocalDateTime.now());
        when(authContextService.isAdmin(recruiter)).thenReturn(false);

        assertFalse(authorizationService.canManageCompany(recruiter, deleted));
        assertFalse(authorizationService.canAdministerCompany(recruiter, deleted));
    }

    @Test
    void canManageCompany_shouldCheckMemberRolesForNonCreator() {
        User owner = user(1L, User.Role.RECRUITER);
        User recruiter = user(4L, User.Role.RECRUITER);
        Company company = company(40L, owner, null);

        when(authContextService.isAdmin(recruiter)).thenReturn(false);
        when(companyMemberRepository.existsByCompanyIdAndUserIdAndMemberRoleIn(
                40L, 4L, List.of(CompanyMember.MemberRole.RECRUITER, CompanyMember.MemberRole.ADMIN)
        )).thenReturn(true);
        when(companyMemberRepository.existsByCompanyIdAndUserIdAndMemberRoleIn(
                40L, 4L, List.of(CompanyMember.MemberRole.ADMIN)
        )).thenReturn(false);

        assertDoesNotThrow(() -> authorizationService.requireManageCompany(recruiter, company));

        ResponseStatusException ex = assertThrows(
                ResponseStatusException.class,
                () -> authorizationService.requireAdministerCompany(recruiter, company)
        );
        assertEquals(403, ex.getStatusCode().value());
    }

    @Test
    void requireManageCompany_shouldThrowForbidden_whenNotMember() {
        User owner = user(1L, User.Role.RECRUITER);
        User outsider = user(9L, User.Role.CANDIDATE);
        Company company = company(50L, owner, null);

        when(authContextService.isAdmin(outsider)).thenReturn(false);
        when(companyMemberRepository.existsByCompanyIdAndUserIdAndMemberRoleIn(
                50L, 9L, List.of(CompanyMember.MemberRole.RECRUITER, CompanyMember.MemberRole.ADMIN)
        )).thenReturn(false);

        ResponseStatusException ex = assertThrows(
                ResponseStatusException.class,
                () -> authorizationService.requireManageCompany(outsider, company)
        );
        assertEquals(403, ex.getStatusCode().value());
    }

    private User user(Long id, User.Role role) {
        User u = new User();
        u.setId(id);
        u.setRole(role);
        return u;
    }

    private Company company(Long id, User createdBy, LocalDateTime deletedAt) {
        Company c = new Company();
        c.setId(id);
        c.setName("TTJobs Corp");
        c.setCreatedBy(createdBy);
        c.setDeletedAt(deletedAt);
        return c;
    }
}
