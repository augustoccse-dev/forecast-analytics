$(document).ready(function() {
	
	var baseURL=$('#contextPathHolder').attr('data-contextPath');
    
    $("#login-form").submit(function(e){
        e.preventDefault();
        
        alert('mensaje');
		
		var ruc = $("#inputCorreo").val();
		$.ajax({
			url : baseURL + "/registro",
			data : {
				ruc : ruc
			},
			async:false,
			type : "get",
			success : function(exito) {
				window.location.replace(baseURL+"/registro");
			}
		});
		
    });

	
	
});
