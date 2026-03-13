package com.delfines.vo.leads;

public class ReporteCorreos {
	private Integer idEmail; 
	private String senderEmailAddress;
	private String subjectEmail;
	private String dSentOn;
    private String cotizado;
    private String fechaContacto;
	private String canal;
	private String reserva;
	private String motivo;
    private Integer paxFinal; 
    private Double revenue;
    private String ejecutivo;
    private String observacion; 
    private String fechaProxima; 
    private Integer seqSeguimiento;
    private String poseeSeguimiento;
    private String servicioFinal;
    
    private Integer conSeguimiento;
	private Integer sinSeguimiento;

	private Integer idEstadoSeguimiento;
	private String area;
	
	public String getArea() {
		return area;
	}
	public void setArea(String area) {
		this.area = area;
	}
	public Integer getIdEstadoSeguimiento() {
		return idEstadoSeguimiento;
	}
	public void setIdEstadoSeguimiento(Integer idEstadoSeguimiento) {
		this.idEstadoSeguimiento = idEstadoSeguimiento;
	}
	public Integer getConSeguimiento() {
		return (idEstadoSeguimiento==1?1:0);
	}
	public Integer getSinSeguimiento() {
		return (idEstadoSeguimiento==0?1:0);
	}
	
    public String getPoseeSeguimiento() {
		return poseeSeguimiento;
	}
	public void setPoseeSeguimiento(String poseeSeguimiento) {
		this.poseeSeguimiento = poseeSeguimiento;
	}
	public Integer getIdEmail() {
		return idEmail;
	}
	public void setIdEmail(Integer idEmail) {
		this.idEmail = idEmail;
	}
	public String getSenderEmailAddress() {
		return senderEmailAddress;
	}
	public void setSenderEmailAddress(String senderEmailAddress) {
		this.senderEmailAddress = senderEmailAddress;
	}
	public String getSubjectEmail() {
		return subjectEmail;
	}
	public void setSubjectEmail(String subjectEmail) {
		this.subjectEmail = subjectEmail;
	}
	public String getdSentOn() {
		return dSentOn;
	}
	public void setdSentOn(String dSentOn) {
		this.dSentOn = dSentOn;
	}
	public String getCotizado() {
		return cotizado;
	}
	public void setCotizado(String cotizado) {
		this.cotizado = cotizado;
	}
	public String getFechaContacto() {
		return fechaContacto;
	}
	public void setFechaContacto(String fechaContacto) {
		this.fechaContacto = fechaContacto;
	}
	public String getCanal() {
		return canal;
	}
	public void setCanal(String canal) {
		this.canal = canal;
	}
	public String getReserva() {
		return reserva;
	}
	public void setReserva(String reserva) {
		this.reserva = reserva;
	}
	public String getMotivo() {
		return motivo;
	}
	public void setMotivo(String motivo) {
		this.motivo = motivo;
	}
	public Integer getPaxFinal() {
		return paxFinal;
	}
	public void setPaxFinal(Integer paxFinal) {
		this.paxFinal = paxFinal;
	}
	public Double getRevenue() {
		return revenue;
	}
	public void setRevenue(Double revenue) {
		this.revenue = revenue;
	}
	public String getEjecutivo() {
		return ejecutivo;
	}
	public void setEjecutivo(String ejecutivo) {
		this.ejecutivo = ejecutivo;
	}
	public String getObservacion() {
		return observacion;
	}
	public void setObservacion(String observacion) {
		this.observacion = observacion;
	}
	public String getFechaProxima() {
		return fechaProxima;
	}
	public void setFechaProxima(String fechaProxima) {
		this.fechaProxima = fechaProxima;
	}
	public Integer getSeqSeguimiento() {
		return seqSeguimiento;
	}
	public void setSeqSeguimiento(Integer seqSeguimiento) {
		this.seqSeguimiento = seqSeguimiento;
	}

	public String getServicioFinal() {
		return servicioFinal;
	}
	public void setServicioFinal(String servicioFinal) {
		this.servicioFinal = servicioFinal;
	}
    
}
