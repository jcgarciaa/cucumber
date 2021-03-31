Feature: Secure Render API

  Scenario: Processing a secure render validation returns a valid response
    Given I have a "valid" file to process
    When I submit a process secure render request
    Then I expect to see the response status code "200"
    And I expect to see a valid secure render response
