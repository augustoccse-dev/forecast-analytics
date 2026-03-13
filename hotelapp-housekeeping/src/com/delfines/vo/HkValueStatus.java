package com.delfines.vo;

public class HkValueStatus {
	private Integer id;
	private String codigo;
	private String denominacion;
	private Integer cantidad;
	
	private Integer cantidadOcc;
	private Integer cantidadVac;
	private Integer cantidadDisc;
	
	public String getPanelColor() {
		if(id==1){//DI	Dirty
			return "panel-danger";
		}else if(id==2){//CL	Clean
			return "panel-info";
		}else if(id==3){//IP	Inspected
			return "panel-success";
		}else if(id==4){//OS Out of Service
			return "panel-default";
		}else if(id==5){//OO Out Order
			return "panel-brown";
		}else{
			return "panel-default";
		}
	}

	public Integer getCantidadDisc() {
		return cantidadDisc;
	}

	public void setCantidadDisc(Integer cantidadDisc) {
		this.cantidadDisc = cantidadDisc;
	}
	
	public Integer getCantidadOcc() {
		return cantidadOcc;
	}

	public void setCantidadOcc(Integer cantidadOcc) {
		this.cantidadOcc = cantidadOcc;
	}
	public Integer getCantidadVac() {
		return cantidadVac;
	}

	public void setCantidadVac(Integer cantidadVac) {
		this.cantidadVac = cantidadVac;
	}
	
	public Integer getCantidad() {
		return cantidad;
	}
	public void setCantidad(Integer cantidad) {
		this.cantidad = cantidad;
	}
	
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getCodigo() {
		return codigo;
	}
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}
	public String getDenominacion() {
		return denominacion;
	}
	public void setDenominacion(String denominacion) {
		this.denominacion = denominacion;
	}

}
