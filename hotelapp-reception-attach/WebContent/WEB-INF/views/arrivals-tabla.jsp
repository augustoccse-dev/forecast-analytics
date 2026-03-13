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
						<tr>
							<th colspan="9">
								<a href="<c:url value="/downloadFile"/>"  >
									<img src="./resources/assets/images/pdf-icon.png" height="28" alt="Download attachment" />
								</a>
							</th>
						</tr>
						<tr align="right">
							<th>#</th>
							<th>Confirmation No</th>
							<th>Guest Name</th>
							<th>Guest First Name</th>
							<th>Arrival</th>
							<th>Departure</th>
							<th>Guest Country</th>
							<th>Attach.</th>
							<th>Notes</th>
						</tr>
					</thead>
					
					<tbody id="bodyLeadTable">
						<c:forEach items="${lista}" var="o" varStatus="i" >
							<tr>
								<td>${i.count}</td>
								<td>${o.confirmationNo}</td>
								<td>${o.guestName}</td>
								<td>${o.guestFirstName}</td>
								<td>${o.arrival}</td>
								<td>${o.departure}</td>
								<td>${o.guestCountry}</td>
								<td>${o.isAttachment}</td>
								<td>
									<span style="width:450px;text-align: justify; display:block;">${o.notes}</span>
								</td>
							</tr>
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