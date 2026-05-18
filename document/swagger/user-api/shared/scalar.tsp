import "@typespec/http";

@format("date")
@doc("ISO 8601 format date in JST (UTC+09:00)")
@example("2024-01-25")
scalar jstDate extends string;

@format("uuid")
@doc("UUID v4")
@example("f47ac10b-58cc-4372-a567-0e02b2c3d479")
scalar uuidv4 extends string;

// Recruiter specific scalars
@doc("Company Name")
@example("Example Limited Company")
scalar companyNameText extends string;

@doc("Representation Name")
@example("Yamada Taro")
scalar representationNameText extends string;

@doc("Email Address")
@format("email")
@example("user@example.com")
scalar email extends string;

@doc("Phone Number")
@pattern("^\\+?[0-9\\-]+$")
@example("090-1234-5678")
scalar phoneNumber extends string;

// Jobseeker specific scalars
@doc("Jobseeker Name")
@example("John Smith")
scalar jobseekerNameText extends string;

@doc("SNS Link")
@format("uri")
@example("https://twitter.com/example")
scalar snsLink extends string;

@doc("Follower Count")
@example(1000)
scalar followerCount extends integer;

@doc("City")
@example("Tokyo")
scalar cityNameText extends string;

@doc("Street")
@example("Shibuya")
scalar streetNameText extends string;
