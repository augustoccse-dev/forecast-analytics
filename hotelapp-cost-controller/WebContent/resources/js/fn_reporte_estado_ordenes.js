$(document).ready(function() {
	
	var baseURL=$('#contextPathHolder').attr('data-contextPath');
    
	$("#cmdBuscar").click(function(){
		
		var txtFechaGuiaIni=$("#txtFechaGuiaIni").val();
		var txtFechaGuiaFin=$("#txtFechaGuiaFin").val();

		var selIdListaPrecio=$("#selIdListaPrecio").val();
		var selEstadoEntrega=$("#selEstadoEntrega").val();
		
		if((!isEmpty(txtFechaGuiaIni)) && isEmpty(txtFechaGuiaFin)){
			txtFechaGuiaFin=txtFechaGuiaIni;
		}
		
		//--
		$.ajax({
			url : baseURL + "/consulta-reporte-estado-ordenes",
			data : {
				fechaGuiaIni: txtFechaGuiaIni,
				fechaGuiaFin:txtFechaGuiaFin,
				idListaPrecio:selIdListaPrecio,
				estadoEntrega:selEstadoEntrega
			},
			async:false,
			type : "get",
			success : function(response) {
				$("#subViewDiv").html( response );
			}
		});
		
    });
	
	
	function isEmpty(str){
        return !str.replace(/^\s+/g, '').length; // boolean (`true` if field is empty)
    }
	
});
