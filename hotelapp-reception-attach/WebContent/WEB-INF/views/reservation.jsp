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

	<script type="text/javascript"	src="<c:url value="/resources/js/fn_login.js" />"></script>
	
	<style>
		.panel-brown > .panel-heading {
	  		background-color: #c97f7f;
		}
		.label-brown {
		  background-color: #A52A2A;
		}
	</style>
	
	<style>
		.green-border {
		  border: 0px solid green !important;  
		}
		
		input:required:focus {
		  border: 1px solid red;
		  outline: none;
		}
		
		select:required:focus {
		  border: 1px solid red;
		  outline: none;
		}
		
		textarea:required:focus {
		  border: 1px solid red;
		  outline: none;
		}
	</style>
	
</head>

<body>

	<div class="container">
		<div class="panel-group" id="accordion">
			
			<div class="panel panel-info">
  				<div class="panel-heading clearfix">
			      <h4 class="panel-title pull-left" style="padding-top: 7.5px;"><b>Datos de reserva</b></h4>
			    </div>
			</div>
			
	      	<div class="panel panel-success">
		         <div class="panel-heading " onclick="collapseRoomStatus(1)" role="button" data-toggle="collapse" data-parent="#accordion" data-target="#rooms1" aria-expanded="false" aria-controls="rooms1" >
		            <div class="panel-title">
	            		<i class="entypo-down-open"></i>PRUEBA DE DATOS DE RESERVA
		            </div>
		         </div>
	         	 <div id="rooms1" class="panel-collapse collapse" >
	         	 
					<div class="row">
		            	<div class="col-md-12">
		                	<div class="form-group">
		                	
						    	<label class="control-label control-label-left col-sm-2">Fecha arrivo:</label>
								<div class="controls col-sm-4">
							    	<input type="text" required="required" class="form-control" value="${reservation.arrival} ${reservation.arrivalTime}" />
				                </div>
				                
				            	<label class="control-label control-label-left col-sm-2">Habitación:</label>
								<div class="controls col-sm-4">
							    	<input type="text" required="required" class="form-control" value="${reservation.room} ${reservation.roomType}" />
				                </div>
				            	    
							</div>
						</div>
					</div>
						
					<div class="row">
		            	<div class="col-md-12">
		                	<div class="form-group">
		                	
						    	<label class="control-label control-label-left col-sm-2">Nombres:</label>
								<div class="controls col-sm-4">
							    	<input type="text" required="required" class="form-control" value="${reservation.guestName}" />
				                </div>
				                
				            	<label class="control-label control-label-left col-sm-2">Compania:</label>
								<div class="controls col-sm-4">
							    	<input type="text" required="required" class="form-control" value="${reservation.company}" />
				                </div>
				            	    
							</div>
						</div>
					</div>
					
					<div class="row">
		            	<div class="col-md-12">
		                	<div class="form-group">
						    	<label class="control-label control-label-left col-sm-2">Fecha CI:</label>
								<div class="controls col-sm-4">
							    	<input type="text" required="required" class="form-control" value="${reservation.checkIn}" />
				                </div>
				                
				            	<label class="control-label control-label-left col-sm-2">Fecha CO:</label>
								<div class="controls col-sm-4">
							    	<input type="text" required="required" class="form-control" value="${reservation.checkOut}" />
				                </div>
							</div>
						</div>
					</div>

					<div class="row">
		            	<div class="col-md-12">
		                	<div class="form-group">
						    	<label class="control-label control-label-left col-sm-2">Noches:</label>
								<div class="controls col-sm-4">
							    	<input type="text" required="required" class="form-control" value="${reservation.nights}" />
				                </div>
				                
				            	<label class="control-label control-label-left col-sm-2">Tarifa:</label>
								<div class="controls col-sm-4">
							    	<input type="text" required="required" class="form-control" value="${reservation.revenue}" />
				                </div>
							</div>
						</div>
					</div>
					
					<div class="row">
		            	<div class="col-md-12">
		                	<div class="form-group">
		                	
						    	<label class="control-label control-label-left col-sm-2">Traces:</label>
								<div class="controls col-sm-10">
							    	<textarea class="form-control" maxlength="1000" style="text-transform: uppercase" required="required" rows="3" >${reservation.traces}</textarea>
				                </div>
				                
							</div>
						</div>
					</div>
					
					<div class="row">
		            	<div class="col-md-12">
		                	<div class="form-group">
		                	
						    	<label class="control-label control-label-left col-sm-2">Comentarios:</label>
								<div class="controls col-sm-10">
							    	<textarea class="form-control" maxlength="1000" style="text-transform: uppercase" required="required" rows="3" >${reservation.comments}</textarea>
				                </div>
				                
							</div>
						</div>
					</div>
					
					
					<div class="row">
		            	<div class="col-md-12">
		                	<div class="form-group">
		                	
						    	<label class="control-label control-label-left col-sm-2">Alerts:</label>
								<div class="controls col-sm-10">
							    	<textarea class="form-control" maxlength="1000" style="text-transform: uppercase" required="required" rows="3" >${reservation.notes}</textarea>
				                </div>
				                
							</div>
						</div>
					</div>
						
					<div class="row">
		            	<div class="col-md-12">
		                	<div class="form-group">
		                	
						    	<label class="control-label control-label-left col-sm-2">Check In by:</label>
								<div class="controls col-sm-4">
							    	<textarea class="form-control" maxlength="1000" style="text-transform: uppercase" required="required" rows="3" >${reservation.checkInExlBy}</textarea>
				                </div>
				                
				                <label class="control-label control-label-left col-sm-2">Hora Check In:</label>
								<div class="controls col-sm-4">
							    	<textarea class="form-control" maxlength="1000" style="text-transform: uppercase" required="required" rows="3" >${reservation.checkInExlTime}</textarea>
				                </div>
				                
							</div>
						</div>
					</div>
					
					<div class="row">
		            	<div class="col-md-12">
		                	<div class="form-group">
		                	
						    	<label class="control-label control-label-left col-sm-2">Check In by:</label>
								<div class="controls col-sm-4">
							    	<textarea class="form-control" maxlength="1000" style="text-transform: uppercase" required="required" rows="3" >${reservation.checkInExlBy}</textarea>
				                </div>
				                
				                <label class="control-label control-label-left col-sm-2">Valida :</label>
								<div class="controls col-sm-4">
							    	<textarea class="form-control" maxlength="1000" style="text-transform: uppercase" required="required" rows="3" >${reservation.checkInExlTime}</textarea>
				                </div>
				                
							</div>
						</div>
					</div>
					
					
						
				</div>
			</div>
			
			<div class="panel panel-danger">
		         <div class="panel-heading " onclick="collapseRoomStatus(2)" role="button" data-toggle="collapse" data-parent="#accordion" data-target="#rooms2" aria-expanded="false" aria-controls="rooms2" >
		            <div class="panel-title">
	            		<i class="entypo-down-open"></i>PRUEBA DE DATOS DE EXELO
		            </div>
		         </div>
	         	 <div id="rooms2" class="panel-collapse collapse" >
					<div class="row">
						
						
						
					</div>
				 </div>
			</div>
			
			
		</div>
	</div>
	
	<script>
		var baseURL=$('#contextPathHolder').attr('data-contextPath');

		function collapseRoomStatus(id){
			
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