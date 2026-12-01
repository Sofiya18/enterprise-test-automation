Feature: Demo authentication
 Scenario: Valid login
  Given the demo login page
  When I sign in as "standard_user"
  Then inventory is visible
 Scenario: Locked account
  Given the demo login page
  When I sign in as "locked_out_user"
  Then an error is visible