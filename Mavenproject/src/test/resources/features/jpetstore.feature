@JPet
Feature: JPetStore Login and Navigation

Scenario: Login and navigate and logout

  Given User is on JPetStore homepage
  When User clicks on Sign In
  And User enters username "j2ee" and password "j2ee"
  Then User clicks on Fish
  And User logs out
  Then User closes browser
