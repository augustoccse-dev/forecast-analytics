$(document).ready(function() {
	
	var baseURL=$('#contextPathHolder').attr('data-contextPath');
    
	$("#cmdBuscar").click(function(){
		var txtFechaIni=$("#txtFechaIni").val();
		var txtFechaFin=$("#txtFechaFin").val();
		
		if((!isEmpty(txtFechaIni)) && isEmpty(txtFechaFin)){
			txtFechaFin=txtFechaIni;
		}
		
		//--
		$.ajax({
			url : baseURL + "/consulta-reporte-inventarios",
			data : {
				fechaIni: txtFechaIni,
				fechaFin:txtFechaFin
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
