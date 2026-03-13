$(document).ready(function() {
	
	var baseURL=$('#contextPathHolder').attr('data-contextPath');
	
	$("#cmdBuscarConsultaReferencia").click(function(){
        
        var txtNroRegistroIni=$("#txtNroRegistroIni").val();
        var txtNroRegistroFin=$("#txtNroRegistroFin").val();
        
		$.ajax({
			url : baseURL + "/buscar-consulta-descargo",
			data : {
				nroRegistroIni:txtNroRegistroIni,
				nroRegistroFin:txtNroRegistroFin
			},
			async:false,
			type : "get",
			success : function(response) {
				$("#subViewDiv").html( response );
			}
		});
		
		
    });
	
});
