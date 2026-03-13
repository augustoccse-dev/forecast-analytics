<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ include file="/common/taglibs.jsp"%>

<!DOCTYPE html>
<html lang="en">
<head>
	<link id="contextPathHolder" data-contextPath="${pageContext.request.contextPath}"/>
	<meta http-equiv="X-UA-Compatible" content="IE=edge">

	<meta charset="utf-8">
	<meta name="viewport" content="width=device-width, initial-scale=1" />
	<meta name="description" content="" />
	<meta name="author" content="" />

	<link rel="icon" href="<c:url value="/resources/assets/images/favicon.ico"/>">

	<title>DELFINES HOTEL & CONVENTION CENTER</title>

	<script src="./resources/assets/js/jquery-1.11.3.min.js"></script>
	
</head>

<body class="page-body">

	<div class="container">
		<div class="panel-group">
			Se autorizo el ingreso del usuario			
		</div>
	</div>		
    
	<script>
		var baseURL=$('#contextPathHolder').attr('data-contextPath');

		$(document).ready(function() {
			window.location.replace(baseURL+"/beds");
			//window.location.replace(baseURL+"/rooms");
		});
		
	</script>
		
</body>
</html>