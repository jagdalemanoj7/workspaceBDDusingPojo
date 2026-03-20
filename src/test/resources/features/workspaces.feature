Feature: Workspace API validation

    # Positive Scenario 1
  Scenario: Create a workspace successfully
    Given I have a valid workspace payload
    When I send POST request to create workspace
    Then the response status code should be 200
    And workspace id should be generated
    And workspace name should be "Temp Workspace"

    # Positive Scenario 2
  Scenario: Get workspace by id
    Given a workspace already exists
    When I send GET request for that workspace
    Then the response status code should be 200
    And workspace name should be "Temp Workspace"

    # Positive Scenario 3
  Scenario: Modify a workspace successfully
    Given I have a valid workspace payload for PUT Request
    When I send PUT request to create workspace
    Then the response status code should be 200
    And workspace id should be generated
    And workspace name should be "Modified Temp Workspace"

    # Positive Scenario 4
  Scenario: Get workspace by id
    Given a workspace already exists
    When I send GET request for that workspace
    Then the response status code should be 200
    And workspace name should be "Modified Temp Workspace"

    # Positive Scenario 5
  Scenario: Delete workspace
    Given a workspace already exists
    When I delete the workspace
    Then the response status code should be 200
    And workspace should not exist anymore
    And the response status code should be 404
    And error name should be "workspaceNotFoundError"
    And error message should be "Workspace not found"

    # Negative Scenario 1
  Scenario: Create Workspace without workspace name
    Given I have a workspace payload without workspace name
    When I send POST request to create workspace
    Then the response status code should be 400
    And error name should be "invalidParamError"
    And error message should be "body.name should NOT be shorter than 1 characters"

    # Negative Scenario 2
  Scenario: Create Workspace with expired token
    Given I have a valid workspace payload
    When I create the workspace using json body with expired token
    Then the response status code should be 401
    And error name should be "AuthenticationError"
    And error message should be "Invalid API Key. Every request requires a valid API Key to be sent."