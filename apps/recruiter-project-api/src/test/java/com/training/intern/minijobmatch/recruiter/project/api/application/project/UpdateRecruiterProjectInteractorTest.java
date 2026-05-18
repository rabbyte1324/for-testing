package com.training.intern.minijobmatch.recruiter.project.api.application.project;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.util.Optional;

import com.training.intern.minijobmatch.domain.value.project.ProjectStatus;
import com.training.intern.minijobmatch.exception.BadRequestException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.training.intern.minijobmatch.domain.collection.project.RecruiterProject;
import com.training.intern.minijobmatch.domain.entity.project.ProjectBase;
import com.training.intern.minijobmatch.recruiter.project.api.application.dai.collection.project.RecruiterProjectRepository;
import com.training.intern.minijobmatch.recruiter.project.api.application.input.project.UpdateRecruiterProjectInput;
import com.training.intern.minijobmatch.recruiter.project.api.application.interactor.project.UpdateRecruiterProjectInteractor;
import com.training.intern.minijobmatch.recruiter.project.api.application.output.project.UpdateRecruiterProjectOutput;
import com.training.intern.minijobmatch.exception.NotFoundException;

@DisplayName("[InteractorTest]. UpdateRecruiterProjectInteractorTest")
public class UpdateRecruiterProjectInteractorTest {
  private UpdateRecruiterProjectInput input;
  private RecruiterProject recruiterProject;

  @Mock
  RecruiterProjectRepository recruiterProjectRepository;

  @InjectMocks
  UpdateRecruiterProjectInteractor updateRecruiterProjectInteractor;

  @BeforeEach
  void setup() throws IllegalAccessException {
    MockitoAnnotations.openMocks(this);
    this.input = mock(UpdateRecruiterProjectInput.class);
    this.recruiterProject = mock(RecruiterProject.class);
    when(recruiterProject.getProjectBase()).thenReturn(mock(ProjectBase.class));
    when(recruiterProject.getProjectBase().getStatus()).thenReturn(ProjectStatus.OPEN);
  }

  @DisplayName("Success Patterns")
  @Nested
  class Success {
    @DisplayName("Should return update when found recruiter project")
    @Test
    void test_01() throws Exception {
      // [1]. Mock repository to return valid recruiter project
      when(recruiterProjectRepository.find(any(), any()))
          .thenReturn(Optional.ofNullable(recruiterProject));

      // [2]. Call interactor
      UpdateRecruiterProjectOutput output = updateRecruiterProjectInteractor.handle(input);

      // [3]. Verify repository interaction
      verify(recruiterProjectRepository, times(1)).find(any(), any());
      verify(recruiterProjectRepository, times(1)).update(any(), any());

      // [4]. Verify output
      assertEquals(output.getItem().getProjectBase().getTitle(), input.getTitle());
      assertEquals(output.getItem().getProjectBase().getDescription(), input.getDescription());
      assertEquals(output.getItem().getProjectBase().getRequirement(), input.getRequirement());
    }
  }

  @DisplayName("Failure Patterns")
  @Nested
  class Failure {
    @DisplayName("Should throw exception not found when found recruiter project is null")
    @Test
    void test_01() throws Exception {
      // [1]. Mock repository to return null
      when(recruiterProjectRepository.find(any(), any())).thenReturn(Optional.empty());

      // [2]. Call interactor and expect NotFoundException
      assertThrows(NotFoundException.class, () -> {
        updateRecruiterProjectInteractor.handle(input);
      });

      // [3]. Verify repository interaction
      verify(recruiterProjectRepository, times(1)).find(any(), any());
      verify(recruiterProjectRepository, times(0)).update(any(), any());
    }

    @DisplayName("Should throw exception BadRequestException when found recruiter project status is not OPEN")
    @Test
    void test_02() throws Exception {
      // [1]. Mock repository to return project with IN_PROGRESS status
      when(recruiterProject.getProjectBase().getStatus()).thenReturn(ProjectStatus.IN_PROGRESS);
      when(recruiterProjectRepository.find(any(), any()))
          .thenReturn((Optional.of(recruiterProject)));

      // [2]. Call interactor and expect NotFoundException
      assertThrows(BadRequestException.class, () -> {
        updateRecruiterProjectInteractor.handle(input);
      });

      // [3]. Verify repository interaction
      verify(recruiterProjectRepository, times(1)).find(any(), any());
      verify(recruiterProjectRepository, times(0)).update(any(), any());
    }

    @DisplayName("Should do throw exception when repository throw exception")
    @Test
    void test_03() throws Exception {
      // [1]. Mock repository
      when(recruiterProjectRepository.find(any(), any())).thenReturn(Optional.of(recruiterProject));
      doThrow(new RuntimeException("Repository error")).when(recruiterProjectRepository)
          .update(any(), any());

      // [2]. Call interactor handle method and expect exception
      assertThrows(RuntimeException.class, () -> {
        updateRecruiterProjectInteractor.handle(input);
      });

      // [3]. Verify repository interaction
      verify(recruiterProjectRepository, times(1)).find(any(), any());
      verify(recruiterProjectRepository, times(1)).update(any(), any());
    }
  }
}
