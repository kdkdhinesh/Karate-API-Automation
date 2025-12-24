@ignore

Feature: This feature file is for reference.

## You may not be able to execute it until you provide your project specific details

## We are reading bearer token from another feature file by calling it.

## and adding that access token to our request header as shown below in the background.

## You can add the values of endPointUrl, headers directly/ can include inside template directory and read it

Background:

	* def endPointUrl = "

	* configure headers = "

	* def tokenResponse = call read('classpath:com/features/oauth2Parameterized/oAuthTwoRetrieveToken.feature'){username:"<Add User Name>", password:"<Add Password>", scope:"<Add scope>"}

	* def accessToken = tokenResponse.response.access_token

	* header Authorization = 'Bearer accessToken

@MicroServiceTest

Scenario: Send a request using the created headers above and ensure you get the response directly from microservice

	Given url endPointUrl 
	And request baseJsonRequest 
	When method post
	Then status 200