package com.training.intern.minijobmatch.recruiter.project.api.application.input_boundary;

import com.training.intern.minijobmatch.recruiter.project.api.application.input.Input;
import com.training.intern.minijobmatch.recruiter.project.api.application.output.Output;

public interface UseCase<TInput extends Input, TOutput extends Output> {

  TOutput handle(TInput input) throws Exception;

}
