# Test Plan: University Student Portal – Course Registration Module

## 1. Introduction
This test plan describes the testing activities for the Course Registration module of the University Student Portal.

## 2. Objectives
- Verify that students can register for courses with available seats.
- Verify that students cannot register for full courses.
- Verify that students cannot register for more than 6 courses.
- Verify that duplicate course registration is prevented.
- Verify that students can drop courses before the deadline.

## 3. Scope

**In Scope:**
- Course registration
- Course availability
- Maximum course registration limit
- Duplicate course registration
- Course dropping

**Out of Scope:**
- Login
- Fee payment
- Examination
- Result management

## 4. Requirements to be Tested

| Requirement ID | Description |
|---|---|
| REQ-01 | Student can add an open course with available seats. |
| REQ-02 | System does not allow adding a full course. |
| REQ-03 | Student cannot register for more than 6 courses. |
| REQ-04 | System does not allow duplicate course registration. |
| REQ-05 | Student can drop a course before the deadline. |

## 5. Test Approach
- Manual testing will be performed using test cases written in a spreadsheet.
- Both positive and negative test cases will be designed.
- Boundary testing will be performed for the 6-course registration limit.
- Defects will be recorded in GitHub Issues.

## 6. Test Environment
- Operating System: Windows
- Browser: Google Chrome
- Application: University Student Portal test site
- Test Student Account: S1001
- Test Data: Sample courses with available and full seats.

## 7. Roles and Responsibilities

| Role | Name | Responsibility |
|---|---|---|
| Test Lead | Student Name | Prepares the test plan and reviews results. |
| Tester | Student Name | Designs and executes test cases. |

## 8. Schedule

| Activity | Day |
|---|---|
| Write test plan | Day 1 |
| Write test cases and RTM | Day 2 |
| Review test cases | Day 3 |
| Execute test cases | Day 4 |
| Report results | Day 5 |

## 9. Entry and Exit Criteria

**Entry Criteria:**
- Requirements are approved.
- Test site is ready.
- Test accounts are created.

**Exit Criteria:**
- All test cases have been executed.
- No open High-priority defects remain.
- Every requirement has at least one test case.

## 10. Risks

| Risk | Mitigation |
|---|---|
| Test site is not available. | Ask developers for a backup test server. |
| Course data is incorrect. | Verify course data before testing. |
| Requirements change. | Update test cases and RTM accordingly. |

## 11. Deliverables
- Test Plan
- Test Cases
- Requirement Traceability Matrix (RTM)
- Defect List