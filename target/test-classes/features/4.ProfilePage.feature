
@profile
Feature:  to verify the Profile Page Functionality

  Scenario: to verify the business moderation menu
    Given  the user tap profile button
    Then the admin control center is displayed on profile
    Given the user tap on business moderation menu
    When the approvals page is displayed
    And the user tap on claims card
    Then the user should be verify the claims card
    
    Scenario: to verify the users card menu
    And the user tap on users card
    Then the user should be verify the users card
    And the user tap on suspend button
    Then the user should be verify toast message
    And the user tap on restore button
    Then the user should be verify the restore toast message
    And the user tap on category card
    Then the user should be verify the category card

  Scenario Outline: to verify the category name
    When the user tap on add new button
    And the user enter new category name "<categoryName>"
    Then the user tab on add category button
    Then the user should be verify the new category name
    And the usser tap on Business card
    Then the user should be verify the business card
    And the user tap on verified card
    And the user tap on feature card
    And the user tap on delete button

    Examples:
      | categoryName |
      | Vazha Ilai   |

  Scenario: to verify the Profile Pages menu
    When the user tap on Claims reviews menu
    And the user should be verify the cliams page
    And the user tap on users menu
    Then the user should be verify the Manage users menu
    And the user tap on manage category menu
    Then the users should be verify the Manage Categories menu
    And the user tap on business menu
    Then the user should be verifyb the business menu
    And the user tap on Notification
    Then the user should be verify the notification screen
