$(document).ready(function() {
	
	var baseURL=$('#contextPathHolder').attr('data-contextPath');
    
    $("#frmMantenimiento").submit(function(e){
        e.preventDefault();
        
		var txturlbi = $("#txtURLBI").val().trim();
		
		if(!isEmpty(txturlbi)){
			$.ajax({
				url : baseURL + "/update-urlbi",
				data : {
					url : txturlbi
				},
				async:false,
				type : "get",
				success : function(exito) {
					window.location.replace(baseURL+"/registro-mantenimiento");
				}
			});
		}else{
			e.stopPropagation();
		}
		
    });
    
    function isEmpty(str){
        return !str.replace(/^\s+/g, '').length; // boolean (`true` if field is empty)
    }
    
});
