package com.training.intern.minijobmatch.recruiter.project.api.application;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.stream.Stream;

import org.springframework.context.ApplicationContext;
import org.springframework.transaction.annotation.Transactional;

import com.training.intern.minijobmatch.recruiter.project.api.application.input.Input;
import com.training.intern.minijobmatch.recruiter.project.api.application.output.Output;

public class UseCaseInvoker {

  private final Class<?> implementClazz;
  private final Method handleMethod;
  private final Object instance;

  @SuppressWarnings("unused")
  private final boolean hasTransaction;

  public UseCaseInvoker(ApplicationContext applicationContext, Class<?> implementClazz) {
    this.implementClazz = implementClazz;
    this.instance = applicationContext.getBean(implementClazz);
    this.hasTransaction = this.implementClazz.getAnnotation(Transactional.class) != null;
    Stream<Method> methods = Arrays.stream(this.instance.getClass().getMethods());
    this.handleMethod = methods.filter(x -> x.getName().equals("handle")).findFirst().get();
  }

  @SuppressWarnings("unchecked")
  public <TInput extends Input, TOutput extends Output> TOutput invoke(Input input)
      throws IllegalAccessException, IllegalArgumentException, InvocationTargetException,
      Exception {
    try {
      return (TOutput) this.handleMethod.invoke(this.instance, input);
    } catch (InvocationTargetException e) {
      // Unwrap the InvocationTargetException to get the actual exception
      Throwable cause = e.getCause();
      if (cause instanceof RuntimeException) {
        throw (RuntimeException) cause;
      } else if (cause instanceof Exception) {
        throw (Exception) cause;
      } else {
        throw new RuntimeException("Unexpected error occurred", cause);
      }
    } catch (Exception e) {
      throw e;
    }
  }

}
