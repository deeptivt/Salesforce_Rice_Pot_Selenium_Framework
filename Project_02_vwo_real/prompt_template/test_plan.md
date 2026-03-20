# Test Plan – VWO.com

---

## 1. Objective

This document describes the Test Plan for the VWO application.

- Perform A/B testing and measure impact across systems  
- Import and analyze metrics from experiments  
- Track leading and lagging indicators  
- Monitor guardrail metrics to stop poor experiments early  

### Tech Stack:
- React 18.2.0  
- jQuery 2.1.1  
- JavaScript  
- PostgreSQL  
- Apache / Nginx  

---

## 2. Scope

Testing will cover:

- UI, checkout, search functionality, mobile compatibility  
- Manual, Automation, Performance, Accessibility testing  
- Cross-browser, OS, and device testing  
- Metrics: defect count, execution time, user satisfaction  
- Roles: QA, Developers, Test Lead  
- Timeline and milestones  
- Tools and infrastructure  

---

## 3. Inclusions

- Login  
- Dashboard  
- Create Campaign  
- Editor  
- Run on Website  

---

## 4. Test Environments

### Environments:

| Name     | URL            |
|----------|----------------|
| QA       | qa.vwo.com     |
| Pre Prod | preprod.vwo.com|
| UAT      | uat.vwo.com    |
| Prod     | app.vwo.com    |

### Platforms:

- Windows 10 – Chrome, Firefox, Edge  
- macOS – Safari  
- Android – Chrome  
- iOS – Safari  

---

## 5. Defect Reporting Procedure

- Identify defects (functional, UX, technical)  
- Log defects with steps, screenshots, logs  
- Assign severity & priority  
- Track in JIRA  
- Daily reporting to stakeholders  

### Defect Ownership:

- Frontend: Devesh  
- Backend: Sonal  
- DevOps: Prajeeth  

---

## 6. Test Strategy

### Test Design Techniques:
- Equivalence Partitioning  
- Boundary Value Analysis  
- Decision Tables  
- State Transition  
- Use Case Testing  

### Additional Techniques:
- Exploratory Testing  
- Error Guessing  

---

### Execution Flow:

1. Smoke Testing  
2. Reject build if failed  
3. Perform detailed testing  
4. Execute across environments  
5. Log defects in JIRA  
6. Daily status reporting  

---

### Testing Types:
- Smoke & Sanity Testing  
- Regression & Retesting  
- Functional, UI & Usability Testing  

---

### Best Practices:
- Context-driven testing  
- Shift-left testing  
- Exploratory testing  
- End-to-End testing  

---

## 7. Test Schedule

| Task | Description |
|------|------------|
| Test Plan Creation | Planning phase |
| Test Case Creation | Writing scenarios |
| Test Execution | Running tests |
| Reporting | Summary reports |

- Duration: **2 Sprints**

---

## 8. Test Deliverables

- Test Plan  
- Test Scenarios  
- Test Cases  
- Defect Reports  
- Test Summary Reports  

---

## 9. Entry and Exit Criteria

### Requirement Analysis

**Entry Criteria:**
- Requirements received  

**Exit Criteria:**
- Requirements understood  
- Clarifications completed  

---

### Test Execution

**Entry Criteria:**
- Test cases approved  
- Application ready  

**Exit Criteria:**
- Execution completed  
- Defects logged  

---

### Test Closure

**Entry Criteria:**
- Test execution completed  

**Exit Criteria:**
- Test summary report prepared  

---

## 10. Tools

- JIRA (Bug Tracking)  
- Mind Mapping Tool  
- Screenshot Tool  
- MS Word / Excel  

---

## 11. Risks and Mitigations

| Risk | Mitigation |
|------|-----------|
| Resource unavailable | Backup planning |
| Build not working | Work on parallel tasks |
| Limited time | Increase resources |

---

## 12. Approvals

The following documents require approval:

- Test Plan  
- Test Scenarios  
- Test Cases  
- Reports  

Testing proceeds only after approvals.