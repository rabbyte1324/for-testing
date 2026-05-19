package com.training.intern.minijobmatch.recruiter.project.api.adapter.v4.controller.project;

import java.util.List;

import com.training.intern.minijobmatch.recruiter.project.api.adapter.v4.transfer.request.project.FindRecruiterProjectRequest;
import com.training.intern.minijobmatch.recruiter.project.api.adapter.v4.transfer.response.project.FindRecruiterProjectResponse;
import com.training.intern.minijobmatch.recruiter.project.api.application.input.project.FindRecruiterProjectInput;
import com.training.intern.minijobmatch.recruiter.project.api.application.output.project.FindRecruiterProjectOutput;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jdk8.Jdk8Module;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import jakarta.servlet.http.HttpServletRequest;
import com.training.intern.minijobmatch.domain.entity.tracking.Tracking;
import com.training.intern.minijobmatch.domain.value.base.id.RecruiterId;
import com.training.intern.minijobmatch.domain.value.base.id.ProjectId;
import com.training.intern.minijobmatch.domain.value.project.ProjectStatus;
import com.training.intern.minijobmatch.recruiter.project.api.adapter.v4.transfer.request.project.CreateRecruiterProjectRequest;
import com.training.intern.minijobmatch.recruiter.project.api.adapter.v4.transfer.request.project.SearchRecruiterProjectsRequest;
import com.training.intern.minijobmatch.recruiter.project.api.adapter.v4.transfer.request.project.UpdateRecruiterProjectRequest;
import com.training.intern.minijobmatch.recruiter.project.api.adapter.v4.transfer.response.project.CreateRecruiterProjectResponse;
import com.training.intern.minijobmatch.recruiter.project.api.adapter.v4.transfer.response.project.SearchRecruiterProjectsResponse;
import com.training.intern.minijobmatch.recruiter.project.api.adapter.v4.transfer.response.project.UpdateRecruiterProjectResponse;
import com.training.intern.minijobmatch.recruiter.project.api.adapter.v4.transfer.response.ResponseHeader;
import com.training.intern.minijobmatch.recruiter.project.api.application.UseCaseBus;
import com.training.intern.minijobmatch.recruiter.project.api.application.builder.ErrorBuilder;
import com.training.intern.minijobmatch.recruiter.project.api.application.input.project.CreateRecruiterProjectInput;
import com.training.intern.minijobmatch.recruiter.project.api.application.input.project.SearchRecruiterProjectsInput;
import com.training.intern.minijobmatch.recruiter.project.api.application.input.project.UpdateRecruiterProjectInput;
import com.training.intern.minijobmatch.recruiter.project.api.application.output.project.CreateRecruiterProjectOutput;
import com.training.intern.minijobmatch.recruiter.project.api.application.output.project.SearchRecruiterProjectsOutput;
import com.training.intern.minijobmatch.recruiter.project.api.application.output.project.UpdateRecruiterProjectOutput;

@RequestMapping("/v4/recruiter/project")
@RestController("AdapterV4RecruiterProjectController")
public class RecruiterProjectController {
  private final UseCaseBus useCaseBus;

  private final ResponseHeader responseHeader;

  private final ObjectMapper mapper =
      new ObjectMapper().registerModule(new JavaTimeModule()).registerModule(new Jdk8Module());

  @Value("${server.request.attribute.name.tracking}")
  private String trackingRequestAttributeName;

  @Value("${server.header.name.user-id}")
  private String userIdHeaderName;

  public RecruiterProjectController(@Qualifier("ApplicationUseCaseBus") UseCaseBus useCaseBus,
      @Qualifier("WebV4TransferResponseHeader") ResponseHeader responseHeader) {
    this.useCaseBus = useCaseBus;
    this.responseHeader = responseHeader;
  }

