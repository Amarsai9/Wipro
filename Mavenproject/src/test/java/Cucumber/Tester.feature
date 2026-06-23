Feature: About Testers
 
In order to get a high paid job in IT,
As a Tester I want to learn Automation concepts

@Smoke 
Scenario Outline: I am a tester
Given I am a "<type>" tester
When I apply for a job
Then I got "<paid>" paid job
And I am "<self_satisfaction>" satisfied with my salary
But my parents are "<parents_satisfaction>" satisfied

Examples:
|type      |paid        |self_satisfaction|parents_satisfaction|
|manual    |less        |not              |still               |
|Automation|high        |highly           |also more           |
|API       |decent      |very much		  |also more		   |
