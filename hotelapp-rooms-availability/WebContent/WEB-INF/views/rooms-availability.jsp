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

	<link rel="stylesheet" href="<c:url value="/resources/assets/js/jquery-ui/css/no-theme/jquery-ui-1.10.3.custom.min.css"/>">
	<link rel="stylesheet" href="<c:url value="/resources/assets/css/font-icons/entypo/css/entypo.css"/>">
	<link rel="stylesheet" href="//fonts.googleapis.com/css?family=Noto+Sans:400,700,400italic">
	<link rel="stylesheet" href="<c:url value="/resources/assets/css/bootstrap.css"/>">
	<link rel="stylesheet" href="<c:url value="/resources/assets/css/neon-core.css"/>">
	<link rel="stylesheet" href="<c:url value="/resources/assets/css/neon-theme.css"/>">
	<link rel="stylesheet" href="<c:url value="/resources/assets/css/neon-forms.css"/>">
	<link rel="stylesheet" href="<c:url value="/resources/assets/css/custom.css"/>">
	
	<script src="./resources/assets/js/jquery-1.11.3.min.js"></script>


	<script type="text/javascript"	src="<c:url value="/resources/js/fn_rooms.js?2" />"></script>

	<style>
		
		.panel-brown > .panel-heading {
	  		background-color: #c97f7f;
		}
		
		.label-brown {
		  background-color: #A52A2A;
		}
		
	</style>
	
</head>

