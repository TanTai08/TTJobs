package com.ttjobs.backend.service;

import com.ttjobs.backend.dto.ai.AiNormalizeRequest;
import com.ttjobs.backend.dto.ai.AiSignalDTO;
import com.ttjobs.backend.entity.CandidateProfileSignal;
import com.ttjobs.backend.entity.Job;
import com.ttjobs.backend.entity.JobRequirementSignal;
import com.ttjobs.backend.entity.User;
import com.ttjobs.backend.repository.CandidateProfileSignalRepository;
import com.ttjobs.backend.repository.JobRepository;
import com.ttjobs.backend.repository.JobRequirementSignalRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AiNormalizeServiceTest {

    @Mock
    private AuthContextService authContextService;

    @Mock
    private CandidateProfileSignalRepository candidateProfileSignalRepository;

    @Mock
    private JobRequirementSignalRepository jobRequirementSignalRepository;

    @Mock
    private JobRepository jobRepository;

    @InjectMocks
    private AiNormalizeService aiNormalizeService;

    @Test
    void normalizeCv_shouldExtractRuleBasedSignalsFromUserCvFallback() {
        User user = new User();
        user.setId(7L);
        user.setCvText("Senior Backend Engineer\nSkills: Java, Spring Boot, SQL, Docker\nLocation: Hà Nội");

        when(authContextService.requireCurrentUser()).thenReturn(user);
        when(candidateProfileSignalRepository.save(any(CandidateProfileSignal.class))).thenAnswer(inv -> {
            CandidateProfileSignal saved = inv.getArgument(0);
            saved.setId(11L);
            return saved;
        });

        AiSignalDTO dto = aiNormalizeService.normalizeCv(null);

        assertEquals(11L, dto.getId());
        assertEquals(7L, dto.getOwnerId());
        assertEquals("backend developer", dto.getNormalizedTitle());
        assertEquals("senior", dto.getSeniority());
        assertTrue(dto.getSkills().contains("Java"));
        assertTrue(dto.getSkills().contains("Spring Boot"));
        assertTrue(dto.getSkills().contains("Docker"));
        assertTrue(dto.getLocations().contains("Ha Noi"));
        assertEquals("RULE_BASED", dto.getSource());
    }

    @Test
    void normalizeCv_shouldThrowBadRequest_whenNoTextAvailable() {
        User user = new User();
        user.setId(7L);
        user.setCvText("   ");
        when(authContextService.requireCurrentUser()).thenReturn(user);

        ResponseStatusException ex = assertThrows(
                ResponseStatusException.class,
                () -> aiNormalizeService.normalizeCv(new AiNormalizeRequest())
        );

        assertEquals(400, ex.getStatusCode().value());
    }

    @Test
    void normalizeJob_shouldValidateJobIdAndNormalizeJobFields() {
        ResponseStatusException missingJobId = assertThrows(
                ResponseStatusException.class,
                () -> aiNormalizeService.normalizeJob(new AiNormalizeRequest())
        );
        assertEquals(400, missingJobId.getStatusCode().value());

        Job job = new Job();
        job.setId(55L);
        job.setTitle("Junior Frontend Developer");
        job.setDescription("Build UI with React, TypeScript in Ho Chi Minh City");
        job.setCategory("INFORMATION-TECHNOLOGY");
        job.setLocation("TP. Hồ Chí Minh");
        job.setExperienceLevel("Junior");
        job.setSalaryMin(BigDecimal.valueOf(15_000_000));
        job.setSalaryMax(BigDecimal.valueOf(25_000_000));
        job.setCurrency("VND");

        AiNormalizeRequest request = new AiNormalizeRequest();
        request.setJobId(55L);

        when(jobRepository.findByIdAndDeletedAtIsNull(55L)).thenReturn(Optional.of(job));
        when(jobRequirementSignalRepository.findByJobId(55L)).thenReturn(Optional.empty());
        when(jobRequirementSignalRepository.save(any(JobRequirementSignal.class))).thenAnswer(inv -> {
            JobRequirementSignal saved = inv.getArgument(0);
            saved.setId(88L);
            return saved;
        });

        AiSignalDTO dto = aiNormalizeService.normalizeJob(request);

        assertEquals(88L, dto.getId());
        assertEquals(55L, dto.getOwnerId());
        assertEquals("frontend developer", dto.getNormalizedTitle());
        assertEquals("Junior", dto.getSeniority());
        assertTrue(dto.getSkills().contains("React"));
        assertTrue(dto.getSkills().contains("TypeScript"));
        assertEquals("VND", dto.getCurrency());
    }
}
