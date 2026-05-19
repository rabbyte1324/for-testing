package com.training.intern.minijobmatch.recruiter.project.api.application.project;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.training.intern.minijobmatch.domain.collection.project.RecruiterProject;
import com.training.intern.minijobmatch.recruiter.project.api.application.dai.collection.project.RecruiterProjectRepository;
import com.training.intern.minijobmatch.recruiter.project.api.application.input.project.FindRecruiterProjectInput;
import com.training.intern.minijobmatch.recruiter.project.api.application.interactor.project.FindRecruiterProjectInteractor;
import com.training.intern.minijobmatch.recruiter.project.api.application.output.project.FindRecruiterProjectOutput;
import com.training.intern.minijobmatch.recruiter.project.api.helper.JsonLoader;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("[InteractorTest]. FindRecruiterProjectInteractorTest")
public class FindRecruiterProjectInteractorTest {

    @Mock
    RecruiterProjectRepository recruiterProjectRepository;

    @InjectMocks
    FindRecruiterProjectInteractor findRecruiterProjectInteractor;

    FindRecruiterProjectInput input;

    ObjectMapper objectMapper;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
        objectMapper = new ObjectMapper();
        input = mock(FindRecruiterProjectInput.class);
    }

    @DisplayName("Success Patterns")
    @Nested
    class Success {
        @DisplayName("Should return expected RecruiterProject when finding is successful")
        @Test
        void test_01() throws Exception {
            // [1] Load JSON test data
            String json = JsonLoader
                    .load("test/repository/resources/recruiter/project/find-recruiter-project.json");
            RecruiterProject expectedOutput = objectMapper.readValue(json, RecruiterProject.class);

            // [2] Mock repository
            when(recruiterProjectRepository.find(any(), any())).thenReturn(Optional.ofNullable(expectedOutput));

            // [3] Call interactor
            FindRecruiterProjectOutput actualOutput = findRecruiterProjectInteractor.handle(input);

            // [4] Verify repository interaction
            verify(recruiterProjectRepository, times(1)).find(any(), any());

            // [5] Assert output
            assertEquals(expectedOutput.getProjectId(), actualOutput.getItem().getProjectId());
            assertEquals(expectedOutput.getRecruiterId(), actualOutput.getItem().getRecruiterId());
            assertEquals(expectedOutput.getProjectBase(), actualOutput.getItem().getProjectBase());
        }
    }

    @DisplayName("Failure Patterns")
    @Nested
    class Failure {
        @DisplayName("Should throw exception when repository search fails")
        @Test
        void test_01() throws Exception {
            // [1] Mock repository to throw exception
            when(recruiterProjectRepository.find(any(), any()))
                    .thenThrow(new RuntimeException("DB error"));

            // [2] Assert that interactor throws exception
            assertThrows(RuntimeException.class, () -> findRecruiterProjectInteractor.handle(input));

            // [3] Verify repository interaction (was called once before throwing)
            verify(recruiterProjectRepository, times(1)).find(any(), any());
        }
    }
}
