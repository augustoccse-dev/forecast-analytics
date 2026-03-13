
<%@page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/common/taglibs.jsp"%>

<!DOCTYPE html>
<html lang="en">
<head>
	<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
</head>

<body>
 	<div class="row">
		<div class="form-group">
				<table id="tmante_head" cellspacing="0" cellpadding="0" border="0" style="width:100%" class="table table-striped table-bordered dt-responsive" style="width:100%" >
						<thead>
								<c:if test="${not (p_usuario.idPerfilEventos eq 3)  }">
								<tr>
									<th colspan="38">
										<button type="button" onclick="setParameter(-1)" class="btn btn-success btn-sm" data-toggle="modal" data-target="#mManteEvento">Agregar<i class="entypo-plus"></i></button>
									</th>
								</tr>
								</c:if>
								
								<tr align="right">
									<th>#</th>
									
									<th>Denominacion</th>
									<th style="display:none;" >Descripcion</th>
									<th>Periodo</th>
									<th>Fecha Inicio</th>
									<th>Fecha Fin</th>
									<th>Area</th>
									<th>Ejecutivo</th>
									<th>Fecha Registro</th>
									<th>Sede</th>
									
									<!-- organizacion -->
									<th style="display:none;">Organizador</th>
									<th style="display:none;">Nombre Contacto</th>
									<th style="display:none;">Correo Contacto</th>
									<th style="display:none;">Servicio Requerido</th>
									
									<!-- sede -->
									<th style="display:none;">Sede Actual</th>
									<th style="display:none;">Sede Anterior</th>
									<th style="display:none;">Periodicidad</th>
									<th style="display:none;">Veces Hotel</th>
									
									<!-- eve -->
									<th style="display:none;">Cotiza - Eventos</th>
									<th style="display:none;">Ejecutivo - Eventos</th>
									<th style="display:none;">Revenue - Eventos $</th>
									<th style="display:none;">Comentario - Eventos</th>
									
									<!-- alo -->
									<th style="display:none;">Cotiza - Alojamiento</th>
									<th style="display:none;">Ejecutivo - Alojamiento</th>
									<th style="display:none;">Revenue - Alojamiento $</th>
									<th style="display:none;">Comentario - Alojamiento</th>
									
									<!-- ayb -->
									<th style="display:none;">Cotiza - AyB</th>
									<th style="display:none;">Ejecutivo - AyB</th>
									<th style="display:none;">Revenue - AyB $</th>
									<th style="display:none;">Comentario - AyB</th>
									
									<!-- mkt -->
									<th style="display:none;">Pagina Web</th>
									<th style="display:none;">Presencia Web</th>
									<th style="display:none;">Contacto Mkt</th>
									<th style="display:none;">Comentario</th>
									
									<c:if test="${not (p_usuario.idPerfilEventos eq 3)  }">
									<th>
										<!-- Formulario -->
									</th>
									</c:if>
									
									<th>
										<!-- Ficha -->
									</th>
									
									<th style="display:none;">
										<!-- Editar -->
									</th>
									
									<c:if test="${(p_usuario.idPerfilEventos eq 1) }">
									<th>
										<!-- Elimina -->
									</th>
									</c:if>
								</tr>
						</thead>
						
						<tbody id="bodyLeadTable">
							<c:forEach items="${lista}" var="o" varStatus="i" >
								<tr align="left" id="${o.idEvento}">
									<td align="center"  >
										${i.count}
									</td>
									 
									<td >&nbsp${o.denominacion}</td>
									
									<td  style="display:none;">&nbsp${o.descripcion}</td>
									<td >&nbsp${o.periodo}</td>
									<td >&nbsp${o.fechaInicioEvento}</td>
									<td >&nbsp${o.fechaFinEvento}</td>
									<td >&nbsp${o.area}</td>
									<td >&nbsp${o.ejecutivo}</td>
									<td >&nbsp${o.fechaHoraRegistro}</td>
									<td >&nbsp${o.eventoSed.sedeActual}</td>
									
									<!-- organizacion -->
									<th style="display:none;">&nbsp${o.eventoOrg.organizador}</th>
									<th style="display:none;">&nbsp${o.eventoOrg.nombreContacto}</th>
									<th style="display:none;">&nbsp${o.eventoOrg.correoContacto}</th>
									<th style="display:none;">&nbsp${o.eventoOrg.servicio}</th>
									
									<!-- sede -->
									<th style="display:none;">&nbsp${o.eventoSed.sedeActual}</th>
									<th style="display:none;">&nbsp${o.eventoSed.sedeAnterior}</th>
									<th style="display:none;">&nbsp${o.eventoSed.periodicidad}</th>
									<th style="display:none;">&nbsp${o.eventoSed.vecesHotel}</th>
									
									<!-- eve -->
									<th style="display:none;">&nbsp${o.eventoEve.cotiza}</th>
									<th style="display:none;">&nbsp${o.eventoEve.ejecutivo}&nbsp-&nbsp${o.eventoEve.ejecutivo2}</th>
									<th style="display:none;">&nbsp${o.eventoEve.frevenue}</th>
									<th style="display:none;">&nbsp${o.eventoEve.comentario}</th>
									
									
									<!-- alo -->
									<th style="display:none;">&nbsp${o.eventoAlo.cotiza}</th>
									<th style="display:none;">&nbsp${o.eventoAlo.ejecutivo}&nbsp-&nbsp${o.eventoAlo.ejecutivo2}</th>
									<th style="display:none;">&nbsp${o.eventoAlo.frevenue}</th>
									<th style="display:none;">&nbsp${o.eventoAlo.comentario}</th>
									
									<!-- ayb -->
									<th style="display:none;">&nbsp${o.eventoAyB.cotiza}</th><th style="display:none;">&nbsp${o.eventoAyB.ejecutivo}</th><th style="display:none;">&nbsp${o.eventoAyB.frevenue}</th><th style="display:none;">&nbsp${o.eventoAyB.comentario}</th>
									
									<!-- mkt -->
									<th style="display:none;">&nbsp${o.eventoMkt.paginaWeb}</th><th style="display:none;">&nbsp${o.eventoMkt.presenciaWeb}</th><th style="display:none;">&nbsp${o.eventoMkt.nombreContacto}</th><th style="display:none;">&nbsp${o.eventoMkt.comentario}</th>
									
									<c:if test="${not (p_usuario.idPerfilEventos eq 3)  }">
									<td align="center">
										<input type="hidden" id="hIdEvento${o.idEvento}" value="${o.idEvento}" >
										<a href="#" id="cmdMostrarForm" onclick="setFormParameter(${o.idEvento})" class="btn btn-info btn-sm btn-icon icon-left"> 
											<i class="entypo-camera"></i>Editar
										</a>
									</td>
									</c:if>
									
									<td align="center">
										<input type="hidden" id="hIdEvento${o.idEvento}" value="${o.idEvento}" >
										 <a href="#" id="cmdMostrarFicha" onclick="setFichaParameter(${o.idEvento})" class="btn btn-success btn-sm btn-icon icon-left"> 
											<i class="entypo-picture"></i>Ficha
										</a>
									</td>
									<td align="center" style="display:none;">
										<!-- 
										<input type="hidden" id="hIdEvento${o.idEvento}" value="${o.idEvento}" >
										<input type="hidden" id="hDenominacion${o.idEvento}" value="${o.denominacion}" >
										<a href="#" onclick="setUpdParameter(${o.idEvento})" data-toggle="modal" data-target="#mManteEvento" class="btn btn-info btn-sm btn-icon icon-left"> 
											<i class="entypo-pencil"></i>Editar
										</a>
										 -->
									</td>
									
									<c:if test="${(p_usuario.idPerfilEventos eq 1) }">
									<td align="center">
										<a href="#" onclick="confirmDelete(${o.idEvento})" data-toggle="modal" data-target="#mDelEvento" class="btn btn-danger btn-sm btn-icon icon-left"> 
											<i class="entypo-cancel"></i>Borrar
										</a>
									</td>
									</c:if>
								</tr>
								
								<div style="height: 0; width: 0; position: absolute; visibility: hidden;width:85%;align:center"  id="subViewDivDetails${o.idEvento}"></div>
							</c:forEach>
						</tbody>
					</table>
				</div>
			</div>
	<script>

		function setFormParameter(id){
			var baseURL=$('#contextPathHolder').attr('data-contextPath');
			var hIdEvento=document.getElementById('hIdEvento'+id+'');
			var vIdEvento=hIdEvento.value;			
			$.ajax({
				url : baseURL + "/get-evento-form",
				data : {
					idEvento:vIdEvento
				},
				async:false,
				type : "get",
				contentType: "application/json", 
				dataType : 'json',
				success : function(target) {
					window.location.replace(baseURL+"/"+target.denominacion);
				},
				error: function(XMLHttpRequest, textStatus, errorThrown) { 
					alert("Status: " + textStatus); alert("Error: " + errorThrown); 
				}
			});
		}
	
		function setFichaParameter(id){
			var baseURL=$('#contextPathHolder').attr('data-contextPath');
			var hIdEvento=document.getElementById('hIdEvento'+id+'');
			var vIdEvento=hIdEvento.value;			
			$.ajax({
				url : baseURL + "/get-evento-ficha",
				data : {
					idEvento:vIdEvento
				},
				async:false,
				type : "get",
				contentType: "application/json", 
				dataType : 'json',
				success : function(target) {
					window.location.replace(baseURL+"/"+target.denominacion);
				},
				error: function(XMLHttpRequest, textStatus, errorThrown) { 
					alert("Status: " + textStatus); alert("Error: " + errorThrown); 
				}
			});
		}

		$(document).ready(function() {
			 var table = $('#tmante_head').DataTable( {
		    	"scrollCollapse": true,
		        "jQueryUI":       true,
		        "bFilter": true,
		        "pageLength": 100,
		        dom : 'Bfrtip',
				buttons : [{
		            extend: 'excelHtml5',
		            title: '',
		            exportOptions: {
	                    columns: [0,1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20,21,22,23,24,25,26,27,28,29,30,31,32]
	                }
		        }]
		   	 });
			 
			 $(document).ready(function() {
				 $('#tmante_head tr').click(function()
						 {
					 $("#tmante_head tr").removeClass('seleccionar_fila');
					 $(this).addClass('seleccionar_fila');
						     
						 });
		    		
			});
				
		});

		function setParameter(index){
			$("#txtEventoDenominacion").val("");
			$("#txtEventoFechaInicio").val("");
			$("#txtEventoFechaFin").val("");
			$("#txtEventoDescripcion").val("");
			$("#hIdEvento").val(0);
			//Delete
			$("#txtDenominacionDelete").val("");
			$("#hIdDelete").val(0);
		}

		function setUpdParameter(id){
			var hIdEvento=document.getElementById('hIdEvento'+id+'');
			var vIdEvento=hIdEvento.value;			

			var baseURL=$('#contextPathHolder').attr('data-contextPath');
			$.ajax({
				url : baseURL + "/get-evento",
				data : {
					idEvento:vIdEvento	
				},
				async:false,
				type : "get",
				contentType: "application/json", //this is required for spring 3 - ajax to work (at least for me)
				dataType : 'json',
				success : function(evento) {
					$("#txtEventoDenominacion").val(evento.denominacion);
					$("#txtEventoFechaInicio").val(evento.fechaInicioEvento);
					$("#txtEventoFechaFin").val(evento.fechaFinEvento);
					$("#txtEventoDescripcion").val(evento.descripcion);
					$("#hIdEvento").val(hIdEvento.value);
				}
			});
		}

		function confirmDelete(index){
			if(index>=0){
				var hIdEvento=document.getElementById('hIdEvento'+index+'');
				var hDenominacion=document.getElementById('hDenominacion'+index+'');

				$("#hIdDelete").val(hIdEvento.value);
	        	$("#txtDenominacionDelete").val(hDenominacion.value);
			}
		}

	</script>

	<link rel="stylesheet" href="https://cdn.datatables.net/1.10.19/css/jquery.dataTables.min.css">
</body>
</html>