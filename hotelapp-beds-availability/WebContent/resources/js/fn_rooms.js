$(document).ready(function() {
	
	var baseURL=$('#contextPathHolder').attr('data-contextPath');
    
    $("#cmdSalir").click(function(){
		window.location.replace(baseURL+"/");
    });
	
    $("#cmdIngresar").click(function(){
		window.location.replace(baseURL+"/change-pwd");
    });
    
});
