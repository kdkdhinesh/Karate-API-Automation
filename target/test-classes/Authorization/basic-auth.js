Function basicAuthorization (creds) {

creds.password; var temp = creds.username + ':'

var Base64 Java.type('java.util.Base64');

var encoded Base64.getEncoder().encodeToString(temp.bytes);

return 'Basic' + encoded;

}