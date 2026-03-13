package com.delfines.vo;

import java.util.List;

public class MPCaracteristica {
	private Integer id;
	private String denominacion;
	private String tipo;
	private String seleccion;
	private List<Value> lista;
	
	public List<Value> getLista() {
		return lista;
	}
	public void setLista(List<Value> lista) {
		this.lista = lista;
	}
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getDenominacion() {
		return denominacion;
	}
	public void setDenominacion(String denominacion) {
		this.denominacion = denominacion;
	}
	public String getTipo() {
		return tipo;
	}
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	public String getSeleccion() {
		return seleccion;
	}
	public void setSeleccion(String seleccion) {
		this.seleccion = seleccion;
	}
	
}
