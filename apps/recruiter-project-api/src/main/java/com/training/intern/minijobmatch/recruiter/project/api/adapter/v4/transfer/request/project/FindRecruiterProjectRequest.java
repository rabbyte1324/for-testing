package com.training.intern.minijobmatch.recruiter.project.api.adapter.v4.transfer.request.project;

import com.training.intern.minijobmatch.domain.value.base.id.ProjectId;
import lombok.Setter;

@Setter
public class FindRecruiterProjectRequest {
    private ProjectId projectId;

    public ProjectId getProjectId() {
        if (projectId == null) {
            return null;
        }
        return projectId;
    }
}
