<%@page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/common/taglibs.jsp"%>

<!DOCTYPE html>
<html lang="en">
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
	</head>
	
	<body>
		<table id="tmante_head" cellspacing="0" cellpadding="0" border="0" style="width:100%" class="table table-striped table-bordered dt-responsive" style="width:100%" >
			<thead>
				<tr align="right">
					<th>#</th>
					<th>Arrival</th>
					<th>Departure</th>
					<th>Room</th>
					<th>Guest Name</th>
					<th></th>
				</tr>
			</thead>
			
			<tbody id="bodyLeadTable">
				<c:forEach items="${lista}" var="o" varStatus="i" >
					<tr>
						<td>${i.count}</td>
						<td>${o.arrival} ${o.arrivalTime}</td>
						<td>${o.departure}</td>
						<td>${o.room} ${o.roomType}</td>
						<td>${o.guestName} ${o.guestFirstName}</td>
						
						<td>
							<input type="hidden" id="hResvNameId${i.count}" value="${o.resvNameId}" >
							<a href="#" id="cmdMostrarForm" onclick="setFormParameter(${i.count})" class="btn btn-info btn-sm btn-icon icon-left"> 
								<i class="entypo-camera"></i>Editar
							</a>
						</td>
						
					</tr>
				</c:forEach>
			</tbody>
		</table>
		
		
		<script>
			function setFormParameter(id){
				var baseURL=$('#contextPathHolder').attr('data-contextPath');
				
				var hResvNameId=document.getElementById('hResvNameId'+id+'');
				var vResvNameId=hResvNameId.value;
							
				$.ajax({
					url : baseURL + "/get-reservation",
					data : {
						resvNameId:vResvNameId
					},
					async:false,
					type : "get",
					contentType: "application/json", 
					dataType : 'json',
					success : function(target) {
						window.location.replace(baseURL+"/reservation");
					},
					error: function(XMLHttpRequest, textStatus, errorThrown) { 
						alert("Status: " + textStatus); alert("Error: " + errorThrown); 
					}
				});
			}
		</script>
	   
	</body>

</html>