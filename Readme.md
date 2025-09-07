Cucumber BDD Hybrid Framework (UI + API)

This project is a Cucumber BDD automation framework combining:

UI testing with Selenium WebDriver using Page Object Model (POM), and

API testing with RestAssured, using POJO classes for (de)serialization.

It’s built on Java 17 with Maven dependencies.

📂 Project Structure


src
├─ main
│  └─ java
│     ├─ com.pojo
│     │  └─ FacebookPojo.java            # UI Page Object (locators + getters)
│     └─ com.utils
│        └─ LibGloabal.java              # Base class with reusable UI methods
│
└─ test
   ├─ java
   │  ├─ com.runner
   │  │  ├─ UiTestRunner.java            # Runner for UI scenarios
   │  │  └─ ApiTestRunner.java           # Runner for API scenarios
   │  │
   │  ├─ com.stepdef
   │  │  ├─ FacebookPageSteps.java       # UI step definitions
   │  │  └─ ReqresUserSteps.java         # API step definitions
   │  │
   │  ├─ com.restassured.automation      # Common API wrappers (GET/POST/PUT/DELETE)
   │  │  └─ ReqresClient.java
   │  │
   │  ├─ com.api.serialize               # Request POJOs (for POST/PUT bodies)
   │  │  └─ CreateUserRequest.java
   │  │
   │  └─ com.api.deserialize             # Response POJOs (map API responses)
   │     └─ CreateUserResponse.java
   │
   └─ resources
      └─ features
         ├─ facebook.page.feature        # UI feature(s)
         └─ reqres.user.feature          # API feature(s)




Notes

If your actual package names vary slightly (e.g., com.restassureapiautomation), keep the same ideas—only adjust the package names.

LibGloabal spelling kept as per your provided class name.

🧱 What Each Package/Class Does
com.pojo → UI Object Repository (POM)

FacebookPojo.java
Holds page locators (e.g., email, password, login) using @FindBy, provides getter methods.
This keeps UI locators in one place; step definitions only call getters.

// com/pojo/FacebookPojo.java
package com.pojo;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import com.utils.LibGloabal;

public class FacebookPojo extends LibGloabal {
    public FacebookPojo() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "email") private WebElement txtUser;
    @FindBy(id = "pass")  private WebElement txtPass;
    @FindBy(name = "login") private WebElement btnLogIn;

    public WebElement getTxtUser() { return txtUser; }
    public WebElement getTxtPass() { return txtPass; }
    public WebElement getBtnLogIn() { return btnLogIn; }
}

com.utils → Base Class & Reusables

LibGloabal.java
Your base class with reusable UI methods (launch browser, open URL, click, type, select dropdown, waits, etc.).
All step defs and POMs rely on this so code isn’t duplicated.

// com/utils/LibGloabal.java (skeleton)
package com.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LibGloabal {
    public static WebDriver driver;

    public static void launchBrowser() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }
    public static void loadUrl(String url) { driver.get(url); }
    public static void type(WebElement el, String val) { el.clear(); el.sendKeys(val); }
    public static void click(WebElement el) { el.click(); }
    public static void quit() { if (driver != null) driver.quit(); }
}

com.runner → Cucumber Runners

Separate runner for UI and runner for API.

Define features & glue paths, plugins, and tags.

// com/runner/UiTestRunner.java
package com.runner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
  features = "src/test/resources/features",
  glue = "com.stepdef",
  tags = "@UI",
  plugin = {"pretty","html:target/ui-report.html"},
  monochrome = true
)
public class UiTestRunner {}

// com/runner/ApiTestRunner.java
package com.runner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
  features = "src/test/resources/features",
  glue = {"com.stepdef"},
  tags = "@API",
  plugin = {"pretty","html:target/api-report.html"},
  monochrome = true
)
public class ApiTestRunner {}

com.stepdef → Step Definitions

FacebookPageSteps.java (UI) uses FacebookPojo + LibGloabal.

