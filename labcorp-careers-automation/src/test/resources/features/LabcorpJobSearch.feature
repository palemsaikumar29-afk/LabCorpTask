# Feature file: describes the behavior under test in plain-English Gherkin syntax
# Tag used to select this feature when running Cucumber from the command line
@labcorp @careers
# The Feature keyword names the overall capability being tested
Feature: Labcorp Careers IT Jobs - Senior Software Engineer posting verification
  As a prospective Labcorp applicant
  I want to find the Senior Software Engineer posting under IT Jobs
  So that I can review its details and start an application

  # Background runs before every Scenario in this file
  Background:
    # Step that launches Chrome and navigates to the Labcorp homepage
    Given the user opens Chrome and navigates to the Labcorp homepage

  # The single end-to-end scenario requested by the assignment
  @jobSearch @smoke
  Scenario: Locate Senior Software Engineer under IT Jobs and verify posting details
    # Step 2: locate and click the Careers link from the homepage
    When the user clicks the Careers link
    # Step 3: scroll down the careers landing page and click the IT Jobs link
    And the user scrolls to and clicks the IT Jobs link
    # Step 4: click into the specific job result to open the full posting
    And the user selects the job listing titled "Senior Software Engineer"
    # Step 5a: verify the job title on the posting page
    Then the job posting title should be "Senior Software Engineer"
    # Step 5b: verify the job location on the posting page
    And the job posting location should be "Bloomfield, Connecticut, United States of America"
    # Step 5c: verify the job id on the posting page
    And the job posting Job ID should be "269513"
    # Step 5d-1: verify the first Job Responsibilities bullet
    # PLACEHOLDER TEXT: replace with the real first bullet copied from the live posting
    And the first job responsibility should read "Design, develop, and support application‑level software for laboratory automation equipment, including liquid‑handling and instrument‑tending robotic systems."
    # Step 5d-2: verify the second Job Responsibilities bullet
    # PLACEHOLDER TEXT: replace with the real second bullet copied from the live posting
    And the second job responsibility should read "Develop and maintain embedded and networked automation software from design and prototyping through production and post‑deployment support."
    # Step 5d-3: verify the third Job Responsibilities bullet
    # PLACEHOLDER TEXT: replace with the real third bullet copied from the live posting
    And the third job responsibility should read "Partner with Manufacturing Engineering to develop bring‑up, testing, and diagnostic software for automation equipment."
    # Step 6: click Apply Now and confirm the job title carries over to the application page
    When the user clicks the Apply Now button
    # Step 6 assertion: title matches on the application page
    Then the application page job title should be "Senior Software Engineer"
    # Step 7: navigate back to the careers landing page
    When the user clicks Careers Home
    # Final check confirming we are back on the careers home/landing page
    Then the user should see the careers home page