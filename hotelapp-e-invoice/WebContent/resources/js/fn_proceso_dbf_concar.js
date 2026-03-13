$(document).ready(function() {
	
	var baseURL=$('#contextPathHolder').attr('data-contextPath');
    
	$.ajax({
		url : baseURL + "/lista-dbf-concar",
		async:false,
		type : "get",
		success : function(response) {
			$("#subViewDiv").html( response );
		}
	});
	
	$("#cmdGenerar").click(function(){
		var txtFechaComprobante=$("#txtFechaComprobante").val();
		//--
		$.ajax({
			url : baseURL + "/generar-dbf-concar",
			data : {
				fechaComprobante: txtFechaComprobante
			},
			async:false,
			type : "get",
			success : function(response) {
				$("#subViewDiv").html( response );
				alert('Se genero el archivo DBF adecuadamente!');
			},
			error : function(err) {
	            alert("Error en la generacion del archivo DBF, revisar el tipo de cambio");
	        }
			
		});
    });
	
	function isEmpty(str){
        return !str.replace(/^\s+/g, '').length; // boolean (`true` if field is empty)
    }
	
});
