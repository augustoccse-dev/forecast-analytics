$(document).ready(function() {
	
	var baseURL=$('#contextPathHolder').attr('data-contextPath');

	$("#cmdReenvio").click(function (event) {
		var txtFechaComp=$("#txtFechaComp").val();
		var selIdMicros=$("#selIdMicros").val();
		var txtSerie=$("#txtSerie").val();
		var txtNumero=$("#txtNumero").val();
		
		if(valida()){
			
			$.ajax({
				url : baseURL + "/reenvia-xmlgosocket",
				data : {
					fecha:txtFechaComp,
					idMicros:selIdMicros,
					serie:txtSerie,
					numero:txtNumero
				},
				async:false,
				type : "get",
				success : function(response) {
					$("#txtRespuesta").val(response);
					$('#overlay').modal('show');
					setTimeout(function() {$('#overlay').modal('hide');}, 1000); 
				}
			});
		}
    });
	
	function valida(){
		var txtFechaComp=$("#txtFechaComp").val();
		var selIdMicros=$("#selIdMicros").val();
		var txtSerie=$("#txtSerie").val();
		var txtNumero=$("#txtNumero").val();
  		
  		if(isEmpty(txtFechaComp)){
  			alert('Indique la fecha del comprobante');
  			$("#txtFechaComp").focus();
  			$("#txtFechaComp").select();
  			return false;
  		}
  		
  		if(isEmpty(selIdMicros)){
  			alert('Indique la Micros origen');
  			$("#selIdMicros").focus();
  			$("#selIdMicros").select();
  			return false;
  		}
  		
  		if(isEmpty(txtSerie)){
  			alert('Indique el numero de serie');
  			$("#txtSerie").focus();
  			$("#txtSerie").select();
  			return false;
  		}
  		
  		if(isEmpty(txtNumero)){
  			alert('Indique el numero de comprobante');
  			$("#txtNumero").focus();
  			$("#txtNumero").select();
  			return false;
  		}
  		
  		return true;
	}
	
	function cancelBubble(e) {
		 var evt = e ? e:window.event;
		 if (evt.stopPropagation)    evt.stopPropagation();
		 if (evt.cancelBubble!=null) evt.cancelBubble = true;
	}
	
	function isEmpty(str){
        return !str.replace(/^\s+/g, '').length; // boolean (`true` if field is empty)
    }
	
	function isInt(x) {
	   var y = parseInt(x, 10);
	   return !isNaN(y) && x == y && x.toString() == y.toString();
	}
	
	 function isValidDate(sText) {
        var reDate = /(?:0[1-9]|[12][0-9]|3[01])\/(?:0[1-9]|1[0-2])\/(?:19|20\d{2})/;
        
        return reDate.test(sText);
     }
	
});


var normalize = (function() {
	  var from = "ÃÀÁÄÂÈÉËÊÌÍÏÎÒÓÖÔÙÚÜÛãàáäâèéëêìíïîòóöôùúüûÑñÇç", 
	      to   = "AAAAAEEEEIIIIOOOOUUUUaaaaaeeeeiiiioooouuuuNncc",
	      mapping = {};
	 
	  for(var i = 0, j = from.length; i < j; i++ )
	      mapping[ from.charAt( i ) ] = to.charAt( i );
	 
	  return function( str ) {
	      var ret = [];
	      for( var i = 0, j = str.length; i < j; i++ ) {
	          var c = str.charAt( i );
	          if( mapping.hasOwnProperty( str.charAt( i ) ) )
	              ret.push( mapping[ c ] );
	          else
	              ret.push( c );
	      }      
	      return ret.join( '' );
	  }
	 
	})();
