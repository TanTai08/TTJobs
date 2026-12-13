package com.ttjobs.backend.service;

import com.ttjobs.backend.dto.skill.CreateSkillRequest;
import com.ttjobs.backend.dto.skill.SkillDTO;
import com.ttjobs.backend.entity.Skill;
import com.ttjobs.backend.repository.SkillRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SkillServiceTest {

    @Mock
    private SkillRepository skillRepository;

    @InjectMocks
    private SkillService skillService;

    @Test
    void searchSkills_shouldSortCaseInsensitively_whenQueryIsBlank() {
        when(skillRepository.findAll()).thenReturn(List.of(
                skill(1L, "react"),
                skill(2L, "AWS"),
                skill(3L, "Java")
        ));

        List<SkillDTO> results = skillService.searchSkills("   ");

        assertEquals(List.of("AWS", "Java", "react"), results.stream().map(SkillDTO::getName).toList());
    }

    @Test
    void searchSkills_shouldQueryRepository_whenQueryIsProvided() {
        when(skillRepository.findTop20ByNameContainingIgnoreCaseOrderByNameAsc("java"))
                .thenReturn(List.of(skill(1L, "Java"), skill(2L, "JavaScript")));

        List<SkillDTO> results = skillService.searchSkills(" java ");

        assertEquals(2, results.size());
        assertEquals("Java", results.get(0).getName());
        assertEquals("JavaScript", results.get(1).getName());
    }

    @Test
    void createSkill_shouldTitleCaseAndCreate_whenNotExisting() {
        CreateSkillRequest request = new CreateSkillRequest();
        request.setName("  spring   boot ");

        when(skillRepository.findByNameIgnoreCase("Spring Boot")).thenReturn(Optional.empty());
        when(skillRepository.save(any(Skill.class))).thenAnswer(inv -> {
            Skill saved = inv.getArgument(0);
            saved.setId(99L);
            return saved;
        });

        SkillDTO dto = skillService.createSkill(request);

        ArgumentCaptor<Skill> captor = ArgumentCaptor.forClass(Skill.class);
        verify(skillRepository).save(captor.capture());
        assertEquals("Spring Boot", captor.getValue().getName());
        assertEquals(99L, dto.getId());
        assertEquals("Spring Boot", dto.getName());
    }

    @Test
    void createSkill_shouldReturnExistingSkill_withoutSavingDuplicate() {
        CreateSkillRequest request = new CreateSkillRequest();
        request.setName("DOCKER");

        when(skillRepository.findByNameIgnoreCase("Docker")).thenReturn(Optional.of(skill(5L, "Docker")));

        SkillDTO dto = skillService.createSkill(request);

        assertEquals(5L, dto.getId());
        assertEquals("Docker", dto.getName());
        verify(skillRepository, never()).save(any());
    }

    private Skill skill(Long id, String name) {
        Skill s = new Skill();
        s.setId(id);
        s.setName(name);
        return s;
    }
}
