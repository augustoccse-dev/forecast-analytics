$(document).ready(function() {
	
	var baseURL=$('#contextPathHolder').attr('data-contextPath');
    
    $("#cmdIngresar").click(function(){
        
		var pusername = $("#username").val();
		var ppasswd = $("#passwd").val();
		
		$.ajax({
			url : baseURL + "/login-usuario",
			data : {
				username : pusername,
				passwd:ppasswd
			},
			async:false,
			type : "get",
			success : function(result) {
				window.location.replace(baseURL+"/registro-guia");
			},
			error: function (e){
				alert("Usuario no registrado o Password incorrecto!");
			}
		});
		
    });

	
	
});
