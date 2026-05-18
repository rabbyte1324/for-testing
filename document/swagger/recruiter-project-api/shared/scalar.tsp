import "@typespec/http";

@format("date-time")
@doc("ISO 8601 format datetime in JST (UTC+09:00)")
@example("2024-01-25T10:00:00+09:00")
scalar jstDateTime extends string;

@format("date")
@doc("ISO 8601 format date in JST (UTC+09:00)")
@example("2024-01-25")
scalar jstDate extends string;

@format("uuid")
@doc("UUID v4")
@example("f47ac10b-58cc-4372-a567-0e02b2c3d479")
scalar uuidv4 extends string;

@doc("title text")
@example("Free Giveaway: AI-Powered Baby Stroller!")
scalar titleText extends string;

@doc("description text")
@example("This product is the first baby stroller in Japan equipped with artificial intelligence. In addition to design and safety, it utilizes a patented Infant Condition Monitoring Function. It gathers information on the baby’s body temperature, heart rate, and movements, and features an alert system that detects signs of excitement.")
scalar descriptionText extends string;

@doc("requirement text")
@example("Please be sure to include the product packaging (including the logo). If possible, include scenes of the product actually being used. Faces must be clearly shown.")
scalar requirementText extends string;

@doc("Company Name")
@example("Example Limited Company")
scalar companyNameText extends string;

@doc("Representation Name")
@example("Yamada Taro")
scalar representationNameText extends string;

@doc("Flag value")
@example(1)
scalar intFlag extends int8;

@doc("Integer value")
@example(10)
scalar int extends integer;

@doc("Email address")
@format("email")
@example("user@example.com")
scalar email extends string;

@doc("Phone number")
@pattern("^\\+?[0-9\\-]+$")
@example("090-1234-5678")
scalar phoneNumber extends string;

@doc("Message text")
@example("I have 500,000 followers and generate $100,000 in monthly sales. I believe I would be a strong fit for your project")
scalar messageText extends string;
