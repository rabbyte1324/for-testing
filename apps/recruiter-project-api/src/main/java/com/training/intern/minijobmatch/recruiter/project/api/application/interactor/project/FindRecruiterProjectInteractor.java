package com.training.intern.minijobmatch.recruiter.project.api.application.interactor.project;

import com.training.intern.minijobmatch.domain.collection.project.RecruiterProject;
import com.training.intern.minijobmatch.exception.NotFoundException;
import com.training.intern.minijobmatch.recruiter.project.api.application.dai.collection.project.RecruiterProjectRepository;
import com.training.intern.minijobmatch.recruiter.project.api.application.input.project.FindRecruiterProjectInput;
import com.training.intern.minijobmatch.recruiter.project.api.application.input_boundary.project.FindRecruiterProjectCase;
import com.training.intern.minijobmatch.recruiter.project.api.application.output.project.FindRecruiterProjectOutput;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service("ApplicationFindRecruiterProjectInteractor")
public class FindRecruiterProjectInteractor implements FindRecruiterProjectCase {
    private final RecruiterProjectRepository recruiterProjectRepository;

    public FindRecruiterProjectInteractor(
            @Qualifier("DatabaseRecruiterProjectRepository") RecruiterProjectRepository recruiterProjectRepository) {
        this.recruiterProjectRepository = recruiterProjectRepository;
    }

    @Override
    public FindRecruiterProjectOutput handle(FindRecruiterProjectInput input) throws Exception {
        // [1] Build RecruiterProject object for finding
        RecruiterProject findRecruiterProject = new RecruiterProject();
        findRecruiterProject.setRecruiterId(input.getRecruiterId());
        findRecruiterProject.setProjectId(input.getProjectId());

        // [2] Call repository to find RecruiterProject
        RecruiterProject foundRecruiterProject = this.recruiterProjectRepository
                .find(findRecruiterProject, input.getTracking())
                .orElseThrow(() -> new RuntimeException(
                        "Recruiter project not found"));

        // [3] Build output
        FindRecruiterProjectOutput output = new FindRecruiterProjectOutput(foundRecruiterProject);
        return output;
    }
}
