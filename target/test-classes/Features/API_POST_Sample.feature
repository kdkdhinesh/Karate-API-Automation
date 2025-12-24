@post

Feature: Sample test case for POST request

  Background: 
  	* def endPoint = baseUrl + '/users'
    * url endPoint
    * header Accept = 'application/json'

  #without Backgound
  Scenario: Sample test case for POST request
    * def endPoint = baseUrl + '/users'
    * url endPoint
    * request {"name": "Dhinesh","job": "Automation Test Lead"}
    * method POST
    * status 201
    * print response
    * print responseStatus

  #with Backgound
  Scenario: Sample test case for POST request2
    Given request {"name": "Mike","job": "Political leader"}
    When method POST
    Then status 201
    And print response
    And print responseStatus
    And assert responseStatus == 201
    And assert response.name == 'Mike'
    And assert response.job == 'Political leader'
    And assert response.memberId != null
    
  #with Backgound & read Request from file
  Scenario: Sample test case for POST request3
    Given def reqPath = read('classpath:RequestFiles/GET_Request.json')
    And print reqPath
    And request reqPath
    When method POST
    Then status 201
    And print response
    And print responseStatus
    And assert responseStatus == 201
    And assert response.name == 'Will'
    And assert response.job == 'Actor'
    And assert response.memberId != null