package com.training.intern.minijobmatch.domain.value.jobseeker;

import java.io.IOException;

import com.fasterxml.jackson.annotation.JsonValue;
import com.fasterxml.jackson.core.JacksonException;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializable;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;

import com.training.intern.minijobmatch.domain.value.EnumBase;

@SuppressWarnings("rawtypes")
@JsonDeserialize(using = DomainObjectGenderTypeDeserializer.class)
public enum Gender implements EnumBase, JsonSerializable {
  FEMALE(1), MALE(2), OTHER(3);

  @JsonValue
  private Integer value;

  Gender(Integer value) {
    this.value = value;
  }

  public static Gender parseOf(int value) {
    for (Gender gender : values()) {
      if (gender.value.equals(value)) {
        return gender;
      }
    }
    throw new IllegalArgumentException("Unknown value: " + value);
  }

  @Override
  public void serialize(JsonGenerator gen, SerializerProvider serializers) throws IOException {
    gen.writeNumber(value);
  }

  @Override
  public void serializeWithType(JsonGenerator gen, SerializerProvider serializers,
      TypeSerializer typeSer) throws IOException {
    gen.writeNumber(value);
  }

  @Override
  public Integer getValue() {
    return value;
  }
}


class DomainObjectGenderTypeDeserializer extends JsonDeserializer<Gender> {

  @Override
  public Gender deserialize(JsonParser p, DeserializationContext context)
      throws IOException, JacksonException {
    return Gender.parseOf(p.getValueAsInt());
  }

}
