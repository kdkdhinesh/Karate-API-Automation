@ignore

Feature: use basic authentication

#copy the header below and use it as a part of header in your scenario for basic auth

# to be able to use this in your scenario pass your custom username and password as a parameter to javascript function

Scenario: adding authorization to header

	* header Authorization = call read('basic-auth.js') { username: '<username>', password: "<password>"}