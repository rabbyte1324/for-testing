# Training Purpose

---

## Expectations After Completing Step 3 Training

### 1. Identify the domain and requirements before designing

* The ability to read materials such as Figjam and GitHub md files before starting API design, clarify business
  requirements, and understand them correctly.
* The ability to ask questions and consult with senior members when there are unclear points or items to confirm.

### 2. Design appropriate domain classes

* The ability to design appropriate domain classes after correctly understanding the requirements.

### 3. Design endpoints

* The ability to identify the necessary endpoints based on the defined domain, following the v4 template rules.
* The ability to understand how to handle Enums and make appropriate decisions on:
  * Whether to start values from 0
  * Whether it's okay to skip numbers
  * Applying naming rules that align with the existing ubiquitous language

### 4. Use HTTP methods correctly

* The ability to understand the purpose of GET / POST / PUT / PATCH / DELETE and select them correctly.
* The ability to understand the characteristics of PATCH in particular, such as using it for bulk updates of multiple
  IDs or partial updates.

### 5. Use HTTP status codes

* The ability to understand the meaning and usage of 200 / 400 / 401 / 403 / 404 / 409 / 500 and return them correctly.

### 6. Design GET parameters

* The ability to understand and appropriately design parameters such as:
  * ID list parameters like ids
  * Cases where array parameters should be used
  * How to use common patterns like cursor parameters

### 7. Design consistent input/output within the domain

* The ability to design IN/OUT (request/response) while maintaining consistency with other endpoints.
* The ability to design the entire API with a unified approach, being aware of the domain model.

### 8. Convert to OpenAPI definition

* The ability to organize and define the designed content as an OpenAPI specification.
* The ability to understand the basic structure of OpenAPI and describe it appropriately.
