$(document).ready(function() {
	
	var baseURL=$('#contextPathHolder').attr('data-contextPath');
    
    $("#cmdRegistrar").click(function(){
        
		var pusername = $("#email").val();
		var ppasswd1 = $("#passwd1").val();
		var ppasswd2 = $("#passwd2").val();
		
		if(EmailValidate()){
			$.ajax({
				url : baseURL + "/registro-usuario",
				data : {
					username: pusername,
					passwd1:ppasswd1,
					passwd2:ppasswd2
				},
				async:false,
				type : "get",
				success : function(result) {
					window.location.replace(baseURL+"/registro-comp");
				},
				error: function (e){
					alert("Usuario no registrado o Password incorrecto!");
				}
			});
			
		}else{
			alert("Email validaiton failed");
		}
		
    });

    
    function EmailValidate() {
    	 var numericExpression = /^\w+([-+.']\w+)*@\w+([-.]\w+)*\.\w+([-.]\w+)*$/
		 var elem = $("#email").val();
		 if (elem.match(numericExpression))
		 	return true;
		 else
			 return false;
	}
	
});
