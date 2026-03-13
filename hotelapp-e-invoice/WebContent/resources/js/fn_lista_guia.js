$(document).ready(function() {
	
	var baseURL=$('#contextPathHolder').attr('data-contextPath');
	
	var pidGrupo=$('#pidGrupo').attr('data-contextPath');
	
	$("#cmdBuscar").click(function (event) {
			//var txtFechaGuiaIni=$("#txtFechaGuiaIni").val();
			//var txtFechaGuiaFin=$("#txtFechaGuiaFin").val();
	
			//var selIdListaPrecio=$("#selIdListaPrecio").val();
			var selIdCliente=$("#selIdCliente").val();
			
			//if((!isEmpty(txtFechaGuiaIni)) && isEmpty(txtFechaGuiaFin)){
				//txtFechaGuiaFin=txtFechaGuiaIni;
			//}
			
			//--
			$.ajax({
				url : baseURL + "/consulta-lista-guia",
				data : {
					idCliente:selIdCliente,
					pidGrupo:pidGrupo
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
	
	
	var myApp;
	myApp = myApp || (function () {
	    var pleaseWaitDiv = $('#pleaseWaitDialog');
	    return {
	        showPleaseWait: function() {
	            pleaseWaitDiv.modal('show');
	        },
	        hidePleaseWait: function () {
	            pleaseWaitDiv.modal('hide');
	        },
	    };
	})();
	
	
});


