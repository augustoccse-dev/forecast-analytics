package com.delfines.vo;

import com.delfines.Constante;
import com.delfines.business.Util;

public class Pago {
	private Integer idPago;
	private Integer idProveedor;
	private String proveedor;
	private Integer idBanco;
	private String banco;
	private Integer idUsuario;
	private String usuario;
	private String fechaPago;
	private Integer seqPago;
	private String nroCheque;
	private String detalle;
	private Double importe;
	private Double acumulado;
	private Integer idAprueba1;
	private String aprueba1;
	private Integer idAprueba2;
	private String aprueba2;
	private Integer idEstadoAprobado;
	private String estadoAprobado;
	
	private String colorEstadoAprobado;
	
	public String getColorEstadoAprobado() {
		if(idEstadoAprobado==Constante.ESTADO_PAGO_PENDIENTE_0){
			colorEstadoAprobado="info";
		}else if(idEstadoAprobado==Constante.ESTADO_PAGO_VALIDADO_1){
			colorEstadoAprobado="success";
		}else if(idEstadoAprobado==Constante.ESTADO_PAGO_APROBADO_2){
			colorEstadoAprobado="danger";
		}
		return colorEstadoAprobado;
	}
	
	private String fimporte;
	private String facumulado;
	
	public String getFacumulado() {
		return Util.format(acumulado);
	}

	public String getFimporte() {
		return Util.format(importe);
	}
	
	public Integer getIdEstadoAprobado() {
		return idEstadoAprobado;
	}
	public void setIdEstadoAprobado(Integer idEstadoAprobado) {
		this.idEstadoAprobado = idEstadoAprobado;
	}
	public String getEstadoAprobado() {
		return estadoAprobado;
	}
	public void setEstadoAprobado(String estadoAprobado) {
		this.estadoAprobado = estadoAprobado;
	}
	public Integer getIdPago() {
		return idPago;
	}
	public void setIdPago(Integer idPago) {
		this.idPago = idPago;
	}
	public Integer getIdProveedor() {
		return idProveedor;
	}
	public void setIdProveedor(Integer idProveedor) {
		this.idProveedor = idProveedor;
	}
	public String getProveedor() {
		return proveedor;
	}
	public void setProveedor(String proveedor) {
		this.proveedor = proveedor;
	}
	public Integer getIdBanco() {
		return idBanco;
	}
	public void setIdBanco(Integer idBanco) {
		this.idBanco = idBanco;
	}
	public String getBanco() {
		return banco;
	}
	public void setBanco(String banco) {
		this.banco = banco;
	}
	public Integer getIdUsuario() {
		return idUsuario;
	}
	public void setIdUsuario(Integer idUsuario) {
		this.idUsuario = idUsuario;
	}
	public String getUsuario() {
		return usuario;
	}
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}
	public String getFechaPago() {
		return fechaPago;
	}
	public void setFechaPago(String fechaPago) {
		this.fechaPago = fechaPago;
	}
	public Integer getSeqPago() {
		return seqPago;
	}
	public void setSeqPago(Integer seqPago) {
		this.seqPago = seqPago;
	}
	public String getNroCheque() {
		return nroCheque;
	}
	public void setNroCheque(String nroCheque) {
		this.nroCheque = nroCheque;
	}
	public String getDetalle() {
		return detalle;
	}
	public void setDetalle(String detalle) {
		this.detalle = detalle;
	}
	public Double getImporte() {
		return importe;
	}
	public void setImporte(Double importe) {
		this.importe = importe;
	}
	public Double getAcumulado() {
		return acumulado;
	}
	public void setAcumulado(Double acumulado) {
		this.acumulado = acumulado;
	}
	public String getAprueba1() {
		return aprueba1;
	}
	public void setAprueba1(String aprueba1) {
		this.aprueba1 = aprueba1;
	}
	public String getAprueba2() {
		return aprueba2;
	}
	public void setAprueba2(String aprueba2) {
		this.aprueba2 = aprueba2;
	}

	public Integer getIdAprueba1() {
		return idAprueba1;
	}
	public void setIdAprueba1(Integer idAprueba1) {
		this.idAprueba1 = idAprueba1;
	}
	public Integer getIdAprueba2() {
		return idAprueba2;
	}
	public void setIdAprueba2(Integer idAprueba2) {
		this.idAprueba2 = idAprueba2;
	}
	
}
