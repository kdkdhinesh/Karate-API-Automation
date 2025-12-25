@delete

Feature: Sample test case for DELETE request

  Background: 
  	* def endPoint = baseUrl + '/users?name=Will'
    * url endPoint
    * header Accept = 'application/json'

  #without Backgound
  Scenario: Sample test case for DELETE request
  	* def endPoint = baseUrl + '/users/48'
  	* url endPoint
    * method DELETE
    * status 200
    * print response
    * print responseStatus
    * assert responseStatus == 200
    

    