ReqresUserSteps.java (API) uses ReqresClient + POJOs.

// com/stepdef/FacebookPageSteps.java
package com.stepdef;

import com.pojo.FacebookPojo;
import com.utils.LibGloabal;
import io.cucumber.java.en.*;

public class FacebookPageSteps extends LibGloabal {
    FacebookPojo fb;

    @Given("User opens Facebook")
    public void user_opens_facebook() {
        launchBrowser();
        loadUrl("https://www.facebook.com/");
        fb = new FacebookPojo();
    }

    @When("User enters {string} and {string}")
    public void user_enters_and(String user, String pass) {
        type(fb.getTxtUser(), user);
        type(fb.getTxtPass(), pass);
    }

    @And("Clicks login")
    public void clicks_login() { click(fb.getBtnLogIn()); }

    @Then("Close the browser")
    public void close_the_browser() { quit(); }
}

// com/stepdef/ReqresUserSteps.java
package com.stepdef;

import com.api.serialize.CreateUserRequest;
import com.api.deserialize.CreateUserResponse;
import com.restassured.automation.ReqresClient;
import io.cucumber.java.en.*;
import io.restassured.response.Response;
import org.junit.Assert;

public class ReqresUserSteps {
    Response response;

    @Given("I prepare a create-user payload")
    public void i_prepare_payload() {
        // Prepared in step below (just a flow placeholder)
    }

    @When("I send POST to reqres with name {string} and job {string}")
    public void i_send_post(String name, String job) {
        CreateUserRequest body = new CreateUserRequest(name, job);
        response = new ReqresClient().createUser(body);
    }

    @Then("Status should be {int}")
    public void status_should_be(int code) {
        Assert.assertEquals(code, response.getStatusCode());
    }

    @And("Response should contain the same name {string}")
    public void response_should_contain_name(String name) {
        CreateUserResponse resp = response.as(CreateUserResponse.class);
        Assert.assertEquals(name, resp.getName());
    }
}

com.restassured.automation → API Client

A thin wrapper around RestAssured for reusability (GET/POST/PUT/DELETE).

// com/restassured/automation/ReqresClient.java
package com.restassured.automation;

import static io.restassured.RestAssured.given;
import io.restassured.response.Response;
import com.api.serialize.CreateUserRequest;

public class ReqresClient {
    private static final String BASE = "https://reqres.in";

    public Response createUser(CreateUserRequest body) {
        return given()
            .baseUri(BASE)
            .header("Content-Type","application/json")
            .body(body)
        .when()
            .post("/api/users")
        .then()
            .extract().response();
    }

    // add: getUser(id), updateUser(id, body), deleteUser(id) etc.
}

com.api.serialize → Request POJOs
// com/api/serialize/CreateUserRequest.java
package com.api.serialize;

public class CreateUserRequest {
    private String name;
    private String job;

    public CreateUserRequest() {}
    public CreateUserRequest(String name, String job) {
        this.name = name; this.job = job;
    }
    public String getName() { return name; }
    public String getJob()  { return job;  }
    public void setName(String name) { this.name = name; }
    public void setJob(String job)   { this.job = job;   }
}

com.api.deserialize → Response POJOs
// com/api/deserialize/CreateUserResponse.java
package com.api.deserialize;

public class CreateUserResponse {
    private String name;
    private String job;
    private String id;
    private String createdAt;

    public String getName() { return name; }
    public String getJob() { return job; }
    public String getId() { return id; }
    public String getCreatedAt() { return createdAt; }

    public void setName(String name) { this.name = name; }
    public void setJob(String job) { this.job = job; }
    public void setId(String id) { this.id = id; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }
}

🧾 Feature Files (Gherkin)

src/test/resources/features/facebook.page.feature

@UI
Feature: Facebook page login

  Scenario: Validate login flow fields are interactable
    Given User opens Facebook
    When User enters "test@example.com" and "secret"
    And Clicks login
    Then Close the browser


