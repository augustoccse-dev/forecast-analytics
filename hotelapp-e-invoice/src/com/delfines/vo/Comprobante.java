package com.delfines.vo;

public class Comprobante {
	private Integer idComprobante;
	private Integer idTipoComprobante;
	private String tipoComprobante;
	private String numeroComprobante;
	private Integer idCliente;
	private String denominacionCliente;
	private String numeroDocumentoCliente;
	private String tipoDocumentoCliente;
	private String fechaComprobante;
	private Double totalGeneral;
	private Double totalDescuento;
	private Double totalRecargo;
	private Double totalNeto;
	private Double totalIgv;
	private String descripcion;
	//--
	private Integer idPago;
	private String estado;
	private String direccionCliente;
	
	private String totalNetoWord;
	
	private Double subTotalNeto;
	
	private Integer seqComprobante;
	
	private String usuario;
	
	private String fechaComprobanteTxt;
	private String fechaComprobanteYYMMDD;
	private String fechaComprobanteDDMMYYYY;
	private String horaComprobanteHHMM;
	private String fechaComprobanteMMDDYYYY;
	private String ccompro;
	
	private String listGuia;
	
	//Periodo
	private Integer periodo;
	private Integer mes;
	private Integer seqMes;
	private String serie;
	
	private String tipoDocSunat;
	
	
	private Double totalPagado;
	
	private String tipoComprobanteSunat;
	
	public String getTipoComprobanteSunat() {
		return tipoComprobanteSunat;
	}

	public void setTipoComprobanteSunat(String tipoComprobanteSunat) {
		this.tipoComprobanteSunat = tipoComprobanteSunat;
	}

	public Double getTotalPagado() {
		return totalPagado;
	}

	public void setTotalPagado(Double totalPagado) {
		this.totalPagado = totalPagado;
	}

	public String getTotalNetoWord() {
		return totalNetoWord;
	}

	public void setTotalNetoWord(String totalNetoWord) {
		this.totalNetoWord = totalNetoWord;
	}
	
	public String getTipoDocSunat() {
		return tipoDocSunat;
	}

	public void setTipoDocSunat(String tipoDocSunat) {
		this.tipoDocSunat = tipoDocSunat;
	}

	public String getSerie() {
		return serie;
	}

	public void setSerie(String serie) {
		this.serie = serie;
	}

	public Integer getPeriodo() {
		return periodo;
	}

	public void setPeriodo(Integer periodo) {
		this.periodo = periodo;
	}

	public Integer getMes() {
		return mes;
	}

	public void setMes(Integer mes) {
		this.mes = mes;
	}

	public Integer getSeqMes() {
		return seqMes;
	}

	public void setSeqMes(Integer seqMes) {
		this.seqMes = seqMes;
	}

	public String getListGuia() {
		return listGuia;
	}

	public void setListGuia(String listGuia) {
		this.listGuia = listGuia;
	}

	public String getFechaComprobanteMMDDYYYY() {
		return fechaComprobanteMMDDYYYY;
	}

	public void setFechaComprobanteMMDDYYYY(String fechaComprobanteMMDDYYYY) {
		this.fechaComprobanteMMDDYYYY = fechaComprobanteMMDDYYYY;
	}
	
	public String getCcompro() {
		return ccompro;
	}

	public void setCcompro(String ccompro) {
		this.ccompro = ccompro;
	}

	public String getFechaComprobanteDDMMYYYY() {
		return fechaComprobanteDDMMYYYY;
	}

	public void setFechaComprobanteDDMMYYYY(String fechaComprobanteDDMMYYYY) {
		this.fechaComprobanteDDMMYYYY = fechaComprobanteDDMMYYYY;
	}

	public String getHoraComprobanteHHMM() {
		return horaComprobanteHHMM;
	}

	public void setHoraComprobanteHHMM(String horaComprobanteHHMM) {
		this.horaComprobanteHHMM = horaComprobanteHHMM;
	}

	public String getFechaComprobanteYYMMDD() {
		return fechaComprobanteYYMMDD;
	}

