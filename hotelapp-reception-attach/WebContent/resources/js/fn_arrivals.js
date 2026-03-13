$(document).ready(function() {
	
	var baseURL=$('#contextPathHolder').attr('data-contextPath');
    
	$("#cmdSearch").click(function (event) {
        
		var txtFechaArrival=$("#txtFechaArrival").val();
		
		if(valida()){
			$.ajax({
				url : baseURL + "/lista-arrivals",
				data : {
					fechaArrival:txtFechaArrival
				},
				async:false,
				type : "get",
				success : function(response) {
					$("#subViewDiv").html( response );
				}
			});
		}
    });
    
	function valida(){
		var txtFechaArrival=$("#txtFechaArrival").val();
  		
		if(isEmpty(txtFechaArrival)){
			alert('Indique la fecha de llegada válida.!');
  			$("#txtFechaArrival").focus();
  			$("#txtFechaArrival").select();
  			return false;
		}
		
  		return true;
	}

	function isEmpty(str){
        return !str.replace(/^\s+/g, '').length; // boolean (`true` if field is empty)
    }
	
});
