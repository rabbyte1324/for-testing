package com.training.intern.minijobmatch.recruiter.project.api.application;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Objects;

import com.training.intern.minijobmatch.recruiter.project.api.application.input.project.FindRecruiterProjectInput;
import com.training.intern.minijobmatch.recruiter.project.api.application.interactor.project.FindRecruiterProjectInteractor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import com.training.intern.minijobmatch.domain.entity.tracking.Tracking;
import com.training.intern.minijobmatch.recruiter.project.api.application.input.project.CreateRecruiterProjectInput;
import com.training.intern.minijobmatch.recruiter.project.api.application.input.Input;
import com.training.intern.minijobmatch.recruiter.project.api.application.input.project.SearchRecruiterProjectsInput;
import com.training.intern.minijobmatch.recruiter.project.api.application.input.project.UpdateRecruiterProjectInput;
import com.training.intern.minijobmatch.recruiter.project.api.application.input_boundary.UseCase;
import com.training.intern.minijobmatch.recruiter.project.api.application.interactor.project.CreateRecruiterProjectInteractor;
import com.training.intern.minijobmatch.recruiter.project.api.application.interactor.project.SearchRecruiterProjectsInteractor;
import com.training.intern.minijobmatch.recruiter.project.api.application.interactor.project.UpdateRecruiterProjectInteractor;
import com.training.intern.minijobmatch.recruiter.project.api.application.output.Output;

@Component("ApplicationUseCaseBus")
public class UseCaseBus {

  private final HashMap<Class<? extends Input>, Class<? extends UseCase<? extends Input, ? extends Output>>> handlerTypes =
      new HashMap<>();
  private final HashMap<Class<? extends Input>, UseCaseInvoker> invokers = new HashMap<>();
  private final ApplicationContext applicationContext;
  private final Logger LOGGER = LoggerFactory.getLogger(this.getClass());

  private UseCaseBus(ApplicationContext applicationContext) {
    this.applicationContext = applicationContext;
    // Put use case to handlerTypes
    this.handlerTypes.put(CreateRecruiterProjectInput.class,
        CreateRecruiterProjectInteractor.class);
    this.handlerTypes.put(SearchRecruiterProjectsInput.class,
        SearchRecruiterProjectsInteractor.class);
    this.handlerTypes.put(UpdateRecruiterProjectInput.class,
        UpdateRecruiterProjectInteractor.class);
    this.handlerTypes.put(FindRecruiterProjectInput.class,
            FindRecruiterProjectInteractor.class);
  }

  private String getInputTrackingId(Input input) {
    try {
      Method method = input.getClass().getMethod("getTracking");
      Tracking tracking = (Tracking) method.invoke(input);
      if (Objects.nonNull(tracking.getTrackingId())) {
        return tracking.getTrackingId().getValue();
      }
      return null;
    } catch (Exception e) {
      return null;
    }
  }

  public <TInput extends Input, TOutput extends Output> TOutput handle(TInput input)
      throws Exception {
    try {
      UseCaseInvoker useCaseInvoker = this.getInvokers(input);

      Class<? extends UseCase<? extends Input, ? extends Output>> handlerType =
          handlerTypes.get(input.getClass());
      String classSimpleName = handlerType.getSimpleName();
      String trackingId = getInputTrackingId(input);

      LOGGER.info("▶️ [{}][I][{}] handle", trackingId, classSimpleName);
      TOutput output = useCaseInvoker.invoke(input);
      LOGGER.info("✅ [{}][I][{}] handle", trackingId, classSimpleName);

      return output;
    } catch (Exception e) {
      throw e;
    }
  }

  private <TInput extends Input> UseCaseInvoker getInvokers(TInput input) {
    LOGGER.info("UseCaseBus.getInvokers() called with input: " + input.getClass().getSimpleName());
    // Logging invokers
    invokers.forEach((key, value) -> {
      LOGGER.info("Registered invoker for input: " + key.getSimpleName());
    });
    if (invokers.containsKey(input.getClass())) {
      return invokers.get(input.getClass());
    }

    if (!handlerTypes.containsKey(input.getClass())) {
      String trackingId = getInputTrackingId(input);
      String logMessage = String.format("❌ [%s][I][%s] %s %s", trackingId,
          this.getClass().getSimpleName(), "48423112", "not registered use case interactor.");
      throw new RuntimeException(String.format(logMessage));
    }

    UseCaseInvoker useCaseInvoker =
        new UseCaseInvoker(applicationContext, handlerTypes.get(input.getClass()));
    invokers.put(input.getClass(), useCaseInvoker);
    return useCaseInvoker;
  }
}
