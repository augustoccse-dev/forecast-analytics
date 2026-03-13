<!DOCTYPE html>

<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ include file="/common/taglibs.jsp"%>

<html>
<head>
</head>

<body>
<table id="example" cellspacing="0" cellpadding="0" class="cell-border display compact" style="width:100%" >
							<thead>
								<tr>
									<th>Nro</th>
									<th>Fecha</th>
									<th>Nombres</th>
									<th>CheckIn</th>
									<th>CheckOut</th>
									<th>Email</th>
									<th>NickName</th>
									<th>Usuario</th>
									<th>Area</th>
									<th>Estado</th>
									<th>Valida</th>
									<c:if test="${(p_usuario.perfilId eq 9)}">
										<th></th>
									</c:if>	
								</tr>
							</thead>
							<tbody>
								<c:forEach items="${listaConsultaReferencia}" var="co"  varStatus="item" >
								<tr>							
									<td>
										${co.nroRegistro}
									</td>
									<td>
										${co.fechaRegistro}
									</td>
									<td>
										${co.apellidosCliente}, ${co.nombresCliente}
									</td>
									<td>
										${co.checkinCliente}
									</td>
									<td>
										${co.checkoutCliente}
									</td>
									<td>
										${co.correoCliente}
									</td>
									<td>
										${co.nickName}
									</td>
									<td>
										${co.username}
									</td>
									<td>
										${co.areaDenominacion}
									</td>
									<td>
										${co.estadoReferencia}
									</td>
									<td>
										${co.fechaValidado}
									</td>
									
									<c:if test="${(p_usuario.perfilId eq 9)}">
										<td>
											<c:if test="${(co.validado eq 'S')}">
												<input type="hidden" id="vIdReferencia${item.index}" value="<c:out value="${co.idReferencia}"/>">
												<input type="hidden" id="vIdEstadoReferencia${item.index}" value="<c:out value="${co.idEstadoReferencia}"/>">
																
												<a href="#" onclick="setParameter(${item.index})" data-toggle="modal" data-target="#modalDelValidate"> 
													<i class="entypo-lock-open"></i>
												</a>
											</c:if>
										</td>
									</c:if>	
								</tr>
							</c:forEach>
							<tbody>
						</table>
						
	<script>
		$(document).ready(function() {
		    $('#example').dataTable( {
		    	"scrollY":        400,
		        "scrollCollapse": true,
		        "jQueryUI":       true,
		        "bFilter": false,
		        "pageLength":  50,
		        dom : 'Bfrtip',
				buttons : ['excelHtml5'],
				autoWidth: false, //step 1
				"columnDefs": [
								{ "width": "10px", "targets": 1 },
								{ "width": "10px", "targets": 10 },
								{ "width": "10px", "targets": 5 },
				               { "width": "10px", "targets": 6 },
				               { "width": "10px", "targets": 5 }
				             ]
		    } );

		    
		} );
		
	</script>
	
	<STYLE TYPE="text/css">
	<!--
	TD{font-family: Arial; font-size: 8pt;}
	TH{font-family: Arial; font-size: 8pt;}
	--->
	</STYLE>

</body>
</html>