	public void setFechaComprobanteYYMMDD(String fechaComprobanteYYMMDD) {
		this.fechaComprobanteYYMMDD = fechaComprobanteYYMMDD;
	}

	public String getFechaComprobanteTxt() {
		return fechaComprobanteTxt;
	}

	public void setFechaComprobanteTxt(String fechaComprobanteTxt) {
		this.fechaComprobanteTxt = fechaComprobanteTxt;
	}

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public Integer getSeqComprobante() {
		return seqComprobante;
	}

	public void setSeqComprobante(Integer seqComprobante) {
		this.seqComprobante = seqComprobante;
	}

	public Double getSubTotalNeto() {
		return subTotalNeto;
	}

	public void setSubTotalNeto(Double subTotalNeto) {
		this.subTotalNeto = subTotalNeto;
	}

	public Double getTotalIgv() {
		return totalIgv;
	}
	public void setTotalIgv(Double totalIgv) {
		this.totalIgv = totalIgv;
	}
	
	public String getEstado() {
		return estado;
	}
	public void setEstado(String estado) {
		this.estado = estado;
	}
	
	public String getDireccionCliente() {
		return direccionCliente;
	}
	public void setDireccionCliente(String direccionCliente) {
		this.direccionCliente = direccionCliente;
	}
	public Integer getIdPago() {
		return idPago;
	}
	public void setIdPago(Integer idPago) {
		this.idPago = idPago;
	}
	public String getNumeroDocumentoCliente() {
		return numeroDocumentoCliente;
	}
	public void setNumeroDocumentoCliente(String numeroDocumentoCliente) {
		this.numeroDocumentoCliente = numeroDocumentoCliente;
	}
	public String getTipoDocumentoCliente() {
		return tipoDocumentoCliente;
	}
	public void setTipoDocumentoCliente(String tipoDocumentoCliente) {
		this.tipoDocumentoCliente = tipoDocumentoCliente;
	}
	public String getTipoComprobante() {
		return tipoComprobante;
	}
	public void setTipoComprobante(String tipoComprobante) {
		this.tipoComprobante = tipoComprobante;
	}
	public String getDenominacionCliente() {
		return denominacionCliente;
	}
	public void setDenominacionCliente(String denominacionCliente) {
		this.denominacionCliente = denominacionCliente;
	}
	
	public Integer getIdComprobante() {
		return idComprobante;
	}
	public void setIdComprobante(Integer idComprobante) {
		this.idComprobante = idComprobante;
	}
	public Integer getIdTipoComprobante() {
		return idTipoComprobante;
	}
	public void setIdTipoComprobante(Integer idTipoComprobante) {
		this.idTipoComprobante = idTipoComprobante;
	}
	public String getNumeroComprobante() {
		return numeroComprobante;
	}
	public void setNumeroComprobante(String numeroComprobante) {
		this.numeroComprobante = numeroComprobante;
	}
	public Integer getIdCliente() {
		return idCliente;
	}
	public void setIdCliente(Integer idCliente) {
		this.idCliente = idCliente;
	}
	public String getFechaComprobante() {
		return fechaComprobante;
	}
	public void setFechaComprobante(String fechaComprobante) {
		this.fechaComprobante = fechaComprobante;
	}
	public Double getTotalGeneral() {
		return totalGeneral;
	}
	public void setTotalGeneral(Double totalGeneral) {
		this.totalGeneral = totalGeneral;
	}
	public Double getTotalDescuento() {
		return totalDescuento;
	}
	public void setTotalDescuento(Double totalDescuento) {
		this.totalDescuento = totalDescuento;
	}
	public Double getTotalRecargo() {
		return totalRecargo;
	}
	public void setTotalRecargo(Double totalRecargo) {
		this.totalRecargo = totalRecargo;
	}
	public Double getTotalNeto() {
		return totalNeto;
	}
	public void setTotalNeto(Double totalNeto) {
		this.totalNeto = totalNeto;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
}
