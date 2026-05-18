import "@swagger/packages";

import "../../../shared";

namespace Entity;

using Enums;

@doc("Jobseeker")
model Jobseeker extends BaseEntity {
  @doc("Jobseeker ID")
  jobseekerId: BaseType.JobseekerId;

  @doc("Email address")
  email: email;

  @doc("Phone number")
  phone: phoneNumber;

  @doc("City")
  city: cityNameText;

  @doc("Street")
  street: streetNameText;

  @doc("Jobseeker name")
  name: jobseekerNameText;

  @doc("Jobseeker gender")
  gender: UserGender;

  @doc("Birthday")
  birthday: jstDate;

  @doc("SNS link")
  snsLink: snsLink;

  @doc("Follower count")
  followerCount: followerCount;
}
