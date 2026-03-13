$(document).ready(function() {
	
	var baseURL=$('#contextPathHolder').attr('data-contextPath');
    
    $("#cmdSalir").click(function(){
		window.location.replace(baseURL+"/logout");
    });
	
    $("#cmdIngresar").click(function(){
		window.location.replace(baseURL+"/change-pwd");
    });
    
});
