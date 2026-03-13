$(document).ready(function() {
	
	var baseURL=$('#contextPathHolder').attr('data-contextPath');
    
	$.ajax({
		url : baseURL + "/lista-lista-precio",
		async:false,
		type : "get",
		success : function(response) {
			$("#subViewDiv").html( response );
		}
	});
	
	$("#cmdDelAceptar").click(function(){
		var hIdListaPrecio=$("#hIdListaPrecioDelete").val();
		var txtDenominacion = $("#txtDenominacionDelete").val().trim().toUpperCase();
        	
		$.ajax({
			url : baseURL + "/eliminar-lista-precio-rm",
			data : {
				idListaPrecio: hIdListaPrecio
			},
			async:false,
			type : "get",
			success : function(exito) {
				$("[data-dismiss=modal]").trigger({ type: "click" });
				window.location.replace(baseURL+"/mante-lista-precios");
			}
		});
    });
	
	$("#cmdNuevoListaPrecio").click(function(e){
		var hIdListaPrecio=$("#hIdListaPrecio").val();
		$.ajax({
			url : baseURL + "/init-registro-lista-precio",
			data : {
				idListaPrecio: hIdListaPrecio
			},
			async:false,
			type : "get",
			success : function(exito) {
				window.location.replace(baseURL+"/registro-lista-precio");
			}
		});
    });
	
	
		
});
