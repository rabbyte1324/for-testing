package com.training.intern.minijobmatch.recruiter.project.api.application.input_boundary.project;

import com.training.intern.minijobmatch.recruiter.project.api.application.input.project.FindRecruiterProjectInput;
import com.training.intern.minijobmatch.recruiter.project.api.application.input_boundary.UseCase;
import com.training.intern.minijobmatch.recruiter.project.api.application.output.project.FindRecruiterProjectOutput;

public interface FindRecruiterProjectCase
    extends UseCase<FindRecruiterProjectInput, FindRecruiterProjectOutput> {
}
