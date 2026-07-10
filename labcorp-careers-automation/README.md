# Labcorp Careers – Selenium + Cucumber (BDD) Automation

Automates: labcorp.com → Careers → scroll to IT Jobs → open "Senior Software Engineer"
posting → verify title/location/Job ID/responsibilities → Apply Now → verify title
carried over → Careers Home.

## 1. Prerequisites to install

| Tool | Why | Link |
|---|---|---|
| **Java JDK 25+** | Runs the Selenium/Cucumber Java code | https://adoptium.net |
| **Maven 3.9+** | Builds the project & manages dependencies | https://maven.apache.org/download.cgi |
| **Google Chrome** | Browser under test | https://www.google.com/chrome |
| **VS Code** | Already installed ✅ | — |

Verify installs in a terminal:
```
java -version
mvn -version
```

## 2. VS Code extensions to install

Open VS Code → Extensions (Ctrl+Shift+X) → install these:

1. **Extension Pack for Java** (id: `vscjava.vscode-java-pack`) — Publisher: Microsoft.
   Bundles the Java language server, debugger, test runner, and Maven support.
2. **Cucumber (Gherkin) Full Support** (id: `alexkrechik.cucumberautocomplete`) — Publisher: Alexander Krechik.
   Gives syntax highlighting, autocomplete, and step-definition jump-to-source for `.feature` files.
3. **Maven for Java** (id: `vscjava.vscode-maven`) — usually included in the Java Extension Pack above, but install directly if missing.
4. *(Optional but recommended)* **GitLens** — for source control history if you put this in git.

### Cucumber extension settings
Add this to `.vscode/settings.json` (already included in this project) so step definitions
auto-link to the feature file:
```json
{
  "cucumberautocomplete.steps": [
    "src/test/java/com/labcorp/careers/stepdefinitions/*.java"
  ],
  "cucumberautocomplete.syncfeatures": "src/test/resources/features/*.feature"
}
```

## 3. Folder structure to create in VS Code

Open VS Code → File → Open Folder → select (or create) this folder:

```
labcorp-careers-automation/                     <-- open THIS folder in VS Code
├── pom.xml
├── README.md
└── src
    └── test
        ├── java
        │   └── com
        │       └── labcorp
        │           └── careers
        │               ├── runner
        │               │   └── TestRunner.java
        │               ├── stepdefinitions
        │               │   ├── Hooks.java
        │               │   └── CareersSteps.java
        │               ├── pages
        │               │   ├── HomePage.java
        │               │   ├── CareersLandingPage.java
        │               │   ├── ITJobsPage.java
        │               │   ├── JobListingPage.java
        │               │   └── ApplicationPage.java
        │               └── utils
        │                   └── DriverFactory.java
        └── resources
            └── features
                └── LabcorpJobSearch.feature
```

All files above are already created for you in this delivered project — you just need
to open the folder and let Maven download dependencies.

## 4. Imports — already handled

You do **not** need to manually add imports. Every `.java` file already contains its
required `import` statements at the top (Selenium, Cucumber, JUnit, WebDriverManager).
Maven's `pom.xml` declares the actual dependency versions; VS Code's Java extension will
download them automatically the first time you open the project (Java Projects panel →
it will show "Loading" briefly).

## 5. How to run

**Option A — Terminal (recommended, most reliable):**
```
cd labcorp-careers-automation
mvn clean test
```

**Option B — VS Code Testing panel:**
1. Let the Java extension finish indexing (bottom-right progress bar).
2. Open `TestRunner.java`.
3. Click the green ▶ "Run Test" CodeLens link above the class declaration.

Chrome will launch automatically (WebDriverManager downloads the matching ChromeDriver
the first time you run — this requires internet access) and step through the scenario.

An HTML report is generated at:
```
target/cucumber-reports/report.html
```

## 6. Important note on selectors and placeholder text

Job-board sites like careers.labcorp.com render content dynamically, change their
DOM/CSS classes periodically, and can serve different content to automated tools than
to a real browser (e.g. a bot-detection fallback page). The locators in `pages/*.java`
are written to be realistic and are marked with `// NOTE:` comments wherever you should
re-confirm the exact `id`/`class`/text against the **live** page using Chrome DevTools
(right-click an element → Inspect) before your first real run.

The three "Job Responsibilities" bullet assertions in `LabcorpJobSearch.feature` are
currently **PLACEHOLDER TEXT** (clearly marked with `# PLACEHOLDER TEXT:` comments) —
open the live posting at
https://careers.labcorp.com/global/en/job/269513/Senior-Software-Engineer in Chrome,
copy the real bullet text from the "Job Responsibilities" section, and paste it in to
replace the placeholders before running for real. Job Title, Location (`Bloomfield,
Connecticut, United States of America`), and Job ID (`269513`) are already set based on
that specific posting.

## 7. Wait strategy used

- **Explicit waits** (`WebDriverWait` + `ExpectedConditions`) are used before every
  interaction: `visibilityOfElementLocated`, `elementToBeClickable`,
  `presenceOfElementLocated`.
- A small **implicit wait** (2s) is set as a safety net in `DriverFactory`.
- No `Thread.sleep()` is used anywhere, avoiding flaky, slow tests.

## 8. Locator strategies used (By types)

At least three distinct `By` types are used across the project:
- `By.id` — Apply Now button
- `By.linkText` — Careers link, IT Jobs link, Careers Home link
- `By.cssSelector` — job title, location, IT Jobs result links, application title
- `By.xpath` — Job ID, Job Responsibilities bullets
