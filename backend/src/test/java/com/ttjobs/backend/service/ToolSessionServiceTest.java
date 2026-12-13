package com.ttjobs.backend.service;

import com.ttjobs.backend.dto.tool.ToolSessionRequest;
import com.ttjobs.backend.dto.tool.ToolSessionResponse;
import com.ttjobs.backend.entity.User;
import com.ttjobs.backend.entity.UserToolSession;
import com.ttjobs.backend.repository.UserToolSessionRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ToolSessionServiceTest {

    @Mock
    private AuthContextService authContextService;

    @Mock
    private UserToolSessionRepository userToolSessionRepository;

    @InjectMocks
    private ToolSessionService toolSessionService;

    @Test
    void saveSession_shouldTrimSlugAndPruneHistoryBeyondTwentyEntries() {
        User user = user(1L);
        ToolSessionRequest request = new ToolSessionRequest();
        request.setToolSlug("  gross-net ");
        request.setInputJson("{\"gross\":20000000}");
        request.setResultJson("{\"net\":17500000}");

        UserToolSession saved = session(100L, user, "gross-net");
        saved.setInputJson(request.getInputJson());
        saved.setResultJson(request.getResultJson());

        List<UserToolSession> history = new ArrayList<>();
        for (long i = 1; i <= 22; i++) {
            history.add(session(i, user, "gross-net"));
        }

        when(authContextService.requireCurrentUser()).thenReturn(user);
        when(userToolSessionRepository.save(any(UserToolSession.class))).thenReturn(saved);
        when(userToolSessionRepository.findByUserIdAndToolSlugOrderByCreatedAtDesc(1L, "gross-net"))
                .thenReturn(history);

        ToolSessionResponse response = toolSessionService.saveSession(request);

        assertEquals(100L, response.getId());
        assertEquals("gross-net", response.getToolSlug());
        verify(userToolSessionRepository, times(2)).delete(any(UserToolSession.class));
    }

    @Test
    void getMySessions_shouldQueryAllOrBySlugDependingOnFilter() {
        User user = user(1L);
        when(authContextService.requireCurrentUser()).thenReturn(user);
        when(userToolSessionRepository.findByUserIdOrderByCreatedAtDesc(1L))
                .thenReturn(List.of(session(1L, user, "mbti")));
        when(userToolSessionRepository.findByUserIdAndToolSlugOrderByCreatedAtDesc(1L, "mbti"))
                .thenReturn(List.of(session(1L, user, "mbti")));

        assertEquals(1, toolSessionService.getMySessions(null).size());
        assertEquals(1, toolSessionService.getMySessions(" mbti ").size());
    }

    @Test
    void deleteMySession_shouldRejectMissingOrForeignSessionAndDeleteOwnSession() {
        User owner = user(1L);
        User other = user(2L);
        when(authContextService.requireCurrentUser()).thenReturn(owner);

        when(userToolSessionRepository.findById(999L)).thenReturn(Optional.empty());
        ResponseStatusException notFound = assertThrows(
                ResponseStatusException.class,
                () -> toolSessionService.deleteMySession(999L)
        );
        assertEquals(404, notFound.getStatusCode().value());

        UserToolSession foreign = session(50L, other, "mbti");
        when(userToolSessionRepository.findById(50L)).thenReturn(Optional.of(foreign));
        ResponseStatusException forbidden = assertThrows(
                ResponseStatusException.class,
                () -> toolSessionService.deleteMySession(50L)
        );
        assertEquals(403, forbidden.getStatusCode().value());

        UserToolSession own = session(51L, owner, "mbti");
        when(userToolSessionRepository.findById(51L)).thenReturn(Optional.of(own));
        toolSessionService.deleteMySession(51L);
        verify(userToolSessionRepository).delete(own);
    }

    private User user(Long id) {
        User u = new User();
        u.setId(id);
        return u;
    }

    private UserToolSession session(Long id, User user, String slug) {
        UserToolSession s = new UserToolSession();
        s.setId(id);
        s.setUser(user);
        s.setToolSlug(slug);
        s.setInputJson("{}");
        s.setResultJson("{}");
        s.setCreatedAt(LocalDateTime.now());
        return s;
    }
}
