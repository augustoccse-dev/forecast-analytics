
<%@page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/common/taglibs.jsp"%>

<!DOCTYPE html>
<html lang="en">
<head>
	<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
</head>

<body>
 	<div class="row">
		<div class="form-group" >
		
			<c:if test="${(empty listaLeads)}">
			<table class="table table-bordered">
				<tbody>
					<tr>
						<th align="left">
							<b>Mostrando cero (0) registros</b>
						</th>
					</tr>
				</tbody>	
			</table>
			</c:if>	
			
			<c:if test="${not empty listaLeads}">
				<table id="tmante_head" cellspacing="0" cellpadding="0" border="0" style="width:100%" class="table table-striped table-bordered dt-responsive" style="width:100%" >
						<thead>
							<tr align="right">
								<th></th>
								<th></th>
								<th></th>
								<th></th>
								<th></th>
								
								<!-- campos de seguimiento -->
								<th style="display:none;" ></th>
								<th style="display:none;"></th>
								<th></th>
								<th style="display:none;"></th>
								<th style="display:none;"></th>
								
								<!--  -->
								<th></th>
								<th></th>
								<th style="display:none;"></th>
								<th></th>
								<th></th>
								
								
								<!-- campos de seguimiento -->
								<th></th>
								<th></th>
								<th style="display:none;"></th>
								<th style="display:none;"></th>
								<c:if test="${(p_usuario.idPerfilLead eq 1) or (p_usuario.idPerfilLead eq 6) or (p_usuario.idPerfilLead eq 2)}">	
								<td>
									<!-- Asigna Ejecutivo-->
								</td>
								
								<!-- 4444 -->
								
								</c:if>
								<c:if test="${(p_usuario.idPerfilLead eq 5) or (p_usuario.idPerfilLead eq 3)}">
								<td>
									<!-- Seguimiento -->
								</td>
								</c:if>
								<c:if test="${(p_usuario.idPerfilLead eq 1 or p_usuario.idPerfilLead eq 2 )}">
								<td>
									<!-- Elimina -->
								</td>
								</c:if>
								<c:if test="${(p_usuario.idPerfilLead eq 1)}">
								<td>
									<!-- Elimina -->
									<button type="button" class="btn btn-danger btn-sm" onclick="confirmDeleteSel()" data-toggle="modal" data-target="#mDelCorreoSel"><i class="entypo-minus-circled"></i></button>									
								</td>
								</c:if>
								
							</tr>
							<tr align="right">
								<th></th>
								<th>De:</th>
								<th>Asunto:</th>
								<th>Fecha<br>Envío</th>
								<th>Mensaje</th>
								
								<!-- campos de seguimiento -->
								<th style="display:none;">Servicio Cotizado</th>
								<th style="display:none;">Cotiza</th>
								<th >Reserva</th>
								<th style="display:none;">Motivo</th>
								<th style="display:none;">Canal</th>
								
								<!--  -->
								<th>Area</th>
								<th>Ejecutivo</th>
								<th style="display:none;">Fec.contacto</th>
								<th>Fec.proxima</th>
								<th>Seq.</th>
								
								
								<!-- campos de seguimiento -->
								<th>Pax</th>
								<th>Reven</th>
								<th style="display:none;" >Fecha<br>Asigna Area</th>
								<th style="display:none;">Fecha<br>Asigna Ejec.</th>
								<c:if test="${(p_usuario.idPerfilLead eq 1) or (p_usuario.idPerfilLead eq 6) or (p_usuario.idPerfilLead eq 2)}">	
								<td>
									<!-- Asigna Ejecutivo-->
								</td>
								</c:if>
								
								<!-- 4444 -->
								
								<c:if test="${(p_usuario.idPerfilLead eq 5) or (p_usuario.idPerfilLead eq 3)}">
								<td>
									<!-- Seguimiento -->
								</td>
								</c:if>
								<c:if test="${(p_usuario.idPerfilLead eq 1 or p_usuario.idPerfilLead eq 2 )}">
								<td>
									<!-- Elimina -->
								</td>
								</c:if>
								<c:if test="${(p_usuario.idPerfilLead eq 1)}">
								<td>
									<!-- Elimina -->
								</td>
								</c:if>
							</tr>
						</thead>
						
						<tbody id="bodyLeadTable">
						
							<c:forEach items="${listaLeads}" var="o" varStatus="i" >
								
								<tr align="left" id="${o.idEmail}" style="background: ${o.estadoColor};" >
									<td align="center" class="details-control">
										<input type="hidden" value="${o.senderEmailAddress}" id="hNombreCliente${o.idEmail}" >
										<input type="hidden" value="${o.idEjecutivo}" id="hIdEjecutivo${o.idEmail}" >
										<input type="hidden" value="${o.idEmail}" id="hIdLead${o.idEmail}" >
										<input type="hidden" value="${o.seguimiento}" id="hSeguimiento${o.idEmail}" >
										${i.count}
										<c:if test="${o.seguimiento>0}">
											<i class="entypo-folder"></i>
										</c:if>	
									</td>
									<td>
										${o.senderEmailAddress}
									</td>
									<td>${o.subjectEmail}</td>
									<td>${o.sentOn}</td>
									<td>
										<span style="width:450px;text-align: justify; display:block;">${o.bodyEmail}</span>
									</td>
									<!-- campos de seguimiento -->
									<th style="display:none;">${o.servicio}</th>
									<th style="display:none;">${o.cotizado}</th>
									<th>${o.reserva}</th>
									<th style="display:none;">${o.motivo}</th>
									<th style="display:none;">${o.canal}</th>
									
									<!-- -->
									<th>${o.area}</th>
									<td>${o.ejecutivo}</td>
									<th style="display:none;">${o.fechaContacto}</th>
									<th>${o.fechaProxima}</th>
									<th>${o.seqSeguimiento}</th>
																		
									<!-- campos de seguimiento -->
									<td>${o.paxFinal}</td>
									<td>${o.revenue}</td>
									<td style="display:none;">${o.fechaAsignaArea}</td>
									<td style="display:none;">${o.fechaAsignaEjecutivo}</td>
									<c:if test="${(p_usuario.idPerfilLead eq 1) }"> <!-- <option value="5">SEGUIMIENTO-CORREO</option>  // <option value="3">SEGUIMIENTO</option> -->
										<td>
											<button type="button" class="btn btn-success btn-xs" onclick="setParameter(${o.idEmail})" data-toggle="modal" data-target="#mAsignaEjecutivoSingle">Asignar<i class="entypo-user"></i> </button>
										</td>
									</c:if>
									
									<!-- campos de seguimiento -->
									
									<c:if test="${(p_usuario.idPerfilLead eq 6) or (p_usuario.idPerfilLead eq 2) }"><!-- <option value="6">ASIGNA-CORREO</option> // <option value="2">ASIGNA</option> -->
										<td>
											<button type="button" class="btn btn-success btn-xs" onclick="setParameter(${o.idEmail})" data-toggle="modal" data-target="#mAsignaEjecutivoSingle">Asignar<i class="entypo-user"></i> </button>
										</td>
									</c:if>
									
									<c:if test="${(p_usuario.idPerfilLead eq 5) or (p_usuario.idPerfilLead eq 3)}">
									<td>
										<c:if test="${o.idEjecutivo>0}">
											<button type="button" class="btn btn-success btn-xs" onclick="setParameterSeguimiento(${o.idEmail})" data-toggle="modal" data-target="#mSeguimiento">Seguimiento<i class="entypo-check"></i> </button>
										</c:if>	
									</td>
									</c:if>
									
									<c:if test="${(p_usuario.idPerfilLead eq 1 or p_usuario.idPerfilLead eq 2 )}">
									<td>
										<input type="hidden" id="hId${i.index}" value="<c:out value="${o.idEmail}"/>">
										<input type="hidden" id="hIdUsuario${i.index}" value="<c:out value="${o.senderEmailAddress}"/>">
										
										<button type="button" class="btn btn-danger btn-xs" onclick="confirmDelete(${i.index})" data-toggle="modal" data-target="#mDelCorreo"><i class="entypo-minus-circled"></i></button>
									</td>
									</c:if>
									
									<c:if test="${(p_usuario.idPerfilLead eq 1 )}">
									
									<td align="center">
										<input type="checkbox" id="ch${o.idEmail}" text="${o.idEmail}" >
									</td>
									</c:if>
								</tr>	
								<div style="height: 0; width: 0; position: absolute; visibility: hidden;width:85%;align:center"  id="subViewDivSeguimiento${o.idEmail}"></div>
							</c:forEach>
						</tbody>
					</table>
			</c:if>
				</div>
			</div>
	<script>
		
		$(document).ready(function() {
			 var table = $('#tmante_head').DataTable( {
		    	"scrollCollapse": true,
		        "jQueryUI":       true,
		        "bFilter": true,
		        "pageLength": 100,
		        dom : 'Bfrtip',
				buttons : ['excel']
		    		});
	    		
			 $('#tmante_head tbody').on('click', 'td.details-control', function () {
			        var tr = $(this).closest('tr');
			        var row = table.row( tr );
			 
			        if ( row.child.isShown() ) {
			            // This row is already open - close it
			            row.child.hide();
			            tr.removeClass('shown');
			        }
			        
			        else {
			            // Open this row
			            var pIdLead=row.id();
			            
			            var hSeguimiento=document.getElementById('hSeguimiento'+pIdLead+'');
			            var seq=parseInt(hSeguimiento.value);
			            if(seq>0){
			            	row.child( format(row.data(),pIdLead) ).show();
			            	tr.addClass('shown');
			            }
			        }
			        
			    });

			 $('#tmante_head tr').click(function()
					 {
				 $("#tmante_head tr").removeClass('seleccionar_fila');
				 $(this).addClass('seleccionar_fila');
				 
					 });
		});

		
		/* Formatting function for row details - modify as you need */
		function format ( d,pIdLead ) {
		    // `d` is the original data object for the row
		    showLeadsSeguimiento(pIdLead)
		    
		    var htmlString = $("#subViewDivSeguimiento"+pIdLead+"").html();
		    return htmlString;
		}
		 
		function setParameter(idLead){
			var hNombreCliente=document.getElementById('hNombreCliente'+idLead+'');
			var hIdEjecutivo=document.getElementById('hIdEjecutivo'+idLead+'');
			var hIdLead=document.getElementById('hIdLead'+idLead+'');
			
			$("#txtNombreCliente").val(hNombreCliente.value);
			$("#hIdEjecutivo").val(hIdEjecutivo.value);
        	$("#hIdLead").val(hIdLead.value);
		}

		function setParameterSeguimiento(idLead){
			var hNombreCliente=document.getElementById('hNombreCliente'+idLead+'');
			var hIdEjecutivo=document.getElementById('hIdEjecutivo'+idLead+'');
			var hIdLead=document.getElementById('hIdLead'+idLead+'');

			$("#txtNombreClienteSeguimiento").val(hNombreCliente.value);
			$("#hIdEjecutivoSeguimiento").val(hIdEjecutivo.value);
        	$("#hIdLeadSeguimiento").val(hIdLead.value);

        	$("#txtPaxFinal").val("");
   			$("#txtRevenue").val("");
   			$("#txtServicioFinal").val("");

   			selectMotivo();
		}

		
		function showLeadsSeguimiento(pIdLead){
			var baseURL=$('#contextPathHolder').attr('data-contextPath');
			
			$.ajax({
				url : baseURL + "/buscar-correos-seguimiento",
				data : {
					idEmail:pIdLead	
				},
				async:false,
				type : "get",
				success : function(response) {
					$("#subViewDivSeguimiento"+pIdLead+"").html( response );
				}
			});
		}
		
		function confirmDelete(index){
			if(index>=0){
				var hId=document.getElementById('hId'+index+'');
				var hIdUsuario=document.getElementById('hIdUsuario'+index+'');

				$("#hIdDelete").val(hId.value);
	        	$("#txtDenominacionDelete").val(hIdUsuario.value);
			}
		}

		function confirmDeleteSel(){
			var cant=0
			var idLeads=""
			$('#tmante_head tr').each(function (i, row) {
		        var $actualrow = $(row);
		        $checkbox = $actualrow.find('input:checked');
		        if (typeof $checkbox.attr('text') !== "undefined") {
		        	idLeads=idLeads+","+$checkbox.attr('text');
		        	cant=cant+1;
		        }
		    });
			$("#hMailIdLeadsSel").val(idLeads);
			$("#hMailIdLeadsSelCant").val(cant);
			$("#txtDenominacionDeleteSel").val("Se eliminaran "+cant+" registros ");
		}
	</script>
	
	<style>
		.details-control:hover {
		  cursor: pointer;
		}
	</style>
	
	
	<link rel="stylesheet" href="https://cdn.datatables.net/1.10.19/css/jquery.dataTables.min.css">
</body>
</html>