Feature:Login functionality
Scenario Outline:user going to do valid login

Given user is on the login page
When user enters valid "<username>" and "<password>"
Then user click login and validate login sucessful


Examples:
|username|password|
|john|user123a|
|john.doe|user123|