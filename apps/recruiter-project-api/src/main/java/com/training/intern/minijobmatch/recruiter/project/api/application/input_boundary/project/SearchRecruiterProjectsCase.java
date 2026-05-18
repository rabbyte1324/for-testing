package com.training.intern.minijobmatch.recruiter.project.api.application.input_boundary.project;

import com.training.intern.minijobmatch.recruiter.project.api.application.input.project.SearchRecruiterProjectsInput;
import com.training.intern.minijobmatch.recruiter.project.api.application.input_boundary.UseCase;
import com.training.intern.minijobmatch.recruiter.project.api.application.output.project.SearchRecruiterProjectsOutput;

public interface SearchRecruiterProjectsCase
    extends UseCase<SearchRecruiterProjectsInput, SearchRecruiterProjectsOutput> {
}
