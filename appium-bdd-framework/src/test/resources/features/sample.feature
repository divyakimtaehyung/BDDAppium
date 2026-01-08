Feature: Sample Appium Test

  Scenario: Login tap
    Given app is launched on "android"
    When user taps login
    Then close app
