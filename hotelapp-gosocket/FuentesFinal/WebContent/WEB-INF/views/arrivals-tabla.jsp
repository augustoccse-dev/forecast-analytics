<!DOCTYPE html>

<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ include file="/common/taglibs.jsp"%>

<html>
<head>
	
</head>

<body>
 	<div class="row">
		<div class="form-group" >
			<c:if test="${not empty lista}">
				<table id="tmante_head" cellspacing="0" cellpadding="0" border="0" style="width:100%" class="table table-striped table-bordered dt-responsive" style="width:100%" >
					<thead>
						<tr align="right">
							<th>#</th>
							<th>Nro Comprobante</th>
							<th>Fecha Comprobante</th>
							<th>Tipo Comprobante</th>
							<th>Tipo Moneda</th>
							<th>Monto Pagar</th>
							<th>File Name</th>
						</tr>
					</thead>
					
					<tbody id="bodyLeadTable">
						<c:forEach items="${lista}" var="o" varStatus="i" >
							<tr>
								<td align="center">${i.count}</td>
								<td>
									<!-- 
									<a href="#" id="cmdMostrarForm" onclick="setFormParameter(${o.idInvoice})" class="btn btn-success btn-sm btn-icon icon-left"> 
										<i class="entypo-upload"></i> Recuperar
									</a>
									 -->
									 
									 <a href="#" onclick="confirmDelete(${o.idInvoice})" data-toggle="modal" data-target="#mDelEvento" class="btn btn-success btn-sm btn-icon icon-left"> 
											<i class="entypo-upload"></i>Recuperar
										</a>
										
									${o.nroComprobante}
									<input type="hidden" id="hIdEvento${o.idInvoice}" value="${o.fileName}" >
									<input type="hidden" id="hDenominacion${o.idInvoice}" value="${o.nroComprobante}" >
									
								</td>
								<td>${o.fechaComprobante}</td>
								<td>${o.tipoComprobante}</td>
								<td>${o.tipoMoneda}</td>
								<td align="right">${o.montoPagar}</td>
								<td>${o.fileName}</td>
							</tr>
						</c:forEach>
					</tbody>
					
				</table>
			</c:if>
		</div>
	</div>
	
	<script>

	function confirmDelete(index){
		if(index>=0){
			var hIdEvento=document.getElementById('hIdEvento'+index+'');
			var hDenominacion=document.getElementById('hDenominacion'+index+'');

			$("#hIdDelete").val(hIdEvento.value);//archivo
        	$("#txtDenominacionDelete").val(hDenominacion.value);//comprobante
		}
	}
	
		$(document).ready(function() {
			 var table = $('#tmante_head').DataTable( {
		    	"scrollCollapse": true,
		        "jQueryUI":       true,
		        "bFilter": true,
		        "pageLength": 100,
		        dom : 'Bfrtip',
				buttons : []
		   	 });
			 
			 $(document).ready(function() {
				 $('#tmante_head tr').click(function()
						 {
					 $("#tmante_head tr").removeClass('seleccionar_fila');
					 $(this).addClass('seleccionar_fila');
						     
						 });
			});
		});

	</script>
	
	<link rel="stylesheet" href="https://cdn.datatables.net/1.10.19/css/jquery.dataTables.min.css">
	
</body>
</html>