<body class="page-body">
	<div class="container">
		<div class="panel-group">
		
			<div class="panel panel-invert">
				<div class="panel-heading clearfix">
				      <h4 class="panel-title pull-left"><b>Disponibilidad de habitaciones</b></h4>
				      <div class="btn-group pull-right">
				      		<img src="./resources/assets/img/logo.png" height="40px">
				      </div>
			    </div>
			</div>

			<div class="panel panel-gradient">
				<div class="col-md-6 col-sm-6 col-xs-6 col-sm-6 col-xs-6 ">
				  	<button id="cmdIngresar" style="width:100%" class="btn btn-block btn-success ripple-effect"  type="button" name="Submit" alt="sign in">Cambiar Password</button>
				</div>
				
				<div class="col-md-6 col-sm-6 col-xs-6 col-sm-6 col-xs-6 ">
			    	<button id="cmdSalir" style="width:100%" class="btn btn-block btn-danger ripple-effect"  type="button" name="Submit" alt="sign in">Salir</button>
				</div>
			</div>		
									
			 <div class="panel panel-gradient">   
			    <div class="panel-heading clearfix">
			    
	    			<div class="panel-heading clearfix">
	    				<input type="hidden" id="hIdBusinessDate">
				        <input id="txtBusinessDate" type="text" placeholder="Desde" value="${name_day}" required="required"  list="lBusinessDate" data-list='lBusinessDate' autocomplete="off" class="form-control k-textbox" data-role="text" >
				        
				        <datalist id="lBusinessDate">
				        	<option data-value="0" id="0" value="Todos"></option>
							<c:forEach items="${items}" var="o" varStatus="i" >
								<option data-value="${o.n}" id="${o.n}" value="${o.businessDate}"></option>
							</c:forEach>	
						</datalist>
						
					</div>	
							
			    	<c:forEach items="${lista}" var="o" varStatus="i" >
							<div class="col-sm-6 col-xs-12">
							    <div class="tile-stats tile-orange">
							        <div class="icon"><p style="font-weight: bold;" >${o.businssDate} ${o.diaSemana}</p></div>
							        <c:if test="${(o.diaSemana eq 'Domingo') }">
							        	<div class="icon"><i class="entypo-volume"></i></div>
							        </c:if>	
							        							        
							        <div class="row">
						            	<div class="col-md-12 col-sm-12 col-xs-12 col-sm-12 col-xs-12">
						                	<div class="form-group">
										    	<P style="font-weight: bold;${o.availability<0?'color:#000000;':'font-weight: bold'}" class="col-md-4 col-md-4 col-sm-4 col-xs-4 col-xs-4">Disponible &nbsp;&nbsp;${o.availability}</P>
										    	<P class="col-md-4 col-md-4 col-sm-4 col-xs-4 col-xs-4"></P>
												<P style="font-weight: bold;${o.avalCatPS<0?'color:#000000;':'font-weight: bold'}" class="col-md-4 col-md-4 col-sm-4 col-xs-4 col-xs-4">PS&nbsp;&nbsp;&nbsp;&nbsp;${o.avalCatPS}</P>
											</div>
										</div>
									</div>
									
							        <div class="row">
						            	<div class="col-md-12 col-sm-12 col-xs-12">
						                	<div class="form-group">	
						                		<P style="font-weight: bold;${o.avalCatSK<0?'color:#000000;':''}" class="col-md-4 col-sm-4 col-xs-4">SK&nbsp;&nbsp;&nbsp;&nbsp;${o.avalCatSK}</P>
										    	<P style="font-weight: bold;${o.avalCatST<0?'color:#000000;':''}" class="col-md-4 col-sm-4 col-xs-4">ST&nbsp;&nbsp;&nbsp;&nbsp;${o.avalCatST}</P>
												<P style="font-weight: bold;${o.avalCatPK<0?'color:#000000;':''}" class="col-md-4 col-sm-4 col-xs-4">PK&nbsp;&nbsp;&nbsp;&nbsp;${o.avalCatPK}</P>
												
											</div>
										</div>
									</div>
									
									<div class="row">
						            	<div class="col-md-12 col-sm-12 col-xs-12">
						                	<div class="form-group">
						                		<P style="font-weight: bold;${o.avalCatPT<0?'color:#000000;':''}" class="col-md-4 col-sm-4 col-xs-4">PT&nbsp;&nbsp;&nbsp;&nbsp;${o.avalCatPT}</P>
										    	<P style="font-weight: bold;${o.avalCatEK<0?'color:#000000;':''}" class="col-md-4 col-sm-4 col-xs-4">EK&nbsp;&nbsp;&nbsp;&nbsp;${o.avalCatEK}</P>
												<P style="font-weight: bold;${o.avalCatET<0?'color:#000000;':''}" class="col-md-4 col-sm-4 col-xs-4">ET&nbsp;&nbsp;&nbsp;&nbsp;${o.avalCatET}</P>
											</div>
										</div>
									</div>
									
									<div class="row">
						            	<div class="col-md-12 col-sm-12 col-xs-12">
						                	<div class="form-group">
						                		<P style="font-weight: bold;${o.avalCatJS<0?'color:#000000;':''}" class="col-md-4 col-sm-4 col-xs-4">JS&nbsp;&nbsp;&nbsp;&nbsp;${o.avalCatJS}</P>
										    	<P style="font-weight: bold;${o.avalCatSS<0?'color:#000000;':''}" class="col-md-4 col-sm-4 col-xs-4">SS&nbsp;&nbsp;&nbsp;&nbsp;${o.avalCatSS}</P>
												<P style="font-weight: bold;${o.avalCatDL<0?'color:#000000;':''}" class="col-md-4 col-sm-4 col-xs-4">DL&nbsp;&nbsp;&nbsp;&nbsp;${o.avalCatDL}</P>
											</div>
										</div>
									</div>
									
									
							    </div>
							</div>
						</c:forEach>	
				</div>			
			</div>
		</div>
	</div>			
		
	<script>
		var baseURL=$('#contextPathHolder').attr('data-contextPath');

		$("#txtBusinessDate").on('input', function () {
		    var val = this.value;
		    if($('#lBusinessDate option').filter(function(){
		        return this.value.toUpperCase() === val.toUpperCase();        
		    }).length) {
		        //send ajax request
		    	filter();
		    }
		});
		
		$("#txtBusinessDate").keyup(function(event) {
		    if (event.keyCode === 13) {
		    	var selectedOption = $("#lBusinessDate option[value='" + $(this).val() + "']");
			    var selectedPerson = parseInt(selectedOption.attr('data-value'));
			    if (selectedPerson) {
			    	filter();
			    } else {
				    rooms();
			    }
		    }
		});

		function rooms(){
			var businessDate='Todos';
			var idBusinessDate=0;
			if(idBusinessDate>=0){
	   	        $.ajax({
					url : baseURL + "/setfilter",
					data : {
						id: idBusinessDate,
						day:businessDate
					},
					async:false,
					type : "get",
					success : function(Id) {
						window.location.replace(baseURL+"/rooms");
					},
			        error : function(err) {
			            alert(err);
			        }
				});
			}
		}
		
		function filter(){
			var businessDate=$("#txtBusinessDate").val();
			var idBusinessDate=getIdBusinessDate($("#txtBusinessDate").val());
			if(idBusinessDate>=0){
	   	        $.ajax({
					url : baseURL + "/setfilter",
					data : {
						id: idBusinessDate,
						day:businessDate
					},
					async:false,
					type : "get",
					success : function(Id) {
						window.location.replace(baseURL+"/rooms");
					},
			        error : function(err) {
			            alert(err);
			        }
				});
			}
		}

		function getIdBusinessDate(str){
			var selectedOption = $("#lBusinessDate option[value='" + str + "']");
		    var selectedId = parseInt(selectedOption.attr('data-value'));
		    if (selectedId>=0) {
		    	return selectedId;
		    } else {
		    	return -1;
		    }
		}
	</script>
	
	<!-- Imported styles on this page -->
	<link rel="stylesheet" href="<c:url value="/resources/assets/js/jvectormap/jquery-jvectormap-1.2.2.css" />">
	<link rel="stylesheet" href="<c:url value="/resources/assets/js/rickshaw/rickshaw.min.css" />">
	<link rel="stylesheet" href="<c:url value="/resources/assets/css/font-icons/font-awesome/css/font-awesome.min.css" />">

	<!-- Bottom scripts (common) -->
	<script src="<c:url value="/resources/assets/js/gsap/TweenMax.min.js" />"></script>
	<script src="<c:url value="/resources/assets/js/jquery-ui/js/jquery-ui-1.10.3.minimal.min.js" />"></script>
	<script src="<c:url value="/resources/assets/js/bootstrap.js" />"></script>
	<script src="<c:url value="/resources/assets/js/joinable.js" />"></script>
	<script src="<c:url value="/resources/assets/js/resizeable.js" />"></script>
	<script src="<c:url value="/resources/assets/js/neon-api.js" />"></script>
	<script src="<c:url value="/resources/assets/js/jvectormap/jquery-jvectormap-1.2.2.min.js" />"></script>


	<!-- Imported scripts on this page -->
	<script src="<c:url value="/resources/assets/js/jvectormap/jquery-jvectormap-europe-merc-en.js" />"></script>
	<script src="<c:url value="/resources/assets/js/jquery.sparkline.min.js" />"></script>
	<script src="<c:url value="/resources/assets/js/rickshaw/vendor/d3.v3.js" />"></script>
	<script src="<c:url value="/resources/assets/js/rickshaw/rickshaw.min.js" />"></script>
	<script src="<c:url value="/resources/assets/js/raphael-min.js" />"></script>
	<script src="<c:url value="/resources/assets/js/morris.min.js" />"></script>
	<script src="<c:url value="/resources/assets/js/toastr.js" />"></script>


	<!-- JavaScripts initializations and stuff -->
	<script src="<c:url value="/resources/assets/js/neon-custom.js" />"></script>


	<!-- Demo Settings -->
	<script src="<c:url value="/resources/assets/js/neon-demo.js" />"></script>
	
</body>
</html>