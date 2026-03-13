package com.delfines.vo;

import com.delfines.business.Util;

public class RegistroInventario {
	private String tipoExistencia;
	private String tipoExistenciaDesc;
	private String codigo;
	private String articulo;
	private String fechaHoraMovimiento;
	private String tipoMovimiento;
	
	private String tipoDocumento;
	private String tipoDocumentoDesc;

	private String serieDocumento;
	private String numeroDocumento;

	private String tipoOperacion;
	private String tipoOperacionDesc;
	
	private Integer ordenServicio;

	private Double cantidadEntrada;
	private Double costounitEntrada;
	private Double costoEntrada;

	private Double cantidadSalida;
	private Double costounitSalida;
	private Double costoSalida;

	private Double cantidadSaldo;
	private Double costunitSaldo;
	private Double costoSaldo;
	
	private String sCantidadEntrada;
	private String sCostounitEntrada;
	private String sCostoEntrada;

	private String sCantidadSalida;
	private String sCostounitSalida;
	private String sCostoSalida;

	private String sCantidadSaldo;
	private String sCostunitSaldo;
	private String sCostoSaldo;
	
	public String getsCantidadEntrada() {
		return Util.format(this.cantidadEntrada);
	}
	public void setsCantidadEntrada(String sCantidadEntrada) {
		this.sCantidadEntrada = sCantidadEntrada;
	}
	public String getsCostounitEntrada() {
		return Util.format(this.costounitEntrada);
	}
	public void setsCostounitEntrada(String sCostounitEntrada) {
		this.sCostounitEntrada = sCostounitEntrada;
	}
	public String getsCostoEntrada() {
		return Util.format(this.costoEntrada);
	}
	public void setsCostoEntrada(String sCostoEntrada) {
		this.sCostoEntrada = sCostoEntrada;
	}
	public String getsCantidadSalida() {
		return Util.format(this.cantidadSalida);
	}
	public void setsCantidadSalida(String sCantidadSalida) {
		this.sCantidadSalida = sCantidadSalida;
	}
	public String getsCostounitSalida() {
		return Util.format(this.costounitSalida);
	}
	public void setsCostounitSalida(String sCostounitSalida) {
		this.sCostounitSalida = sCostounitSalida;
	}
	public String getsCostoSalida() {
		return Util.format(this.costoSalida);
	}
	public void setsCostoSalida(String sCostoSalida) {
		this.sCostoSalida = sCostoSalida;
	}
	public String getsCantidadSaldo() {
		return Util.format(this.cantidadSaldo);
	}
	public void setsCantidadSaldo(String sCantidadSaldo) {
		this.sCantidadSaldo = sCantidadSaldo;
	}
	public String getsCostunitSaldo() {
		return Util.format(this.costunitSaldo);
	}
	public void setsCostunitSaldo(String sCostunitSaldo) {
		this.sCostunitSaldo = sCostunitSaldo;
	}
	public String getsCostoSaldo() {
		return Util.format(this.costoSaldo);
	}
	public void setsCostoSaldo(String sCostoSaldo) {
		this.sCostoSaldo = sCostoSaldo;
	}
	
	public String getTipoExistencia() {
		return tipoExistencia;
	}
	public void setTipoExistencia(String tipoExistencia) {
		this.tipoExistencia = tipoExistencia;
	}
	public String getTipoExistenciaDesc() {
		return tipoExistenciaDesc;
	}
	public void setTipoExistenciaDesc(String tipoExistenciaDesc) {
		this.tipoExistenciaDesc = tipoExistenciaDesc;
	}
	public String getCodigo() {
		return codigo;
	}
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}
	public String getArticulo() {
		return articulo;
	}
	public void setArticulo(String articulo) {
		this.articulo = articulo;
	}
	public String getFechaHoraMovimiento() {
		return fechaHoraMovimiento;
	}
	public void setFechaHoraMovimiento(String fechaHoraMovimiento) {
		this.fechaHoraMovimiento = fechaHoraMovimiento;
	}
	public String getTipoMovimiento() {
		return tipoMovimiento;
	}
	public void setTipoMovimiento(String tipoMovimiento) {
		this.tipoMovimiento = tipoMovimiento;
	}
	public String getTipoDocumento() {
		return tipoDocumento;
	}
	public void setTipoDocumento(String tipoDocumento) {
		this.tipoDocumento = tipoDocumento;
	}
	public String getTipoDocumentoDesc() {
		return tipoDocumentoDesc;
	}
	public void setTipoDocumentoDesc(String tipoDocumentoDesc) {
		this.tipoDocumentoDesc = tipoDocumentoDesc;
	}
	public String getSerieDocumento() {
		return serieDocumento;
	}
	public void setSerieDocumento(String serieDocumento) {
		this.serieDocumento = serieDocumento;
	}
	public String getNumeroDocumento() {
		return numeroDocumento;
	}
	public void setNumeroDocumento(String numeroDocumento) {
		this.numeroDocumento = numeroDocumento;
	}
	public String getTipoOperacion() {
		return tipoOperacion;
	}
	public void setTipoOperacion(String tipoOperacion) {
		this.tipoOperacion = tipoOperacion;
	}
	public String getTipoOperacionDesc() {
		return tipoOperacionDesc;
	}
	public void setTipoOperacionDesc(String tipoOperacionDesc) {
		this.tipoOperacionDesc = tipoOperacionDesc;
	}
	public Integer getOrdenServicio() {
		return ordenServicio;
	}
	public void setOrdenServicio(Integer ordenServicio) {
		this.ordenServicio = ordenServicio;
	}
	public Double getCantidadEntrada() {
		return cantidadEntrada;
	}
	public void setCantidadEntrada(Double cantidadEntrada) {
		this.cantidadEntrada = cantidadEntrada;
	}
	public Double getCostounitEntrada() {
		return costounitEntrada;
	}
	public void setCostounitEntrada(Double costounitEntrada) {
		this.costounitEntrada = costounitEntrada;
	}
	public Double getCostoEntrada() {
		return costoEntrada;
	}
	public void setCostoEntrada(Double costoEntrada) {
		this.costoEntrada = costoEntrada;
	}
	public Double getCantidadSalida() {
		return cantidadSalida;
	}
	public void setCantidadSalida(Double cantidadSalida) {
		this.cantidadSalida = cantidadSalida;
	}
	public Double getCostounitSalida() {
		return costounitSalida;
	}
	public void setCostounitSalida(Double costounitSalida) {
		this.costounitSalida = costounitSalida;
	}
	public Double getCostoSalida() {
		return costoSalida;
	}
	public void setCostoSalida(Double costoSalida) {
		this.costoSalida = costoSalida;
	}
	public Double getCantidadSaldo() {
		return cantidadSaldo;
	}
	public void setCantidadSaldo(Double cantidadSaldo) {
		this.cantidadSaldo = cantidadSaldo;
	}
	public Double getCostunitSaldo() {
		return costunitSaldo;
	}
	public void setCostunitSaldo(Double costunitSaldo) {
		this.costunitSaldo = costunitSaldo;
	}
	public Double getCostoSaldo() {
		return costoSaldo;
	}
	public void setCostoSaldo(Double costoSaldo) {
		this.costoSaldo = costoSaldo;
	}
	
	
}
