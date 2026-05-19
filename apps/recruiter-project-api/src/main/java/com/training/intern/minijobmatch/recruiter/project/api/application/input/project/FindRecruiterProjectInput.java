package com.training.intern.minijobmatch.recruiter.project.api.application.input.project;

import com.training.intern.minijobmatch.domain.entity.tracking.Tracking;
import com.training.intern.minijobmatch.domain.value.base.id.ProjectId;
import com.training.intern.minijobmatch.domain.value.base.id.RecruiterId;
import com.training.intern.minijobmatch.recruiter.project.api.application.input.Input;
import lombok.Getter;

import java.util.Objects;

@Getter
public class FindRecruiterProjectInput implements Input {
    private final RecruiterId recruiterId;

    private final ProjectId projectId;

    private final Tracking tracking;

    public FindRecruiterProjectInput(RecruiterId recruiterId, ProjectId projectId, Tracking tracking) {
        if (Objects.isNull(recruiterId) || Objects.isNull(projectId) || Objects.isNull(tracking)) {
            throw new IllegalArgumentException(
                    String.format("%s not set required parameter", this.getClass().getName()));
        }

        this.recruiterId = recruiterId;
        this.projectId = projectId;
        this.tracking = tracking;
    }
}
