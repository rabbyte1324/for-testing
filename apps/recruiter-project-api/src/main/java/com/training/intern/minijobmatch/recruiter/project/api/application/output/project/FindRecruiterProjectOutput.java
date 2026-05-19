package com.training.intern.minijobmatch.recruiter.project.api.application.output.project;

import com.training.intern.minijobmatch.domain.collection.project.RecruiterProject;
import com.training.intern.minijobmatch.recruiter.project.api.application.output.Output;
import lombok.Getter;

import java.util.Objects;

@Getter
public class FindRecruiterProjectOutput implements Output {
    private final RecruiterProject item;

    public FindRecruiterProjectOutput(RecruiterProject item) {
        if (Objects.isNull(item)) {
            throw new IllegalArgumentException("This field must not be null");
        }

        this.item = item;
    }
}
