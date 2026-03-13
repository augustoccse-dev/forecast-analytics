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
    /*
	function setFormParameter(id){
		var baseURL=$('#contextPathHolder').attr('data-contextPath');
		var hIdEvento=document.getElementById('hIdEvento'+id+'');
		var vFileName=hIdEvento.value;			
		$.ajax({
			url : baseURL + "/reenvia-gosocket",
			data : {
				fileName:vFileName
			},
			async:false,
			type : "get",
			contentType: "application/json", 
			dataType : 'json',
			success : function(target) {
				alert('Se re envia el CRD a Gosocket !');
			}
		});
	}
	*/
	
	$("#cmdDelAceptar").click(function(){
		var vFileName=$("#hIdDelete").val();
		$.ajax({
			url : baseURL + "/reenvia-gosocket",
			data : {
				fileName:vFileName
			},
			async:false,
			type : "get",
			contentType: "application/json", 
			dataType : 'json',
			success : function(target) {
				alert('Se re envia el CRD a Gosocket !');
			}
		});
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