src/test/resources/features/reqres.user.feature

@API
Feature: Reqres user APIs

  Scenario: Create user
    Given I prepare a create-user payload
    When I send POST to reqres with name "Susi" and job "Engineer"
    Then Status should be 201
    And Response should contain the same name "Susi"

⚙️ Tech & Dependencies

Java: 17

Maven: latest

Cucumber: io.cucumber (JUnit runner shown)

Selenium WebDriver: 4.x

RestAssured: 5.x

Jackson (ships with RestAssured; add jackson-databind if needed)

pom.xml (essentials)

<dependencies>
  <!-- Selenium -->
  <dependency>
    <groupId>org.seleniumhq.selenium</groupId>
    <artifactId>selenium-java</artifactId>
    <version>4.21.0</version>
  </dependency>

  <!-- Cucumber + JUnit -->
  <dependency>
    <groupId>io.cucumber</groupId>
    <artifactId>cucumber-java</artifactId>
    <version>7.14.0</version>
  </dependency>
  <dependency>
    <groupId>io.cucumber</groupId>
    <artifactId>cucumber-junit</artifactId>
    <version>7.14.0</version>
    <scope>test</scope>
  </dependency>

  <!-- RestAssured -->
  <dependency>
    <groupId>io.rest-assured</groupId>
    <artifactId>rest-assured</artifactId>
    <version>5.4.0</version>
    <scope>test</scope>
  </dependency>

  <!-- (Optional) Jackson explicitly -->
  <dependency>
    <groupId>com.fasterxml.jackson.core</groupId>
    <artifactId>jackson-databind</artifactId>
    <version>2.17.1</version>
  </dependency>

  <!-- (Optional) WebDriverManager if you prefer it -->
  <dependency>
    <groupId>io.github.bonigarcia</groupId>
    <artifactId>webdrivermanager</artifactId>
    <version>5.9.2</version>
  </dependency>
</dependencies>

▶️ How to Run

Run all tests

mvn test


Run only UI

mvn test -Dcucumber.filter.tags="@UI"


Run only API

mvn test -Dcucumber.filter.tags="@API"


Run specific runner from IDE

UiTestRunner → UI features

ApiTestRunner → API features

🔍 Serialization & Deserialization (API)

Request: Build a POJO (CreateUserRequest) and pass it to .body(...). RestAssured + Jackson serialize it to JSON.

Response: Map back to a POJO (CreateUserResponse) via response.as(CreateUserResponse.class) for typed assertions.

🧰 Troubleshooting

Feature step not navigating to StepDef (Ctrl/Cmd + Click not working)

Ensure glue = "com.stepdef" in your Runner matches the package of your step classes.

Ensure your step annotations are io.cucumber.java.en.* (not mixed with old cucumber.api.java.en).

415 Unsupported Media Type (API)

Add header: Content-Type: application/json.

Ensure body is valid JSON or a POJO (not a malformed string).

ChromeDriver / Chrome version mismatch

Prefer WebDriverManager to keep drivers in sync, or keep your local driver updated.

If using corporate laptop/proxy, allow ChromeDriver local connections.

Facebook shows “Something went wrong”

Add small waits before/after loadUrl.

Consider retrying driver.navigate().to(url) once.

Use explicit waits for expected elements.

✅ Why This Design

POM for UI: All locators/actions in com.pojo; step definitions stay clean.

Reusable base: LibGloabal centralizes browser and common actions.

Clean API layer: Request/Response POJOs in com.api.serialize / com.api.deserialize; REST calls centralized in com.restassured.automation.

Two runners: Easy to run UI-only or API-only suites.

Features separated: UI and API feature files live in src/test/resources/features with clear names.

If you want, I can also add:

A Hooks class for before/after scenario setup (screenshots on failure, quit browser),

A parallel execution sample using TestNG,

A config loader (env URLs, timeouts) to avoid hardcoding.