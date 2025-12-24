@get

Feature: Sample test case for GET request

  Background: 
  	* def endPoint = baseUrl + '/users/29'
    * url endPoint
    * header Accept = 'application/json'

  #without Backgound
  Scenario: Sample test case for GET request
  	* def endPoint = baseUrl + '/users'
    * url endPoint
    * print endPoint
    * method GET
    * status 200
    * print response
    * print responseStatus

  #with Backgound
  Scenario: Sample test case for GET request2
    
    * method GET
    * status 200
    * print response
    * print responseStatus
    * assert responseStatus == 200
    * assert response.name == 'Alfredo Goyette PhD'
    * assert response.job == 'National Paradigm Strategist'
    * assert response.memberId == 29
