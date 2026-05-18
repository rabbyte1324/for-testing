package com.training.intern.minijobmatch.domain.entity;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializable;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;

import com.training.intern.minijobmatch.domain.value.EnumBase;

import java.io.IOException;
import java.util.Arrays;

@SuppressWarnings("rawtypes")
@JsonDeserialize(using = DomainObjectUserTypeDeserializer.class)
public enum UserType implements EnumBase, JsonSerializable {

  RECRUITER(1), JOBSEEKER(2);

  private Integer value;

  private UserType(Integer value) {
    this.value = value;
  }

  /**
   * @return value Integer
   */
  public Integer value() {
    return value;
  }

  @Override
  public Object getValue() {
    return value;
  }

  public static boolean isRecruiter(UserType userType) {
    return UserType.RECRUITER.equals(userType);
  }

  public static boolean isJobseeker(UserType userType) {
    return UserType.JOBSEEKER.equals(userType);
  }

  public static UserType parseOf(Integer value) {
    return Arrays.stream(values()).filter(e -> e.getValue().equals(value)).findFirst().orElse(null);
  }

  @Override
  public void serialize(JsonGenerator generator, SerializerProvider provider) throws IOException {
    generator.writeNumber(value);
  }

  @Override
  public void serializeWithType(JsonGenerator generator, SerializerProvider provider,
      TypeSerializer typeSer) throws IOException {
    generator.writeNumber(value);
  }
}


class DomainObjectUserTypeDeserializer extends JsonDeserializer<UserType> {
  @Override
  public UserType deserialize(JsonParser parser, DeserializationContext context)
      throws IOException {
    return UserType.parseOf(parser.getValueAsInt());
  }
}
