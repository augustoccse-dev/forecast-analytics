<!DOCTYPE html>

<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ include file="/common/taglibs.jsp"%>

<html>
<head>
</head>

<body>

<table id="tableanula" class="table table-bordered">
							<thead>
								<tr>
									<th>Nro</th>
									<th>Fecha</th>
									<th>Nombres</th>
									<th>Usuario</th>
									<th>Area</th>
									<th>Estado</th>
									<!-- descargos -->
									<th>Fecha Anula</th>
									<th>Usuario Anula</th>
									<th>Motivo Anula</th>
									<!--  -->
								</tr>
							</thead>
							<tbody>
								<c:forEach items="${listaConsultaReferencia}" var="co" >
								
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
										${co.username}
									</td>
									<td>
										${co.areaDenominacion}
									</td>
									<td>
										${co.estadoReferencia}
									</td>
							
									<td>
										${co.fechaDescargo}
									</td>
									<td>
										${co.usuarioDescargo}
									</td>
									<td>
										${co.motivoDescargo}
									</td>	
									
								</tr>
							</c:forEach>
							<tbody>
						</table>
						
	<STYLE TYPE="text/css">
	<!--
	TD{font-family: Arial; font-size: 8pt;}
	TH{font-family: Arial; font-size: 8pt;}
	--->
	</STYLE>

</body>
</html>