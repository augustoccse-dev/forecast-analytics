<%@page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/common/taglibs.jsp"%>

<!DOCTYPE html>
<html lang="en">
<head>
	<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
</head>

<body>
<table id="tmante" cellspacing="0" cellpadding="0" class="cell-border display compact" style="width:100%" >
							<thead>
								<tr>
									<th>Id</th>
									<th>Fecha Comp.</th>
									<th>Cliente</th>
									<th align="right">Cantidad</th>
									<th>Servicio</th>
									<th>Detalle Servicio</th>
									<th>Clasificacion</th>
									<th>Usuario</th>
								</tr>
							</thead>
							<tbody>
								<c:forEach items="${lista}" var="co"  varStatus="item" >
								<tr>							
									<td>
										${co.nroGuia}
									</td>
									<td>
										${co.fechaGuia}
									</td>
									<td>
										${co.denominacionCliente}
									</td>
									<td align="right">
										${co.cantidad}
									</td>
									<td>
										${co.servicio}
									</td>
									<td>
										${co.detalleServicio}
									</td>
									<td>
										${co.clase}
									</td>
									<td>
										${co.usuario}
									</td>
								</tr>
							</c:forEach>
							<tbody>
						</table>
	<script>
	$(document).ready(function() {
		$('#tmante').DataTable( {
	    	"scrollY":        500,
	        "scrollCollapse": true,
	        "jQueryUI":       true,
	        "bFilter": true,
	        "pageLength": 100,
	        dom : 'Bfrtip',
			buttons : ['excel']
	    		} );
		});
	</script>
	
	
	<STYLE TYPE="text/css">
	<!--
	TD{font-family: Arial; font-size: 8pt;}
	TH{font-family: Arial; font-size: 8pt;}
	--->
	</STYLE>

</body>
</html>