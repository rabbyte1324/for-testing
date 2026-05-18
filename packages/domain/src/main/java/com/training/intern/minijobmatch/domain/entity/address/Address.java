package com.training.intern.minijobmatch.domain.entity.address;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSetter;

import com.training.intern.minijobmatch.domain.value.base.address.City;
import com.training.intern.minijobmatch.domain.value.base.address.Street;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@JsonIgnoreProperties(ignoreUnknown = true)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Address {

  @JsonSetter("street")
  @JsonProperty("street")
  private Street street;

  @JsonSetter("city")
  @JsonProperty("city")
  private City city;
}
