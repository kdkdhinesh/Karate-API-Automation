@put

Feature: Sample test case for PUT request

  Background: 
  	* def endPoint = baseUrl + '/users/5'
    * url endPoint
    * header Accept = 'application/json'
 
  #without Backgound
  Scenario: Sample test case for PUT request
  	* def endPoint = baseUrl + '/users/2'
    * url endPoint
    * request {"name": "Selva","job": "UI-UX Designer"}
    * method PUT
    * status 200
    * print response
    * print responseStatus

  #with Backgound
  Scenario: Sample test case for PUT request2
    * request {"name": "Dhinesh","job": "Tester"}
    * method PUT
    * status 200
    * print response
    * print responseStatus
    * assert responseStatus == 200
    * assert response.name == 'Dhinesh'
    * assert response.job == 'Tester'