  @PostMapping("/RecruiterProject")
  public ResponseEntity<?> createRecruiterProject(
      @Valid @RequestBody CreateRecruiterProjectRequest parameter, BindingResult bindingResult,
      HttpServletRequest request) throws Exception {
    // [1] Verify binding result has errors
    if (bindingResult.hasErrors()) {
      throw new ErrorBuilder().status400(bindingResult).build();
    }

    // [2] Make input class from request
    Tracking tracking = (Tracking) request.getAttribute(this.trackingRequestAttributeName);
    RecruiterId recruiterId = new RecruiterId(request.getHeader(this.userIdHeaderName));

    CreateRecruiterProjectInput input =
        new CreateRecruiterProjectInput(ProjectId.generate(), recruiterId, parameter.getTitle(),
            parameter.getDescription(), parameter.getRequirement(), tracking);

    // [3] Call use case bus to handle the input
    CreateRecruiterProjectOutput output = this.useCaseBus.handle(input);

    // [4] Make response json string
    String responseBody =
        this.mapper.writeValueAsString(new CreateRecruiterProjectResponse(output.getItem()));

    // [5] Return response entity with headers and body
    return ResponseEntity.ok().headers(this.responseHeader.getHeader()).body(responseBody);
  }

  @GetMapping("/RecruiterProjects")
  public ResponseEntity<?> searchRecruiterProjects(@Valid SearchRecruiterProjectsRequest parameter,
      BindingResult bindingResult, HttpServletRequest request) throws Exception {
    // [1] Verify binding result has errors
    if (bindingResult.hasErrors()) {
      throw new ErrorBuilder().status400(bindingResult).build();
    }

    // [2] Make input class from request
    Tracking tracking = (Tracking) request.getAttribute(this.trackingRequestAttributeName);
    RecruiterId recruiterId = new RecruiterId(request.getHeader(this.userIdHeaderName));
    List<ProjectStatus> status = parameter.getStatus();
    SearchRecruiterProjectsInput input =
        new SearchRecruiterProjectsInput(recruiterId, status, tracking);

    // [3] Call use case bus to handle the input
    SearchRecruiterProjectsOutput output = this.useCaseBus.handle(input);

    // [4] Make response json string
    String responseBody =
        this.mapper.writeValueAsString(new SearchRecruiterProjectsResponse(output));

    // [5] Return response entity with headers and body
    return ResponseEntity.ok().headers(this.responseHeader.getHeader()).body(responseBody);
  }

  @PutMapping("/RecruiterProject")
  public ResponseEntity<?> updateRecruiterProject(
      @Valid @RequestBody UpdateRecruiterProjectRequest parameter, BindingResult bindingResult,
      HttpServletRequest request) throws Exception {
    // [1] Verify binding result has errors
    if (bindingResult.hasErrors()) {
      throw new ErrorBuilder().status400(bindingResult).build();
    }

    // [2] Make input class from request
    Tracking tracking = (Tracking) request.getAttribute(this.trackingRequestAttributeName);
    RecruiterId recruiterId = new RecruiterId(request.getHeader(this.userIdHeaderName));

    UpdateRecruiterProjectInput input =
        new UpdateRecruiterProjectInput(parameter.getProjectId(), recruiterId, parameter.getTitle(),
            parameter.getDescription(), parameter.getRequirement(), tracking);

    // [3] Call use case bus to handle the input
    UpdateRecruiterProjectOutput output = this.useCaseBus.handle(input);

    // [4] Make response json string
    String responseBody =
        this.mapper.writeValueAsString(new UpdateRecruiterProjectResponse(output.getItem()));

    // [5] Return response entity with headers and body
    return ResponseEntity.ok().headers(this.responseHeader.getHeader()).body(responseBody);
  }

  @GetMapping("RecruiterProject")
  public ResponseEntity<?> findRecruiterProject(@Valid FindRecruiterProjectRequest parameter,
                                                BindingResult bindingResult, HttpServletRequest request) throws Exception {
    // [1] Verify binding result has errors
    if (bindingResult.hasErrors()) {
      throw new ErrorBuilder().status400(bindingResult).build();
    }

    // [2] Make input class from request
    Tracking tracking = (Tracking) request.getAttribute(this.trackingRequestAttributeName);
    RecruiterId recruiterId = new RecruiterId(request.getHeader(this.userIdHeaderName));
    ProjectId projectId = parameter.getProjectId();

    FindRecruiterProjectInput input = new FindRecruiterProjectInput(recruiterId, projectId, tracking);

    // [3] Call use case bus to handle the input
    FindRecruiterProjectOutput output = this.useCaseBus.handle(input);

    // [4] Make response json string
    String responseBody = this.mapper.writeValueAsString(new FindRecruiterProjectResponse(output.getItem()));
    // [5] Return response entity with headers and body
    return ResponseEntity.ok().headers(this.responseHeader.getHeader()).body(responseBody);
  }
}
