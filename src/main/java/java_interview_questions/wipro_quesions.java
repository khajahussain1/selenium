package java_interview_questions;

public class wipro_quesions {

    /*
    1. Hands-on Selenium automation experience
    2. Explain your test management tools and automation framework
    A useful answer names the tools and explains what each one does.
    “We track stories, defects, and sprint work in Jira. Acceptance criteria and supporting documentation are
    available in the story or Confluence. Our UI automation is written in Java with Selenium WebDriver and TestNG.
    We use Maven to manage dependencies and run tests, Git for source control, and Allure to publish test results.
    CI runs the selected suites when changes are pushed or a release pipeline starts.”

    Adjust that answer to match your actual project. For example, your team may use Azure DevOps, Cucumber, Extent
    Reports, or another CI system.

    A typical flow is:
    Story and acceptance criteria
          ↓
    Test scenarios and automation code
          ↓
    Pull request and code review
          ↓
    CI execution
          ↓
    Report, defect triage, and follow-up

    3. Working with a Product Owner or Business Analyst
    The image suggests asking the BA about questions. In practice, the right person depends on the question: a BA or
    Product Owner usually clarifies business rules; a developer or architect may clarify technical behavior.
    “When acceptance criteria are unclear, I first review the story and existing documentation. I write down the
    specific example or edge case that is unclear and discuss it with the Product Owner or Business Analyst. I
    record the agreed behavior in the story or team documentation so development and testing use the same expectation.
     I also keep the team informed and follow the team’s communication process.”

    Example clarification:
    “The story says the user can cancel an order. Should cancellation be allowed after shipment, or only before
    shipment? What message should the user see if cancellation is no longer allowed?”

    4. Explain your technical execution
    Be prepared to describe what you do directly: write and run tests, inspect failures, debug code, and report results.
    “I work as an individual contributor on test analysis and execution. I review the story, identify positive,
    negative, and boundary scenarios, then run the appropriate manual or automated tests. For failures, I check the
    logs and evidence, reproduce the issue, and report steps, expected behavior, actual behavior, and relevant
    environment details. I retest fixes and update the test results.”

    This helps interviewers distinguish hands-on work from high-level coordination.

    5. Testing metrics beyond defect counts
    Defect count alone does not show whether testing is effective. Useful measures include:
    - Pass rate: passed tests divided by executed tests.
    - Automation coverage: proportion of suitable scenarios covered by automation.
    - Escaped defects: defects found after release.
    - Defect reopen rate: how often a fix does not resolve the reported issue.
    - Requirements coverage: acceptance criteria or requirements linked to tests.
    - Flaky test rate: tests that fail inconsistently without a product change.
    - Execution time: how long a suite takes to provide feedback.
    Example formulas:
    Pass rate = Passed tests / Executed tests × 100
    Requirements coverage = Requirements with linked tests / Total testable requirements × 100
    “I use metrics to find risks and improve the process, not just to report a number. For example, a high pass rate
    is less useful if important requirements have no tests, or if the suite has many flaky tests.”

    6. Impact of AI on QA and the SDLC
    “AI can help generate initial test ideas, summarize logs, draft test data, and explain unfamiliar code. It can
    speed up repetitive analysis, but its output still needs review. It may miss business context or suggest tests
    that do not match the acceptance criteria. I would use approved tools, avoid putting sensitive data into
    unapproved services, and validate any generated code or test cases before relying on them.”

    Examples of appropriate uses:
    - Drafting test scenarios from acceptance criteria, then reviewing them with the team.
    - Summarizing a large failure log to identify likely causes.
    - Generating edge-case ideas for a form or API.
    - Helping explain code that you still verify and own.

    7. High-level automation framework overview
    A framework answer should cover how a test starts, where test behavior lives, and how results are reported.
    “Our framework separates test scenarios from reusable page actions and shared setup. TestNG controls test
    execution and lifecycle. Page classes contain locators and page-level actions. Utilities handle waits,
    configuration, and common operations. Maven manages dependencies, and CI runs the suite. Reports and screenshots
    help us investigate results.”

    Typical components:
    src/test/java
    tests/       TestNG test classes
    pages/       Page objects and page actions
    utilities/   Waits, configuration, helpers
    listeners/   Failure screenshots and reporting hooks

    src/test/resources
    config/      Environment configuration
    testdata/    Test data
    features/    Cucumber feature files, if used

    The key design idea is to keep reusable page interactions separate from test intent. A test should read like a
    workflow; a page object should know how to interact with that page.

    8. Annotations, assertions, Shadow DOM, and Selenium enhancements
    TestNG annotations
    Annotations mark setup, test, and cleanup methods.

    import org.testng.annotations.*;
    public class LoginTest {

    @BeforeMethod
    public void setUp() {
        // Create driver and open the application
    }

    @Test
    public void userCanLogIn() {
        // Perform test actions and assertions
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        // Close the driver, even if the test fails
        }
    }

    Common annotations include:
    - @BeforeSuite: once before the whole suite.
    - @BeforeClass: before tests in a class.
    - @BeforeMethod: before each test method.
    - @Test: marks a test.
    - @AfterMethod: cleanup after each test method.
    - @DataProvider: supplies multiple sets of test data.
    Assertions
    Assertions compare actual results with expected results. A failed assertion fails the test.

    Assert.assertEquals(
    confirmationMessage.getText(),
    "Order placed successfully");

    Assert.assertTrue(
    accountPage.isDisplayed(),
    "Account page should be visible after login");

    Use assertions to check meaningful outcomes, not just that a click command completed.
    Shadow DOM
    Some web components place their content inside a shadow root. With Selenium 4, locate the host element,
    access its shadow root, and then find the element inside it:

    WebElement shadowHost = driver.findElement(By.cssSelector("user-profile"));
    SearchContext shadowRoot = shadowHost.getShadowRoot();
    WebElement saveButton = shadowRoot.findElement(By.cssSelector("button.save"));
    saveButton.click();

    The host selector must match the actual page. If shadow roots are nested, access each root in sequence.
    Recent Selenium improvements
    Selenium 4 includes Selenium Grid 4, relative locators, and support for WebDriver BiDi features such as
    receiving browser events over a WebSocket. Selenium’s official documentation describes BiDi as a way to react
    to browser events such as network requests, console messages, and JavaScript errors. WebDriver BiDi documentation

    Selenium’s release details change over time; check the official release notes when asked about the newest
    version-specific changes.

    9. Individual contributor versus QA lead
    “My focus is hands-on contribution: analyzing requirements, designing tests, writing and maintaining automation,
    executing tests, debugging failures, and reporting defects. I collaborate with developers, product, and other
    testers, and I share risks early. I’m also comfortable contributing to process improvements, but my day-to-day
    role is technical execution.”
    Adapt this to your experience. Don’t imply you owned a team or process if you did not.

    10. Explain framework architecture, not just folders
    Interviewers may ask how a test flows through the framework. Describe the relationship between components:
    1. The runner selects a test and environment.
    2. Setup reads configuration and starts the browser.
    3. The test calls page or service actions.
    4. Page objects locate elements and perform interactions.
    5. Assertions check application behavior.
    6. Listeners capture screenshots and logs on failures.
    7. The reporting tool publishes results.
    8. CI stores the run artifacts and status.
    A simple page object example:

    public class LoginPage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    private final By username = By.id("username");
    private final By password = By.id("password");
    private final By signIn = By.id("sign-in");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void signInAs(String user, String pass) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(username))
                .sendKeys(user);
        driver.findElement(password).sendKeys(pass);
        wait.until(ExpectedConditions.elementToBeClickable(signIn)).click();
    }
    }

    11. Sprint activities
    A tester may be involved in:
    - Backlog refinement: clarify acceptance criteria and identify test risks.
    - Sprint planning: estimate testing work and identify dependencies.
    - Daily stand-up: report progress and blockers.
    - Development and testing: test completed stories and maintain automation.
    - Sprint review: demonstrate completed work and share outcomes.
    - Retrospective: identify practical improvements for the next sprint.
    “I review stories before the sprint where possible, raise questions early, and identify test data or environment
    dependencies. During the sprint, I test completed work and share blockers promptly. At the end, I contribute
    to the review and retrospective with results and improvement ideas.”

    12. Explain deployment and release activities
    A clear answer distinguishes deployment from release:
    “Deployment moves a build to an environment. Release makes a feature available to users, which may happen at the
    same time or later. Before a release, we check the build and environment, run the required smoke or regression
    tests, review open risks and defects, and share the test result. After deployment, we run smoke checks and monitor
     for issues. The exact approval and rollback steps follow the project’s release process.”

    Example release checks:
    - Correct build and environment.
    - Required test suite completed.
    - Critical defects reviewed.
    - Configuration and dependencies verified.
    - Deployment outcome recorded.
    - Post-deployment smoke checks passed.

    13. Reporting integration: Allure or Extent
    A reporting library records test outcomes and evidence. A typical integration:
    1. Add the reporting dependency.
    2. Configure a TestNG listener or adapter.
    3. Run tests through Maven or CI.
    4. Generate or publish the report.
    5. Attach screenshots, logs, or other evidence where useful.
    Example Maven command for a typical Allure setup:

    mvn clean test
    allure serve target/allure-results

    The exact plugin and command depend on the project configuration. In an interview, explain where reports are
    stored, how CI publishes them, and what evidence is attached to failed tests.

    14–15. Why use TestNG and Cucumber?
    TestNG provides test execution, setup and cleanup hooks, assertions, data providers, grouping, and parallel
    execution.
    Cucumber lets teams express behavior in Gherkin (Given, When, Then) and connect those steps to Java code.
    It can help when readable, shared scenarios are valuable to product, development, and testing.

    Example feature:
    Feature: Sign in

    Scenario: User signs in with valid credentials
    Given the user is on the sign-in page
    When the user signs in with valid credentials
    Then the account page is displayed

    Example step definition:
    @When("the user signs in with valid credentials")
    public void signInWithValidCredentials() {
    loginPage.signInAs(testUser, testPassword);
    }

    “We use Cucumber when shared, readable scenarios add value. TestNG runs the tests and provides execution features.
    We avoid putting all logic in step definitions; they call reusable page or service methods.”
    Don’t say Cucumber is required for every automation project. For a code-focused team, plain TestNG tests may be
    simpler.

    16. Testing process, traceability, STLC, and E2E
    STLC overview
    A typical Software Testing Life Cycle includes:
    1. Requirement analysis.
    2. Test planning.
    3. Test case or scenario design.
    4. Test data and environment preparation.
    5. Test execution.
    6. Defect reporting and retesting.
    7. Test closure and results summary.

    Traceability matrix
    A traceability matrix links requirements or acceptance criteria to test cases and results. It helps identify
    untested requirements and report coverage.
    Requirement	Test case	Result
    Valid user can sign in	LOGIN-001	Pass
    Invalid password shows an error	LOGIN-002	Pass
    Locked user cannot sign in	LOGIN-003	Not run
    End-to-end testing
    E2E testing checks that a user workflow works across connected parts of the system. For example:
    Sign in → Search for a product → Add to cart → Checkout → Confirm order

    “I use unit and integration results where available, then focus E2E tests on high-value user journeys.
    E2E tests can be slower and more environment-dependent, so I keep them targeted and use lower-level tests for
    broader combinations.”

    17. Automation feasibility: why, when, and who
    Why automate?
    Automation is useful when it improves repeatability and gives faster feedback for important workflows. It can
    reduce repeated manual execution, but it has an initial build and maintenance cost.
    When is a scenario suitable?
    Good candidates often:
    - Run repeatedly, such as smoke or regression scenarios.
    - Have stable requirements and UI behavior.
    - Have clear, verifiable expected results.
    - Are costly or time-consuming to repeat manually.
    Scenarios with rapidly changing UI, unclear expected behavior, or one-time exploratory goals may be better
    handled manually at first.
    Who decides and who does the work?
    “The team identifies candidates together. QA or automation engineers assess stability, repeat frequency,
    data needs, and maintenance cost. Product helps prioritize business value, and developers support testability.
    The team agrees what to automate and where it belongs.”

    
    */
}
