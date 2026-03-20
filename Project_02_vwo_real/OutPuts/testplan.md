# Test Plan – VWO Login Dashboard

---

## 1. Objective

This document describes the Test Plan for the VWO Login Dashboard based on the Product Requirements Document (PRD).

- Ensure secure, intuitive, and efficient access to VWO's experimentation platform.
- Minimize login friction to improve user adoption and retention.
- Support enterprise security requirements and compliance standards (GDPR, SSO, 2FA).
- Facilitate seamless onboarding and transition to the personalized VWO dashboard.

### Tech Stack:
- React 18.2.0
- jQuery 2.1.1
- JavaScript
- PostgreSQL
- Apache / Nginx

---

## 2. Scope

Testing will cover:

- **Authentication:** Standard Email/Password login, Multi-Factor Authentication (2FA), and Enterprise Single Sign-On (SSO).
- **Validation:** Real-time field validation, password strength indicators, and specialized mobile keyboard support.
- **User Experience:** Mobile responsiveness, high contrast mode, and screen reader compatibility.
- **Performance:** Ensuring page load speed is within 2 seconds.
- **Compliance:** Adherence to GDPR and enterprise security standards.
- **Roles:** QA, Developers, Test Lead.
- **Metrics:** Login success rate (Target 95%+), Page load time, Zero security incidents.

---

## 3. Inclusions

- Login Process (Email & Password with secure validation)
- Session Management (Secure tokens, timeouts, remember me)
- Multi-Factor Authentication (2FA support)
- Single Sign-On (SSO - SAML, OAuth)
- Forgot Password & Recovery Flows
- Responsive Design (Mobile-optimized, touch-friendly)
- Accessibility Features (ARIA labels, Keyboard Navigation, High Contrast)
- Theme Support (Light and Dark Mode)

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

- Windows 10/11 – Chrome, Firefox, Edge
- macOS – Safari, Chrome
- Android – Chrome (Mobile Keyboard testing)
- iOS – Safari (Touch-friendly controls testing)

---

## 5. Defect Reporting Procedure

- Identify defects (Functional, UX, Security, or Accessibility).
- Log defects with detailed steps, screenshots, and logs.
- Assign severity & priority based on business impact.
- Track in JIRA.
- Daily reporting to stakeholders during execution.

### Defect Ownership:

- Frontend: Devesh
- Backend: Sonal
- DevOps: Prajeeth

---

## 6. Test Strategy

### Test Design Techniques:
- **Equivalence Partitioning:** Applied to email formats and password complexity.
- **Boundary Value Analysis:** Applied to password length and rate-limiting thresholds.
- **Decision Tables:** Used for authentication success/failure logic (MFA vs SSO).
- **State Transition:** Testing flow from Login form to Dashboard or MFA screens.
- **Use Case Testing:** Testing "Returning User" vs "New User Discovery" paths.

### Additional Techniques:
- **Exploratory Testing:** Focused on finding edge cases in session management.
- **Error Guessing:** Testing common user mistakes during credentials entry.

---

### Execution Flow:

1. **Smoke Testing:** Verify basic login connectivity.
2. **Build Acceptance:** Reject build if primary authentication is broken.
3. **Detailed Testing:** Execute scenarios for SSO, 2FA, and Accessibility.
4. **Cross-Platform Execution:** Verify across all target devices.
5. **Defect Tracking:** Log and monitor fixes in JIRA.
6. **Final Sign-off:** Daily status reporting and metric evaluation.

---

### Testing Types:
- Smoke & Sanity Testing
- Regression & Retesting
- Functional, UI & Usability Testing
- **Security Testing:** Brute force protection, encryption, and GDPR compliance.
- **Performance Testing:** Asset optimization and page load speed (<2s).
- **Accessibility Testing:** WCAG 2.1 AA compliance and universal design principles.

---

### Best Practices:
- **Context-driven testing:** Adapting tests to VWO's brand consistency and visual appeal.
- **Shift-left testing:** Early review of authentication security specs.
- **Exploratory testing:** Unscripted testing of the Light/Dark mode transitions.
- **End-to-End testing:** Full flow from landing to the core platform post-login.

---

## 7. Test Schedule

| Task | Description |
|------|------------|
| Test Plan Creation | Finalizing test strategy based on PRD |
| Test Case Creation | Writing detailed scenarios for Login/MFA/SSO |
| Test Execution | Running tests across environments and platforms |
| Reporting | Metric analysis and summary reports |

- Duration: **2 Sprints**

---

## 8. Test Deliverables

- Test Plan (this document)
- Test Scenarios (Authentication, UX, Recovery)
- Test Cases (Valid/Invalid combinations, SSO flows)
- Defect Reports (JIRA exports)
- Test Summary Reports (KPI assessment: Success rate, Performance)

---

## 9. Entry and Exit Criteria

### Requirement Analysis

**Entry Criteria:**
- VMO PRD and Design specs received.

**Exit Criteria:**
- Requirements understood and clarified with stakeholders.

---

### Test Execution

**Entry Criteria:**
- Test cases approved and baseline established.
- Build deployed to QA Environment.

**Exit Criteria:**
- 100% of test cases executed.
- All high-priority defects resolved.
- Performance and Security criteria met.

---

### Test Closure

**Entry Criteria:**
- Execution completed and reports generated.

**Exit Criteria:**
- Test Summary Report prepared and approved.
- Metrics show 95%+ Login Success Rate.

---

## 10. Tools

- **JIRA:** Bug Tracking and workflow management.
- **Mind Mapping Tool:** Scenario brainstorming.
- **Screenshot/Video Tool:** Bug documentation.
- **Lighthouse/WAVE:** Accessibility and Performance audits.
- **Postman:** API validation for authentication services.
- **BrowserStack:** Cross-browser and device testing.

---

## 11. Risks and Mitigations

| Risk | Mitigation |
|------|-----------|
| Third-party SSO failures | Establish sandbox accounts with providers early. |
| Security vulnerabilities | Conduct early penetration tests and rate-limit audits. |
| Performance bottlenecks | Optimize assets and use CDN for global load testing. |
| Resource unavailability | Maintain clear documentation and cross-train team members. |

---

## 12. Approvals

The following documents require approval:

- Test Plan
- Test Scenarios
- Test Cases
- Summary Reports

Testing proceeds only after final approvals from stakeholders.
