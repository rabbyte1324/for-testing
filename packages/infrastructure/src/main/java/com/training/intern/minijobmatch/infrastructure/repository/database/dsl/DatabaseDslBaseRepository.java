package com.training.intern.minijobmatch.infrastructure.repository.database.dsl;

import java.lang.reflect.Method;
import java.sql.Timestamp;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;

public abstract class DatabaseDslBaseRepository {

  public void requireNonNullObjects(Object... objects) {
    if (Stream.of(objects).anyMatch(o -> o == null)) {
      throw new IllegalArgumentException("One or more required objects are null.");
    }
  }

  public void requireNonNullValues(Object... valueObjects) {
    for (Object obj : valueObjects) {
      if (Objects.isNull(obj))
        throw new IllegalArgumentException("A value object is null.");
      try {
        Method method = obj.getClass().getMethod("getValue");
        Object value = method.invoke(obj);
        if (Objects.isNull(value))
          throw new IllegalArgumentException(
              "Value of " + obj.getClass().getSimpleName() + " is null.");
      } catch (NoSuchMethodException e) {
        throw new IllegalArgumentException(
            "Object " + obj.getClass().getSimpleName() + " must have a getValue() method.");
      } catch (Exception e) {
        throw new RuntimeException("Failed to validate value of " + obj.getClass().getSimpleName(),
            e);
      }
    }
  }

  public static ZonedDateTime convertTimestampToZonedDateTime(Timestamp ts) {
    if (Optional.ofNullable(ts).isEmpty())
      return null;
    return ZonedDateTime.ofLocal(ts.toLocalDateTime(), ZoneId.systemDefault(), null);
  }
}
