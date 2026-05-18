package com.training.intern.minijobmatch.domain.entity.tracking;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSetter;
import com.training.intern.minijobmatch.domain.value.tracking.TrackingId;
import lombok.Getter;
import lombok.Setter;

@JsonIgnoreProperties(ignoreUnknown = true)
@Getter
@Setter
public class Tracking {
  @JsonSetter("id")
  @JsonProperty("id")
  private TrackingId trackingId;

  public Tracking() {
    this.trackingId = new TrackingId();
  }

  public Tracking(TrackingId trackingId) {
    this.trackingId = trackingId;
  }
}
