function fn(){
	
	var env = 'QA';
	var config;
	// var result = karate.callSingle('classpath:Authorization');
	// var accessToken = result.token;
    	
			
	karate.configure('connectTimeout',5000);
	karate.configure('readTimeout',5000);
	karate.log('karate.env system property was:', env);
	karate.configure('logPrettyResponse', true);
	karate.configure('logPrettyRequest', true);
	karate.configure('connectTimeout', 50000);
	karate.configure('readTimeout', 50000);
	karate.configure('ssl', true);
	karate.configure('ssl', 'TLSv1.2');
	//karate.configure('headers', {Authorization: 'Bearer ' + accessToken});
	karate.configure('retry', {count: 180, interval: 5000});
	karate.configure('continueOnStepFailure', { enabled: true, continueAfter: false, keywords: ['match', 'print']});
	
	switch (env){
	
		case 'QA':
			config = {
		
				baseUrl : 'https://694970c41282f890d2d639ed.mockapi.io/api/v1'
			
				};
				break;
		case 'UAT':
			config = {
		
				baseUrl : 'https://694970c41282f890d2d639ed.mockapi.io/api/v1'
			
				};
				break;	

	}
	

	
	return config; 
}