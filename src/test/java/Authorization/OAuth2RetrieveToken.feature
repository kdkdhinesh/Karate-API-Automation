@ignore

Feature: This feature file is only for reference. You may not be able to execute it until you provide your project specific token url, tokenrequestbody & headers

##Note: This is sample request to the retrieve the authorization token which helps to speak to IG. The request is in the form of a plain text

## Update this feature file with your project specific details and remove the comments and rename the Feature name etc

## This feature file is called from oAuth TwoUseToken.feature

#The credentials for the request like user name, password, scope will be passed from oAuthTwoUseToken.feature

## Sample tokenUrl = 'https://auth-uat.equifax.com/ICCERTSTS/oidctoken.aspx'

## Sample headers = { "Content-Type":"application/x-www-form-urlencoded", "Authorization":"Basic MidkZjgyMTUyM2NJNGHONT11ZTUwYmMyNmE4MjMwZ6Y6ZmF1ZWNmZTg4OTcyYzY40THwZ)

Background:


* def tokenUrl = "

* def tokenrequestbody = 'username=" +username+ '&password=' +password+ '&grant_type=password&scope='+scope+

* configure headers = { "Content-Type":"<Add Content Type>", "Authorization":"<Add Authorization>"}


Scenario: Send a request and retrieve the token and create the bearer token

	Given url tokenUrl And request tokenrequestbody When method post

	Then status 200