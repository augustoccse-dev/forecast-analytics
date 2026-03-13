<!DOCTYPE html>

<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ include file="/common/taglibs.jsp"%>

<html>
<head>
	
</head>

<body>
 	<table id="tmante" cellspacing="0" cellpadding="0" class="cell-border display compact" style="width:100%" >
			<thead>
				<tr>
					<th align="left" colspan="9">
						<button type="button" onclick="setParameter(-1)" class="btn btn-success btn-xs" data-toggle="modal" data-target="#mMantePerfil">Agregar<i class="entypo-plus"></i> </button>
					</th>
				</tr>
				<tr>
					<th align="center">
					</th>
					<th align="center">
						Codigo
					</th>	
					<th align="center">
						Usuario
					</th>
					<th align="center">
						Apellidos y Nombres
					</th>
					<th>Area</th>
					<th>Sub Area</th>
					<th>Perfil</th>
					<th></th>
					<th></th>
				</tr>
			</thead>
			<tbody>
				<c:forEach items="${lista}" var="o" varStatus="i" >
				<tr>	
					<td align="center">
						${i.count}
					</td>
					<td>
						${o.idUsuario}
					</td>
					<td>
						${o.username}
					</td>
					<td>
						${o.apellidosNombres}
					</td>
					<td>
						${o.area}
					</td>
					<td>
						${o.subArea}
					</td>
					<td>
						${o.perfil}
					</td>
					
					<td align="center">
						<input type="hidden" id="hId${i.index}" value="<c:out value="${o.id}"/>">
						<input type="hidden" id="hIdUsuario${i.index}" value="<c:out value="${o.idUsuario}"/>">
						<input type="hidden" id="hIdArea${i.index}" value="<c:out value="${o.idArea}"/>">
						<input type="hidden" id="hIdSubArea${i.index}" value="<c:out value="${o.idSubArea}"/>">
						<input type="hidden" id="hIdPerfil${i.index}" value="<c:out value="${o.idPerfil}"/>">
						
						<a href="#" onclick="setParameter(${i.index})" data-toggle="modal" data-target="#mMantePerfil"> 
							<i class="entypo-pencil">
							</i> 
						</a>
					</td>
					<td align="center">
						<a href="#" onclick="confirmDelete(${i.index})" data-toggle="modal" data-target="#mDelPerfil"> 
							<i class="entypo-cancel"></i> 
						</a>
					</td>
					
				</tr>
			</c:forEach>
			<tbody>
		</table>
		
	<script>
		$(document).ready(function() {
			$('#tmante').DataTable( {
		    	"scrollCollapse": true,
		        "jQueryUI":       true,
		        "bFilter": true,
		        "pageLength": 20,
		        dom : 'Bfrtip',
				buttons : ['excel', 'print']
		    		} );
			});

		function setParameter(index){
			if(index>=0){
				var hId=document.getElementById('hId'+index+'');
				
				var hIdArea=document.getElementById('hIdArea'+index+'');
				var hIdSubArea=document.getElementById('hIdSubArea'+index+'');
				var hIdUsuario=document.getElementById('hIdUsuario'+index+'');
				var hIdPerfil=document.getElementById('hIdPerfil'+index+'');

				$("#hId").val(hId.value);
				$("#txtCodigo").val(hId.value);
				
	        	$("#selIdArea").val(hIdArea.value);
	        	$("#selIdSubArea").val(hIdSubArea.value);
	        	$("#selIdUsuario").val(hIdUsuario.value);
	        	$("#selIdPerfil").val(hIdPerfil.value);
			}else{
				$("#hId").val("0");
				$("#txtCodigo").val("");
				
				$("#selIdArea").val("");
	        	$("#selIdSubArea").val("");
	        	$("#selIdUsuario").val("");
	        	$("#selIdPerfil").val("");
			}
		}
		
		function confirmDelete(index){
			if(index>=0){
				var hId=document.getElementById('hId'+index+'');
				var hIdUsuario=document.getElementById('hIdUsuario'+index+'');

				$("#hIdDelete").val(hId.value);
	        	$("#txtDenominacionDelete").val(hIdUsuario.value);
			}
		}
	</script>
	
	<STYLE TYPE="text/css">
	<!--
	TD{font-family: Arial; font-size: 9pt;}
	TH{font-family: Arial; font-size: 9pt;}
	--->
	</STYLE>
	
</body>
</html>