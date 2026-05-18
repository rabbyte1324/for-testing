import "@swagger/packages";

import "../../../shared";

namespace Entity;

@doc("Recruiter")
model Recruiter extends BaseEntity {
  @doc("Recruiter ID")
  recruiterId: BaseType.RecruiterId;

  @doc("Email address")
  email: email;

  @doc("Phone number")
  phone: phoneNumber;

  @doc("Company name")
  companyName: companyNameText;

  @doc("Representation name")
  representationName: representationNameText;
}
