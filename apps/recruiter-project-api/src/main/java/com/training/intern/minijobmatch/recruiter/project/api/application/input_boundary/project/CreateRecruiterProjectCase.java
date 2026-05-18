package com.training.intern.minijobmatch.recruiter.project.api.application.input_boundary.project;

import com.training.intern.minijobmatch.recruiter.project.api.application.input.project.CreateRecruiterProjectInput;
import com.training.intern.minijobmatch.recruiter.project.api.application.input_boundary.UseCase;
import com.training.intern.minijobmatch.recruiter.project.api.application.output.project.CreateRecruiterProjectOutput;

public interface CreateRecruiterProjectCase
    extends UseCase<CreateRecruiterProjectInput, CreateRecruiterProjectOutput> {
}
