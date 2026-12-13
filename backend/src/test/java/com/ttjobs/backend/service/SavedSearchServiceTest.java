package com.ttjobs.backend.service;

import com.ttjobs.backend.dto.savedsearch.SavedSearchDTO;
import com.ttjobs.backend.dto.savedsearch.SavedSearchRequest;
import com.ttjobs.backend.entity.Job;
import com.ttjobs.backend.entity.JobAlertHistory;
import com.ttjobs.backend.entity.SavedSearch;
import com.ttjobs.backend.entity.User;
import com.ttjobs.backend.repository.JobAlertHistoryRepository;
import com.ttjobs.backend.repository.JobRepository;
import com.ttjobs.backend.repository.SavedSearchRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SavedSearchServiceTest {

    @Mock
    private SavedSearchRepository savedSearchRepository;

    @Mock
    private JobRepository jobRepository;

    @Mock
    private JobAlertHistoryRepository jobAlertHistoryRepository;

    @Mock
    private AuthContextService authContextService;

    @Mock
    private NotificationService notificationService;

    @InjectMocks
    private SavedSearchService savedSearchService;

    @Test
    void create_shouldNormalizeFieldsAndDefaultFrequencyAndActive() {
        User candidate = user(1L);
        SavedSearchRequest request = new SavedSearchRequest();
        request.setName("  Backend Remote  ");
        request.setKeyword("  Java ");
        request.setLocation(" Ha Noi ");
        request.setSkills(List.of("Java", "Spring Boot"));

        when(authContextService.requireCurrentUser()).thenReturn(candidate);
        when(savedSearchRepository.save(any(SavedSearch.class))).thenAnswer(inv -> {
            SavedSearch s = inv.getArgument(0);
            s.setId(15L);
            return s;
        });

        SavedSearchDTO dto = savedSearchService.create(request);

        assertEquals(15L, dto.getId());
        assertEquals("Backend Remote", dto.getName());
        assertEquals("Java", dto.getKeyword());
        assertEquals("Ha Noi", dto.getLocation());
        assertEquals("DAILY", dto.getAlertFrequency());
        assertTrue(dto.getActive());
        assertEquals(List.of("Java", "Spring Boot"), dto.getSkills());
    }

    @Test
    void create_shouldThrowBadRequest_whenNameIsMissingOrBlank() {
        User candidate = user(1L);
        when(authContextService.requireCurrentUser()).thenReturn(candidate);

        SavedSearchRequest request = new SavedSearchRequest();
        request.setName("   ");

        ResponseStatusException ex = assertThrows(
                ResponseStatusException.class,
                () -> savedSearchService.create(request)
        );
        assertEquals(400, ex.getStatusCode().value());
    }

    @Test
    void delete_shouldThrowNotFoundOrDeleteOwnedSearch() {
        User candidate = user(1L);
        when(authContextService.requireCurrentUser()).thenReturn(candidate);
        when(savedSearchRepository.findByIdAndUserId(99L, 1L)).thenReturn(Optional.empty());

        ResponseStatusException ex = assertThrows(
                ResponseStatusException.class,
                () -> savedSearchService.delete(99L)
        );
        assertEquals(404, ex.getStatusCode().value());

        SavedSearch owned = new SavedSearch();
        owned.setId(20L);
        owned.setUser(candidate);
        when(savedSearchRepository.findByIdAndUserId(20L, 1L)).thenReturn(Optional.of(owned));

        savedSearchService.delete(20L);
        verify(savedSearchRepository).delete(owned);
    }

    @Test
    @SuppressWarnings("unchecked")
    void runAlerts_shouldNotifyOnlyForUnsentJobMatches() {
        User candidate = user(1L);
        SavedSearch search = new SavedSearch();
        search.setId(30L);
        search.setUser(candidate);
        search.setName("Java Alert");
        search.setKeyword("Java");
        search.setActive(true);

        Job alreadyNotified = new Job();
        alreadyNotified.setId(101L);
        alreadyNotified.setTitle("Old Java Role");

        Job newMatch = new Job();
        newMatch.setId(102L);
        newMatch.setTitle("Senior Java Developer");

        when(savedSearchRepository.findByActiveTrueOrderByUpdatedAtDesc()).thenReturn(List.of(search));
        when(jobRepository.findAll(any(Specification.class), any(Pageable.class)))
                .thenReturn(new PageImpl<>(List.of(alreadyNotified, newMatch)));
        when(jobAlertHistoryRepository.existsByUserIdAndSavedSearchIdAndJobId(1L, 30L, 101L)).thenReturn(true);
        when(jobAlertHistoryRepository.existsByUserIdAndSavedSearchIdAndJobId(1L, 30L, 102L)).thenReturn(false);

        int count = savedSearchService.runAlerts();

        assertEquals(1, count);
        verify(jobAlertHistoryRepository).save(any(JobAlertHistory.class));
        verify(notificationService).createNotification(
                eq(candidate),
                any(String.class),
                eq("Senior Java Developer"),
                eq("JOB_ALERT"),
                eq("/jobs?keyword=Java")
        );
    }

    private User user(Long id) {
        User u = new User();
        u.setId(id);
        return u;
    }
}
