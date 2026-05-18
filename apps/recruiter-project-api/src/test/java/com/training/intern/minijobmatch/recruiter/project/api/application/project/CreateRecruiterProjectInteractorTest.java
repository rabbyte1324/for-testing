package com.training.intern.minijobmatch.recruiter.project.api.application.project;

import com.training.intern.minijobmatch.recruiter.project.api.application.dai.collection.project.RecruiterProjectRepository;
import com.training.intern.minijobmatch.recruiter.project.api.application.input.project.CreateRecruiterProjectInput;
import com.training.intern.minijobmatch.recruiter.project.api.application.interactor.project.CreateRecruiterProjectInteractor;
import com.training.intern.minijobmatch.recruiter.project.api.application.output.project.CreateRecruiterProjectOutput;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@DisplayName("[InteractorTest]. CreateRecruiterProjectInteractorTest")
public class CreateRecruiterProjectInteractorTest {

  private CreateRecruiterProjectInput input;

  @Mock
  RecruiterProjectRepository recruiterProjectRepository;

  @InjectMocks
  CreateRecruiterProjectInteractor createRecruiterProjectInteractor;

  @BeforeEach
  void setup() throws IllegalAccessException {
    MockitoAnnotations.openMocks(this);
    this.input = mock(CreateRecruiterProjectInput.class);
  }

  @DisplayName("Success Patterns")
  @Nested
  class Success {
    @DisplayName("Should return repository save 1 times when the input data correct")
    @Test
    void test_01() throws Exception {
      // [1] Call interactor handle method
      doNothing().when(recruiterProjectRepository).save(any(), any());
      CreateRecruiterProjectOutput actual = createRecruiterProjectInteractor.handle(input);

      // [2] Verify
      verify(recruiterProjectRepository, times(1)).save(any(), any());
    }
  }


  @DisplayName("Failure Patterns")
  @Nested
  class Failure {

    @DisplayName("Should do throw exception when repository throw exception")
    @Test
    void test_01() throws Exception {
      // [1] Call interactor handle method
      doThrow(new RuntimeException("Repository error")).when(recruiterProjectRepository).save(any(),
          any());
      assertThrows(RuntimeException.class, () -> createRecruiterProjectInteractor.handle(input));

      // [2] Verify
      verify(recruiterProjectRepository, times(1)).save(any(), any());
    }

  }
}
