<%@page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/common/taglibs.jsp"%>

<!DOCTYPE html>
<html lang="en">
<head>
	<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
	<link id="contextPathHolder" data-contextPath="${pageContext.request.contextPath}"/>
	
	<title>FACTURE - ADAPTER</title>
	
	<meta http-equiv="Content-Type" content="text/html; charset=UTF-8"/>

	<!-- jquery 1.12 :ini -->
	<script type="text/javascript" src="https://code.jquery.com/jquery-1.12.4.js"></script>
	<!-- jquery 1.12 :end -->
	
	<!-- datatable 1.10 :ini -->
	<script type="text/javascript" src="https://cdn.datatables.net/1.10.16/js/jquery.dataTables.min.js"></script>
	<script type="text/javascript" src="https://cdn.datatables.net/buttons/1.5.1/js/dataTables.buttons.min.js"></script>
	<script type="text/javascript" src="https://cdn.datatables.net/buttons/1.5.1/js/buttons.flash.min.js"></script>
	<script type="text/javascript" src="https://cdnjs.cloudflare.com/ajax/libs/jszip/3.1.3/jszip.min.js"></script>
	<script type="text/javascript" src="https://cdnjs.cloudflare.com/ajax/libs/pdfmake/0.1.32/pdfmake.min.js"></script>
	<script type="text/javascript" src="https://cdnjs.cloudflare.com/ajax/libs/pdfmake/0.1.32/vfs_fonts.js"></script>
	<script type="text/javascript" src="https://cdn.datatables.net/buttons/1.5.1/js/buttons.html5.min.js"></script>
	<script type="text/javascript" src="https://cdn.datatables.net/buttons/1.5.1/js/buttons.print.min.js"></script>
	<!---->
	<link rel="stylesheet" href="https://cdn.datatables.net/1.10.16/css/jquery.dataTables.min.css"></link>
	<link rel="stylesheet" href="https://cdn.datatables.net/buttons/1.5.1/css/buttons.dataTables.min.css"></link>
	<!-- datatable 1.10 :end -->

	<link rel="stylesheet" href="<c:url value="/resources/assets/css/font-icons/entypo/css/entypo.css"/>">
	<link rel="stylesheet" href="<c:url value="/resources/assets/css/bootstrap.css"/>">
	<link rel="stylesheet" href="<c:url value="/resources/assets/css/neon-core.css"/>">
	<link rel="stylesheet" href="<c:url value="/resources/assets/css/neon-theme.css"/>">
	<link rel="stylesheet" href="<c:url value="/resources/assets/css/neon-forms.css"/>">
	<link rel="stylesheet" href="<c:url value="/resources/assets/css/custom.css"/>">
	
	<!--[if lt IE 9]><script src="assets/js/ie8-responsive-file-warning.js"></script><![endif]-->
	
	<!-- HTML5 shim and Respond.js for IE8 support of HTML5 elements and media queries -->
	<!--[if lt IE 9]>
		<script src="https://oss.maxcdn.com/html5shiv/3.7.2/html5shiv.min.js"></script>
		<script src="https://oss.maxcdn.com/respond/1.4.2/respond.min.js"></script>
	<![endif]-->

	<!-- datepicker :ini -->
	<link rel="stylesheet" type="text/css" media="all" href="<c:url value="/resources/assets/js/daterangepicker/daterangepicker-bs3.css"/>" />
	<script type="text/javascript" src="<c:url value="/resources/assets/js/daterangepicker/moment.js"/>"></script>
	<script type="text/javascript" src="<c:url value="/resources/assets/js/daterangepicker/daterangepicker.js"/>"></script>
	<script type="text/javascript" src="<c:url value="/resources/assets/js/bootstrap-datepicker.js"/>"></script>
	<!-- datepicker :end -->
	
	<!-- Logica de presentacion : ini-->
	<script type="text/javascript" src="<c:url value="/resources/js/fn_registro_guia.js?96" />"></script>
	<script type="text/javascript" src="<c:url value="/resources/js/shortcut.js?7" />"></script>
	<!-- Logica de presentacion : fin-->
	<style>
		.green-border {
		  border: 1px solid green !important;  
		}
		
		input:required:focus {
		  border: 2px solid red;
		  outline: none;
		}
		
		select:required:focus {
		  border: 2px solid red;
		  outline: none;
		}
		
		textarea:required:focus {
		  border: 2px solid red;
		  outline: none;
		}
	</style>
	
	
	
