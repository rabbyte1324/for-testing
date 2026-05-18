package com.training.intern.minijobmatch.domain.entity.jobseeker.socialmedia;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSetter;

import com.training.intern.minijobmatch.domain.value.base.socialmedia.instagram.SnsLink;
import com.training.intern.minijobmatch.domain.value.base.socialmedia.instagram.metric.FollowerCount;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@JsonIgnoreProperties(ignoreUnknown = true)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class JobseekerSocialMediaInstagramBase {

  @JsonSetter("snsLink")
  @JsonProperty("snsLink")
  private SnsLink snsLink;

  @JsonSetter("followerCount")
  @JsonProperty("followerCount")
  private FollowerCount followerCount;

}
