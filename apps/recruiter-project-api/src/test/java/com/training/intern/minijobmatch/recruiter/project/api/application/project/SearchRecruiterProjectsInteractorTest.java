package com.training.intern.minijobmatch.recruiter.project.api.application.project;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.fasterxml.jackson.databind.ObjectMapper;

import com.training.intern.minijobmatch.domain.aggregation.project.RecruiterProjects;
import com.training.intern.minijobmatch.recruiter.project.api.application.dai.collection.project.RecruiterProjectRepository;
import com.training.intern.minijobmatch.recruiter.project.api.application.input.project.SearchRecruiterProjectsInput;
import com.training.intern.minijobmatch.recruiter.project.api.application.interactor.project.SearchRecruiterProjectsInteractor;
import com.training.intern.minijobmatch.recruiter.project.api.application.output.project.SearchRecruiterProjectsOutput;
import com.training.intern.minijobmatch.recruiter.project.api.helper.JsonLoader;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

@DisplayName("[InteractorTest]. SearchRecruiterProjectsInteractorTest")
public class SearchRecruiterProjectsInteractorTest {

  @Mock
  RecruiterProjectRepository recruiterProjectRepository;

  @InjectMocks
  SearchRecruiterProjectsInteractor searchRecruiterProjectsInteractor;

  SearchRecruiterProjectsInput input;

  ObjectMapper objectMapper;

  @BeforeEach
  void setup() {
    MockitoAnnotations.openMocks(this);
    objectMapper = new ObjectMapper();
    input = mock(SearchRecruiterProjectsInput.class);
  }

  @DisplayName("Success Patterns")
  @Nested
  class Success {
    @DisplayName("Should return expected RecruiterProjects when search is successful")
    @Test
    void test_01() throws Exception {
      // [1] Load JSON test data
      String json = JsonLoader
          .load("test/repository/resources/recruiter/project/search-recruiter-projects.json");
      RecruiterProjects expectedOutput = objectMapper.readValue(json, RecruiterProjects.class);

      // [2] Mock repository
      when(recruiterProjectRepository.search(any(), any(), any())).thenReturn(expectedOutput);

      // [3] Call interactor
      SearchRecruiterProjectsOutput actualOutput = searchRecruiterProjectsInteractor.handle(input);

      // [4] Verify repository interaction
      verify(recruiterProjectRepository, times(1)).search(any(), any(), any());

      // [5] Assert output
      assertEquals(expectedOutput.getTotal(), actualOutput.getTotal());
      assertEquals(expectedOutput.getItems().size(), actualOutput.getItems().size());
    }
  }

  @DisplayName("Failure Patterns")
  @Nested
  class Failure {
    @DisplayName("Should throw exception when repository search fails")
    @Test
    void test_01() throws Exception {
      // [1] Mock repository to throw exception
      when(recruiterProjectRepository.search(any(), any(), any()))
          .thenThrow(new RuntimeException("DB error"));

      // [2] Assert that interactor throws exception
      assertThrows(RuntimeException.class, () -> searchRecruiterProjectsInteractor.handle(input));

      // [3] Verify repository interaction (was called once before throwing)
      verify(recruiterProjectRepository, times(1)).search(any(), any(), any());
    }
  }
}