</head>
<body class="page-body">
	<div class="container-fluid">
			<div class="col-md-6 col-sm-4 clearfix">	
				<ul class="user-info pull-left pull-none-xsm">
					<li class="profile-info dropdown">
						<div class="logo">
							<a href="index.html">
								<img src="./resources/assets/images/logo_delfin.png" height="87" alt="" />
							</a>
						</div>
					</li>
				</ul>									
			</div>
			
			<div class="col-md-6 col-sm-8 clearfix hidden-xs">
		
				<ul class="list-inline links-list pull-right">
					<li>
						<p>Bienvenido: <strong>[${p_usuario.username}/${p_usuario.perfil} - ${p_usuario.denominacionArea}]</strong></p>
						<li>
							<a href="${pageContext.request.contextPath}/">Salir <i class="entypo-logout right"></i></a>
						</li>
						<br>
					</li>
					<li></li>
					<li>
					</li>
				</ul>
		
			</div>   
			<div class="col-md-6 msg-alert-login-error" style="display:none;">
				<div class="alert alert-danger"></div>
			</div>
    </div>
    <!-- /.container-fluid -->
    <!-- collapsed -->
	<div class="page-container sidebar-collapsed" style="border-top: 1px solid #ccc">
	
	<div class="sidebar-menu">

		<div class="sidebar-menu-inner">
			
			<header class="logo-env">
				<div class="sidebar-collapse">
					<a href="#" class="sidebar-collapse-icon"><!-- add class "with-animation" if you want sidebar to have animation during expanding/collapsing transition -->
						<i class="entypo-menu"></i>
					</a>
				</div>

				<!-- open/close menu icon (do not remove if you want to enable menu on mobile devices) -->
				<div class="sidebar-mobile-menu visible-xs">
					<a href="#" class="with-animation"><!-- add class "with-animation" to support animation -->
						<i class="entypo-menu"></i>
					</a>
				</div>
			</header>
									
			<ul id="main-menu" class="main-menu">
				<li class="has-sub">
					<a href="https://demo.neontheme.com/dashboard/main/">
						<i class="entypo-gauge"></i>
						<span class="title">Servicio</span>
					</a>
					<ul>
						<li>
							<a href="<c:url value="/registro-comp"/>">
								<i class="entypo-docs"></i>
								<span class="title">Registro de comprobante</span>
							</a>
						</li>
					</ul>
				</li>
				
				<li class="has-sub">
					<a href="https://demo.neontheme.com/dashboard/main/">
						<i class="entypo-print"></i>
						<span class="title">Reportes</span>
					</a>
					<ul>
						<li>
							<a href="<c:url value="/reporte-pagos"/>">
								<i class="entypo-doc-text"></i>
								<span class="title">Reporte de Pagos</span>
							</a>
						</li>
						<li>
							<a href="<c:url value="/reporte-detalle-ordenes"/>">
								<i class="entypo-doc-text"></i>
								<span class="title">Detalle de Ventas</span>
							</a>
						</li>
						
						<li>
							<a href="<c:url value="/reporte-venta"/>">
								<i class="entypo-doc-text"></i>
								<span class="title">Registro de Ventas</span>
							</a>
						</li>
						<li>
							<a href="<c:url value="/reporte-inventario"/>">
								<i class="entypo-doc-text"></i>
								<span class="title">Registro de Inventarios</span>
							</a>
						</li>
						
					</ul>
				</li>
				
				<li class="has-sub">
					<a href="https://demo.neontheme.com/dashboard/main/">
						<i class="entypo-layout"></i>
						<span class="title">Mantenimiento</span>
					</a>
					<ul>
						<li>
							<a href="<c:url value="/mante-cliente"/>">
								<i class="entypo-tools"></i>
								<span class="title">Mantenimiento de Cliente</span>
							</a>
						</li>
						
						<li>
							<a href="<c:url value="/registro-lista-precio"/>">
								<i class="entypo-tools"></i>
								<span class="title">Mantenimiento de Articulo</span>
							</a>
						</li>
						
					</ul>
				</li>
				
			</ul>
				
			</div>
	
	</div>
	
	
	
	<div class="main-content">
			<div class="row">
				<form id="frmGuia" >
					<div class="col-md-12">
					
						<div class="panel panel-default">
						  
						  <div class="panel panel-info">
							  <div class="panel-heading">
								  	<div class="row">
								  		<div class="col-md-12">
								  			<div class="form-group">
										    	<label class="control-label control-label-left col-sm-12" ><h4><b>Registro de comprobante</b></h4></label>
										    </div>
										</div>
									</div>
							  </div>
						  </div> 	  
						  
						  <div class="panel-body">
						  
						  		<div class="row">
						           	<div class="col-md-1">
						               	<div class="form-group">
						                	<button type="button" id="cmdNuevoGuia" class="btn btn-info" >Nuevo [N]<i class="entypo-plus"></i> </button>
											<input type="hidden" id="hIdGuia">
										</div>
									</div>
									<div class="col-md-11">
										<div class="form-group">
											
										</div>
									</div>
								</div>
								
								<div class="row">	
									<div class="col-md-6">
										<div class="form-group">
											<label class="control-label control-label-left col-sm-3" >Tipo Comprobante:</label>
										    <div class="controls col-sm-9">
										    	<!-- 
										    	<input type="hidden" id="hIdTipoComprobante" value="${comprobante.idTipoComprobante}" >
										    	 -->
												<select required="required" id="selIdTipoComprobante" class="form-control" data-role="select" >
													<option value="2" >BOLETA</option>
												    <option value="1" >FACTURA</option>
												</select>
							                </div>
										</div>
									</div>
									
									<div class="col-md-6">
										<div class="form-group">
										    <label class="control-label control-label-left col-sm-3" >Comprobante:</label>
										    <div class="controls col-sm-9">
										    	<!-- 
											    <input type="hidden" id="hIdComprobante" value="${comprobante.idComprobante}" >
											     -->
												<input type="text"  id="txtNumeroComprobante" disabled="disabled"  width="50%" size="30" maxlength="30" name="" class="form-control k-textbox" value="${comprobante.numeroComprobante}" data-role="text" style="text-transform: uppercase">
							                </div>
										</div>	
									</div>
								</div>
							
								<!-- 
								<div class="row">
									<div class="col-md-6">
										<div class="form-group">
										    <label class="control-label control-label-left col-sm-3" >Nro Guia:</label>
										    <div class="controls col-sm-9">
							                	<input type="text" id="txtNroGuia" disabled="disabled" size="30" maxlength="30" class="form-control k-textbox" data-role="text" style="text-transform: uppercase">
							                </div>
										</div>
									</div>
									
									<div class="col-md-6">
										<div class="form-group">
										    <label class="control-label control-label-left col-sm-3" >Fecha Orden:</label>
										    <div class="controls col-sm-9">
							                	<div class="input-group">
													<input type="text" id="txtFechaOrden" disabled="disabled" class="form-control datepicker"
													value="${fechaHoy}" 
													data-format="dd/mm/yyyy" format="dd/mm/yyyy">
													<div class="input-group-addon">
														<a href="#"><i class="entypo-calendar"></i></a>
													</div>
												</div>
							                </div>
										</div>	
									</div>
								</div>
								-->
								 
								<div class="row">
									<div class="col-md-6">
										<div class="form-group">
										    <label class="control-label control-label-left col-sm-3" >Cliente:</label>
										    <div class="controls col-sm-9">
										    	<div class="input-group">
										    	
										    		<input type="hidden" id="hIdCliente" value=""></input>
								                	<input id="txtIdCliente" type="text" required="required"  list="lClientes" data-list='lClientes' autocomplete="off" class="form-control k-textbox" data-role="text" style="text-transform: uppercase" >
								                	
								                	<div class="input-group-addon">
														<a href="#" data-toggle="modal" data-target="#mManteCliente" ><i class="entypo-vcard"></i></a>
													</div>
													
													<datalist id="lClientes">
														<c:forEach items="${listaClientes}" var="o" varStatus="i" >
															<option data-value="${o.id}" id="${o.descripcion}" value="${o.codigo} ${o.denominacion}"></option>
														</c:forEach>
													</datalist>
													
												</div>	
							                </div>
										</div>
									</div>
									<div class="col-md-6">
										<div class="form-group">
										</div>	
									</div>
								</div>
								
								<div class="row">
									<div class="col-md-12">
										<div class="form-group">
										    <input type="hidden"/>
										</div>
									</div>
								</div>
								
								<div class="row">
						           	<div class="col-md-4">
						               	<div id="divServicios"  class="form-group">
						                	<input id="txtIdServicio" list="lServicios" required="required" placeholder="Denominacion de articulo" type="text" size="50" maxlength="50" class="form-control k-textbox" data-role="text" style="text-transform: uppercase" >
						                	<datalist id="lServicios">
											</datalist>
										</div>
									</div>
									<div class="col-md-2">
										<div class="form-group">
											<input id="txtCantidad" required="required" placeholder="Cantidad" type="text" size="50" maxlength="50" class="form-control k-textbox" data-role="text" style="text-transform: uppercase">
										</div>
									</div>
									<div class="col-md-2">
										<div class="form-group">
											<input id="txtPrecio" required="required" disabled="disabled" placeholder="Precio" type="text" size="50" maxlength="50" class="form-control k-textbox" data-role="text" style="text-transform: uppercase">
										</div>
									</div>
									<div class="col-md-3">
										<div class="form-group">
											<input id="txtDescripcion" required="required" placeholder="Descripcion" type="text" size="50" maxlength="50" class="form-control k-textbox" data-role="text" style="text-transform: uppercase">
										</div>
									</div>
									<div class="col-md-1">
										<div class="form-group">
										    <input type="hidden" id="hIdDetalleLista" >
										    <input type="hidden" id="hIdGuiaDetalle" >
											<button id="cmdAgregarServicio" type="button" class="btn btn-success">Agrega [A]<i class="entypo-plus-circled"></i> </button>
										</div>
									</div>
								</div>
		
								<div src="<c:url value="/registro-comp-tabla"/>" id="subViewDiv"></div>
								
								<div class="row">
									<div class="col-md-12">
										<div class="form-group">
											<div class="controls col-sm-12">
												<input type="hidden" id="hIdComprobante" value="0">
												<input type="hidden" id="hIdPago" value="0">
												<input type="hidden" id="hEstado" value="0">
																							
												<button type="button" id="cmdCompletar" class="btn btn-success" >
													<span class="ui-button-text">
														Guardar [G] 
													</span>
													<i class="entypo-cog"></i> 
												</button>
												
												<button type="button" id="cmdImprimir" class="btn btn-info" >
													<span class="ui-button-text">
														Imprimir [P] 
													</span>
													<i class="entypo-print"></i>	 
												</button>
												
												<button type="button" id="cmdPagar" onclick="setTotalNeto()" class="btn btn-danger" data-toggle="modal" data-target="#myModalPago" > 
													<span class="ui-button-text">
														Pagar [R]
													</span>
													<i class="entypo-vcard"></i> 
												</button>
											
											</div>
												
										</div>
									</div>
								</div>
							</div>
					
		            	</div>
	              </div><!-- footer -->
	            </form>
	        </div>
		</div>
	</div>	
	
	
	<!-- Modal -->
	<div id="myModalPago" class="modal fade" role="dialog">
	  <div class="modal-dialog">
	    <!-- Modal content-->
	    <div class="modal-content">
	      <div class="modal-header">
	        <button type="button" class="close" data-dismiss="modal">&times;</button>
	        <h4 class="modal-title">Forma de pago</h4>
	      </div>
	      
	      <div class="modal-body">
	      		<form id="frmRegistroValidacion" >
					<div class="row">
		            	<div class="col-md-6">
		                	<div class="form-group">
						    	<label class="control-label control-label-left col-sm-3" for="field24">Forma:</label>
								<div class="controls col-sm-9">
									<select required="required" onchange="mostrarTarjeta()" id="selIdFormaPago" class="form-control" data-role="select" >
									    <option selected="selected" value="1" >EFECTIVO</option>
									    <option value="2" >TARJETA</option>
									</select>
				            	</div>
							</div>
						</div>
				
						<div class="col-md-6">
							<div class="form-group">
								
							</div>
						</div>
					</div>
					
					<!-- Efectivo -->
					<div class="row">
		            	<div class="col-md-6">
		                	<div class="form-group">
						    	<label class="control-label control-label-left col-sm-3" for="field24">Moneda:</label>
								<div class="controls col-sm-9">
									<select id="selIdTipoMoneda" required="required" class="form-control" data-role="select" >
									    <option selected="selected" value="1">Soles</option>
									    <option value="2">Dolares</option>
									</select>
				            	</div>
							</div>
						</div>
						<div class="col-md-6">
							<div class="form-group">
								<label class="control-label control-label-left col-sm-3" for="field24">Monto:</label>
								<div class="controls col-sm-9">
								
									<input id="hTotalNetoComprobante" required="required" type="hidden"  >
									
									<input id="txtMontoPago" required="required" type="text" size="6" maxlength="6" class="form-control k-textbox" data-role="text" style="text-transform: uppercase" >
				            	</div>
							</div>
						</div>
					</div>
					<!-- Tarjeta -->
					<div id="dtarjeta">	
						<div class="row">
			            	<div class="col-md-6">
			                	<div class="form-group">
							    	<label class="control-label control-label-left col-sm-3" for="field24">Tipo:</label>
									<div class="controls col-sm-9">
										<select required="required" id="selIdTipoTarjeta" class="form-control" data-role="select" >
										    <option selected="selected" value="1">VISA</option>
										    <option value="2">DINERS</option>
										    <option value="3">MASTER CARD</option>
										    <option value="4">AMERICAN EXPRESS</option>
										</select>
					            	</div>
								</div>
							</div>
							<div class="col-md-6">
								<div class="form-group">
									<label class="control-label control-label-left col-sm-3" for="field24">Numero:</label>
									<div class="controls col-sm-9">
										<input id="txtNumeroTarjeta" required="required" type="text" size="12" maxlength="12" class="form-control k-textbox" data-role="text" style="text-transform: uppercase" >
					            	</div>
								</div>
							</div>
						</div>
					</div>
					
				</form>
	      </div>
	      
	      <div class="modal-footer">
	      	<button type="button" id="cmdGuardarPago" class="btn btn-success" data-dismiss="modal">Guardar</button>
	        <button type="button" id="cmdClosePago" class="btn btn-default" data-dismiss="modal">Close</button>
	      </div>
	    </div>
	  </div>
	</div>
	<!-- Modal : Fin -->
	
	<!-- Modal : Inicio -->
	<div id="mDeleteGuiaItem" class="modal fade" role="dialog">
	  <div class="modal-dialog">
	
	    <!-- Modal content-->
	    <div class="modal-content">
	      <div class="modal-header">
	        <button type="button" class="close" data-dismiss="modal">&times;</button>
	        <h4 class="modal-title">Eliminar servicio de guia</h4>
	      </div>
	      
	      <div class="modal-body">
      		<form id="frmEliminaServicio" >
				<div class="row">
	            	<div class="col-md-12">
	                	<div class="form-group">
					    	<input id="txtDenominacionDelete" disabled="disabled" required="required" type="text" size="100" maxlength="100" class="form-control k-textbox" data-role="text" style="text-transform: uppercase">
						</div>
					</div>
				</div>
				<div class="row">
	            	<div class="col-md-12">
	                	<div class="form-group">
					    	<label class="control-label control-label-left col-sm-12" for="field24">Realmente desea eliminar el registro?</label>
						</div>
					</div>
				</div>
			</form>
	      </div>
	      
	      <div class="modal-footer">
	      	<input type="hidden" id="hIdGuiaDetalleDelete">
	      	<input type="hidden" id="hIdGuia">
	      	<button type="button" id="cmdDelAceptar" class="btn btn-default" data-dismiss="modal">Aceptar</button>
	      	
	        <button type="button" id="cmdDelClose" class="btn btn-default" data-dismiss="modal">Cancelar</button>
	      </div>
	    </div>
	
	  </div>
	</div>
	<!-- Modal : Fin -->
	
	
	<!-- Modal : Inicio -->
	<div id="mManteCliente" class="modal fade" role="dialog">
	  <div class="modal-dialog">
	
	    <!-- Modal content-->
	    <div class="modal-content">
	      <div class="modal-header">
	        <button type="button" class="close" data-dismiss="modal">&times;</button>
	        <h4 class="modal-title">Registro de datos de cliente</h4>
	      </div>
	      
	      <div class="modal-body">
	      
	      		<form id="frmRegistro" >
					
					<div class="row">
						<div class="col-md-12">
							<div class="form-group">
						    	<label class="control-label control-label-left col-sm-3">Tipo Persona:</label>
						    	
								<div class="controls col-sm-9">
				                	<select class="form-control" onchange="selectTipoPersona()" id="selTipoPersona" data-role="select" required="required" >
									  	<option value="1"  selected="selected" >Natural</option>
									  	<option value="2">Juridica</option>
									</select>
				            	</div>
				            	
							</div>
						</div>
					</div>
					
					<div id="divJuridica">
						<div class="row">
			            	<div class="col-md-12">
			                	<div class="form-group">
							    	<label class="control-label control-label-left col-sm-3">Razon Social:</label>
									<div class="controls col-sm-9">
					                	<input id="txtRazonSocial" required="required" type="text" size="100" maxlength="100" class="form-control k-textbox" data-role="text" style="text-transform: uppercase">
					            	</div>
								</div>
							</div>
						</div>
							
					    <div class="row">
							<div class="col-md-12">
								<div class="form-group">
									<label class="control-label control-label-left col-sm-3">RUC:</label>
									<div class="controls col-sm-4">
					                	<input id="txtRuc" required="required" size="11" maxlength="11" type="text" class="form-control k-textbox" data-role="text" style="text-transform: uppercase">
					            	</div>
								</div>
							</div>
						</div>
					</div>
					
					<div id="divNatural">	
						<div class="row">
			            	<div class="col-md-12">
			                	<div class="form-group">
							    	<label class="control-label control-label-left col-sm-3">Apellidos Nombres:</label>
									<div class="controls col-sm-9">
					                	<input id="txtApellidosNombres" required="required" type="text" size="50" maxlength="50" class="form-control k-textbox" data-role="text" style="text-transform: uppercase">
					            	</div>
								</div>
							</div>
						</div>
						<div class="row">
							<div class="col-md-12">
								<div class="form-group">
									<label class="control-label control-label-left col-sm-3">DNI:</label>
									<div class="controls col-sm-4">
					                	<input id="txtDni" required="required" size="8" maxlength="8" type="text" class="form-control k-textbox" data-role="text" style="text-transform: uppercase">
					            	</div>
								</div>
							</div>
						</div>
					</div>
					
					<div class="row">
		            	<div class="col-md-12">
		                	<div class="form-group">
						    	<label class="control-label control-label-left col-sm-3">Telefono:</label>
						    	<div class="controls col-sm-4">
									<input id="txtTelefono" required="required" size="12" maxlength="12" type="text" class="form-control k-textbox" data-role="text" style="text-transform: uppercase">
				            	</div>
							</div>
						</div>
						
						<div class="col-md-6">
		                	<div class="form-group">
						    	
							</div>
						</div>
					</div>
					
					<div class="row">
						<div class="col-md-12">
							<div class="form-group">
								    <label class="control-label control-label-left col-sm-3" >Direccion:</label>
									<div class="controls col-sm-9">
										<input id="txtDireccion" required="required" size="100" maxlength="100" type="text" class="form-control k-textbox" data-role="text" style="text-transform: uppercase">
					            	</div>
							</div>
						</div>
					</div>
					
				</form>
	      </div>
	      
	      <div class="modal-footer">
	      	<input type="hidden" id="hIdClienteEdit">
	      	<button type="button" id="cmdGuardar" class="btn btn-default" data-dismiss="modal">Guardar</button>
	        <button type="button" id="cmdClose" class="btn btn-default" data-dismiss="modal">Close</button>
	      </div>
	    </div>
	
	  </div>
	</div>
	<!-- Modal : Fin -->
			
	<!-- Imported styles on this page -->
	<link rel="stylesheet" href="<c:url value="/resources/assets/js/jvectormap/jquery-jvectormap-1.2.2.css" />">
	<link rel="stylesheet" href="<c:url value="/resources/assets/js/rickshaw/rickshaw.min.css" />">
	<link rel="stylesheet" href="<c:url value="/resources/assets/css/font-icons/font-awesome/css/font-awesome.min.css" />">

	<!-- Bottom scripts (common) -->
	<script src="<c:url value="/resources/assets/js/gsap/TweenMax.min.js" />"></script>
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
	
	
	<!-- datatable 1.10 :ini -->
	<script type="text/javascript" src="https://cdn.datatables.net/1.10.16/js/jquery.dataTables.min.js"></script>
	<script type="text/javascript" src="https://cdn.datatables.net/buttons/1.5.1/js/dataTables.buttons.min.js"></script>
	<script type="text/javascript" src="https://cdn.datatables.net/buttons/1.5.1/js/buttons.flash.min.js"></script>
	<script type="text/javascript" src="https://cdnjs.cloudflare.com/ajax/libs/jszip/3.1.3/jszip.min.js"></script>
	<script type="text/javascript" src="https://cdnjs.cloudflare.com/ajax/libs/pdfmake/0.1.32/pdfmake.min.js"></script>
	<script type="text/javascript" src="https://cdnjs.cloudflare.com/ajax/libs/pdfmake/0.1.32/vfs_fonts.js"></script>
	<script type="text/javascript" src="https://cdn.datatables.net/buttons/1.5.1/js/buttons.html5.min.js"></script>
	<script type="text/javascript" src="https://cdn.datatables.net/buttons/1.5.1/js/buttons.print.min.js"></script>
	<!---->
	<link rel="stylesheet" href="https://cdn.datatables.net/1.10.16/css/jquery.dataTables.min.css"></link>
	<link rel="stylesheet" href="https://cdn.datatables.net/buttons/1.5.1/css/buttons.dataTables.min.css"></link>
	<!-- datatable 1.10 :end -->
	<script>
			$(function(){
		        $('input:required,textarea:required,select:required').on('blur', function(){
		        });
		  });
	</script>

	<script>
		function setTotalNeto(){
			$("#hTotalNetoComprobante").val($("#fTotalNeto").val());
			$("#txtMontoPago").val($("#fTotalNeto").val());
		}
	</script>
	
	<!-- pagos -->	
	<script>
	    document.getElementById("dtarjeta").style.display = "none";
	    
	    function mostrarTarjeta(){
			var div=$("#selIdFormaPago");
			var dtarjeta = document.getElementById("dtarjeta");
			
			if(div.val()==2){
				dtarjeta.style.display = "block";
			}
			if(div.val()!=2){
				dtarjeta.style.display = "none";
			}
		}

	    init();
		
		function init(){
			//$("#txtDescripcion").focus();
			$("#selIdTipoComprobante").focus();
			
			var idPago=$("#hIdPago").val();
			if(idPago>0){
				$('#cmdPagar').prop("disabled", true);
				$("#cmdPagar span").text("Pagado [A]");
			}
			var estado=$("#hEstado").val();
		}
	</script>
	
	<script>
		shortcut.add("alt+n",function() {
			$('#cmdNuevoGuia').trigger('click');
		});
		
		shortcut.add("alt+a",function() {
			$('#cmdAgregarServicio').trigger('click');
		});
		shortcut.add("alt+g",function() {
			$('#cmdCompletar').trigger('click');
		});
		
		shortcut.add("alt+p",function() {
			$('#cmdImprimir').trigger('click');
		});
		
		shortcut.add("alt+r",function() {
			$("#cmdPagar").trigger('click');
		});

		$(document).ready(function() {
			
			$('#tmante-listaservicios').DataTable( {
		    	"scrollY":        500,
		        "scrollCollapse": true,
		        "jQueryUI":       true,
		        "bFilter": true,
		        dom : 'Bfrtip',
				buttons : ['excel', 'pdf', 'print'],
				autoWidth: false, //step 1
				"columnDefs": [
								{ "width": "2px", "targets": 0},
								{ "width": "2px", "targets": 1},
								{ "targets": 2,"searchable": true }
				             ]
		    		});

			//valida lista cliente
			$("#txtIdCliente").on("blur", function() {
			    var selectedOption = $("#lClientes option[value='" + $(this).val() + "']");
			    var selectedPerson = parseInt(selectedOption.attr('data-value'));
			    var selectedDesc = selectedOption.attr('id');
			    
			    if (selectedPerson) {
			    	$('#txtDescCliente').val(selectedDesc);
			    	$('#hIdClienteEdit').val(selectedPerson);
			    } else {
			        $('#txtIdCliente').val('');
			        
			        $('#txtDescCliente').val('');
			        $('#hIdClienteEdit').val('0');
			    }
			    
			});

			//valida lista precio
			$("#txtIdListaPrecio").on("blur", function() {
			    var selectedOption = $("#lListaPrecio option[value='" + $(this).val() + "']");
			    var selectedPerson = parseInt(selectedOption.attr('data-value'));
			    if (selectedPerson) {
			        ;
			    } else {
			        $('#txtIdListaPrecio').val('');
			    }
			});

			//valida prioridad
			$("#txtIdPrioridad").on("blur", function() {
			    var selectedOption = $("#lPrioridad option[value='" + $(this).val() + "']");
			    var selectedPerson = parseInt(selectedOption.attr('data-value'));
			    if (selectedPerson) {
			        ;
			    } else {
			        $('#txtIdPrioridad').val('');
			    }
			});

			$("#txtIdListaPrecio").trigger({ type: "focusout" });
			
		})
	</script>
	
	<!-- Clientes -->
	<script>
		$('#mManteCliente').on('show.bs.modal', function () {

			var idClienteEdit=$('#hIdClienteEdit').val();

			if(idClienteEdit==0){
				$('#txtRazonSocial').val("");
				$('#txtRuc').val("");
				$('#txtApellidosNombres').val("");
				$('#txtDni').val("");
				$('#txtTelefono').val("");
				$('#txtDireccion').val("");

				$("#selTipoPersona").val(1);//Natural
			}else{
				var hIdCliente=$('#hIdClienteEdit').val();
				var baseURL=$('#contextPathHolder').attr('data-contextPath');
				
				$.ajax({
					url : baseURL + "/buscar-cliente-simple",
					data : {
						idCliente: hIdCliente	
					},
					async:false,
					type : "get",
					contentType: "application/json", //this is required for spring 3 - ajax to work (at least for me)
					dataType : 'json',
					success : function(cliente) {
						$('#txtRazonSocial').val(cliente.denominacion);
						$('#txtRuc').val(cliente.nroDocumento);
						$('#txtApellidosNombres').val(cliente.denominacion);
						$('#txtDni').val(cliente.nroDocumento);
						$('#txtTelefono').val(cliente.telefono);
						$('#txtDireccion').val(cliente.direccion);

						$("#selTipoPersona").val(cliente.idTipoCliente);//Natural/Juridica
						selectTipoPersona();
					},
					error: function(xhr, status, error) {
						alert("La guia nro: "+txtNumeroGuiaBuscar+" no se ecnuentra registrada.");
				    }
				});
			}
			
			$('#txtApellidosNombres').focus();
			$('#txtApellidosNombres').select();

		})
		
		selectNatural();
		
		function selectTipoPersona(){
			var idSelTipoPersona=$("#selTipoPersona").val();
			
			if(idSelTipoPersona==1){
				selectNatural();
			}else if(idSelTipoPersona==2){
				selectJuridica();
			}
		}
	    
	    function selectNatural(){
			var divNatural = document.getElementById("divNatural");
			var divJuridica = document.getElementById("divJuridica");
			divNatural.style.display = "block";
			divJuridica.style.display = "none";
		}
	
	    function selectJuridica(){
	    	var divNatural = document.getElementById("divNatural");
			var divJuridica = document.getElementById("divJuridica");
			divNatural.style.display = "none";
			divJuridica.style.display = "block";
		}
		
	</script>

	<script type="text/javascript">
		$(document).ready(function() {
	        $("#txtCantidad").keydown(function (e) {
	            // Allow: backspace, delete, tab, escape, enter and .
	            if ($.inArray(e.keyCode, [46, 8, 9, 27, 13, 110, 190]) !== -1 ||
	                 // Allow: Ctrl/cmd+A
	                (e.keyCode == 65 && (e.ctrlKey === true || e.metaKey === true)) ||
	                 // Allow: Ctrl/cmd+C
	                (e.keyCode == 67 && (e.ctrlKey === true || e.metaKey === true)) ||
	                 // Allow: Ctrl/cmd+X
	                (e.keyCode == 88 && (e.ctrlKey === true || e.metaKey === true)) ||
	                 // Allow: home, end, left, right
	                (e.keyCode >= 35 && e.keyCode <= 39)) {
	                     // let it happen, don't do anything
	                     return;
	            }
	            // Ensure that it is a number and stop the keypress
	            if ((e.shiftKey || (e.keyCode < 48 || e.keyCode > 57)) && (e.keyCode < 96 || e.keyCode > 105)) {
	                e.preventDefault();
	            }
	        });
	    });    

		$(document).ready(function() {
	        $("#txtPrecio").keydown(function (e) {
	            // Allow: backspace, delete, tab, escape, enter and .
	            if ($.inArray(e.keyCode, [46, 8, 9, 27, 13, 110, 190]) !== -1 ||
	                 // Allow: Ctrl/cmd+A
	                (e.keyCode == 65 && (e.ctrlKey === true || e.metaKey === true)) ||
	                 // Allow: Ctrl/cmd+C
	                (e.keyCode == 67 && (e.ctrlKey === true || e.metaKey === true)) ||
	                 // Allow: Ctrl/cmd+X
	                (e.keyCode == 88 && (e.ctrlKey === true || e.metaKey === true)) ||
	                 // Allow: home, end, left, right
	                (e.keyCode >= 35 && e.keyCode <= 39)) {
	                     // let it happen, don't do anything
	                     return;
	            }
	            // Ensure that it is a number and stop the keypress
	            if ((e.shiftKey || (e.keyCode < 48 || e.keyCode > 57)) && (e.keyCode < 96 || e.keyCode > 105)) {
	                e.preventDefault();
	            }
	        });
	    });
	</script>  	
	
	<script type="text/javascript">

		$(document).ready(function() {
	        $("#txtNumeroGuiaBuscar").keydown(function (e) {
	            // Allow: backspace, delete, tab, escape, enter and .
	            if ($.inArray(e.keyCode, [46, 8, 9, 27, 13, 110, 190]) !== -1 ||
	                 // Allow: Ctrl/cmd+A
	                (e.keyCode == 65 && (e.ctrlKey === true || e.metaKey === true)) ||
	                 // Allow: Ctrl/cmd+C
	                (e.keyCode == 67 && (e.ctrlKey === true || e.metaKey === true)) ||
	                 // Allow: Ctrl/cmd+X
	                (e.keyCode == 88 && (e.ctrlKey === true || e.metaKey === true)) ||
	                 // Allow: home, end, left, right
	                (e.keyCode >= 35 && e.keyCode <= 39)) {
	                     // let it happen, don't do anything
	                     return;
	            }
	            // Ensure that it is a number and stop the keypress
	            if ((e.shiftKey || (e.keyCode < 48 || e.keyCode > 57)) && (e.keyCode < 96 || e.keyCode > 105)) {
	                e.preventDefault();
	            }
	        });
	    });
    
		$(document).ready(function() {
	        $("#txtDni").keydown(function (e) {
	            // Allow: backspace, delete, tab, escape, enter and .
	            if ($.inArray(e.keyCode, [46, 8, 9, 27, 13, 110, 190]) !== -1 ||
	                 // Allow: Ctrl/cmd+A
	                (e.keyCode == 65 && (e.ctrlKey === true || e.metaKey === true)) ||
	                 // Allow: Ctrl/cmd+C
	                (e.keyCode == 67 && (e.ctrlKey === true || e.metaKey === true)) ||
	                 // Allow: Ctrl/cmd+X
	                (e.keyCode == 88 && (e.ctrlKey === true || e.metaKey === true)) ||
	                 // Allow: home, end, left, right
	                (e.keyCode >= 35 && e.keyCode <= 39)) {
	                     // let it happen, don't do anything
	                     return;
	            }
	            // Ensure that it is a number and stop the keypress
	            if ((e.shiftKey || (e.keyCode < 48 || e.keyCode > 57)) && (e.keyCode < 96 || e.keyCode > 105)) {
	                e.preventDefault();
	            }
	        });
	    });    

		$(document).ready(function() {
	        $("#txtRuc").keydown(function (e) {
	            // Allow: backspace, delete, tab, escape, enter and .
	            if ($.inArray(e.keyCode, [46, 8, 9, 27, 13, 110, 190]) !== -1 ||
	                 // Allow: Ctrl/cmd+A
	                (e.keyCode == 65 && (e.ctrlKey === true || e.metaKey === true)) ||
	                 // Allow: Ctrl/cmd+C
	                (e.keyCode == 67 && (e.ctrlKey === true || e.metaKey === true)) ||
	                 // Allow: Ctrl/cmd+X
	                (e.keyCode == 88 && (e.ctrlKey === true || e.metaKey === true)) ||
	                 // Allow: home, end, left, right
	                (e.keyCode >= 35 && e.keyCode <= 39)) {
	                     // let it happen, don't do anything
	                     return;
	            }
	            // Ensure that it is a number and stop the keypress
	            if ((e.shiftKey || (e.keyCode < 48 || e.keyCode > 57)) && (e.keyCode < 96 || e.keyCode > 105)) {
	                e.preventDefault();
	            }
	        });
	    });

		$(document).ready(function() {
	        $("#txtTelefono").keydown(function (e) {
	            // Allow: backspace, delete, tab, escape, enter and .
	            if ($.inArray(e.keyCode, [46, 8, 9, 27, 13, 110, 190]) !== -1 ||
	                 // Allow: Ctrl/cmd+A
	                (e.keyCode == 65 && (e.ctrlKey === true || e.metaKey === true)) ||
	                 // Allow: Ctrl/cmd+C
	                (e.keyCode == 67 && (e.ctrlKey === true || e.metaKey === true)) ||
	                 // Allow: Ctrl/cmd+X
	                (e.keyCode == 88 && (e.ctrlKey === true || e.metaKey === true)) ||
	                 // Allow: home, end, left, right
	                (e.keyCode >= 35 && e.keyCode <= 39)) {
	                     // let it happen, don't do anything
	                     return;
	            }
	            // Ensure that it is a number and stop the keypress
	            if ((e.shiftKey || (e.keyCode < 48 || e.keyCode > 57)) && (e.keyCode < 96 || e.keyCode > 105)) {
	                e.preventDefault();
	            }
	        });
	    });
	</script>
</body>
</html>