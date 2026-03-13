package com.delfines.vo.leads;

public class ReporteGeneral {
	private Integer idLead; 
	private String adsetName; 
	private String area ;
	private String subArea; 
	private Double precioPaxAdulto; 
	private Double precioPaxNinyo ;
	private String fechaAdset ;
	private Integer paxAdulto ;
	private Integer paxNinyo ;
	private String nombreCliente; 
	private String emailCliente ;
	private String telefonoCliente; 
	private String fechaCarga ;
	private Double totalPaqAdulto; 
	private Double totalPaqNinyo ;
	private Double totalReserva ;
	private String cotizado ;
	private String fechaContacto; 
	private String canal ;
	private String reserva; 
	private String motivo ;
    private Integer paxFinal; 
    private Double revenue ;
    private String servicioFinal; 
    private String ejecutivo ;
    private String observacion; 
    private String fechaProxima; 
    private Integer seqSeguimiento;
    private Integer idEstadoSeguimiento;
    
    private Integer conSeguimiento;
	private Integer sinSeguimiento;

	public Integer getConSeguimiento() {
		return (idEstadoSeguimiento==1?1:0);
	}
	public Integer getSinSeguimiento() {
		return (idEstadoSeguimiento==0?1:0);
	}
	
	public Integer getIdEstadoSeguimiento() {
		return idEstadoSeguimiento;
	}
	public void setIdEstadoSeguimiento(Integer idEstadoSeguimiento) {
		this.idEstadoSeguimiento = idEstadoSeguimiento;
	}
	public Integer getIdLead() {
		return idLead;
	}
	public void setIdLead(Integer idLead) {
		this.idLead = idLead;
	}
	public String getAdsetName() {
		return adsetName;
	}
	public void setAdsetName(String adsetName) {
		this.adsetName = adsetName;
	}
	public String getArea() {
		return area;
	}
	public void setArea(String area) {
		this.area = area;
	}
	public String getSubArea() {
		return subArea;
	}
	public void setSubArea(String subArea) {
		this.subArea = subArea;
	}
	public Double getPrecioPaxAdulto() {
		return precioPaxAdulto;
	}
	public void setPrecioPaxAdulto(Double precioPaxAdulto) {
		this.precioPaxAdulto = precioPaxAdulto;
	}
	public Double getPrecioPaxNinyo() {
		return precioPaxNinyo;
	}
	public void setPrecioPaxNinyo(Double precioPaxNinyo) {
		this.precioPaxNinyo = precioPaxNinyo;
	}
	public String getFechaAdset() {
		return fechaAdset;
	}
	public void setFechaAdset(String fechaAdset) {
		this.fechaAdset = fechaAdset;
	}
	public Integer getPaxAdulto() {
		return paxAdulto;
	}
	public void setPaxAdulto(Integer paxAdulto) {
		this.paxAdulto = paxAdulto;
	}
	public Integer getPaxNinyo() {
		return paxNinyo;
	}
	public void setPaxNinyo(Integer paxNinyo) {
		this.paxNinyo = paxNinyo;
	}
	public String getNombreCliente() {
		return nombreCliente;
	}
	public void setNombreCliente(String nombreCliente) {
		this.nombreCliente = nombreCliente;
	}
	public String getEmailCliente() {
		return emailCliente;
	}
	public void setEmailCliente(String emailCliente) {
		this.emailCliente = emailCliente;
	}
	public String getTelefonoCliente() {
		return telefonoCliente;
	}
	public void setTelefonoCliente(String telefonoCliente) {
		this.telefonoCliente = telefonoCliente;
	}
	public String getFechaCarga() {
		return fechaCarga;
	}
	public void setFechaCarga(String fechaCarga) {
		this.fechaCarga = fechaCarga;
	}
	public Double getTotalPaqAdulto() {
		return totalPaqAdulto;
	}
	public void setTotalPaqAdulto(Double totalPaqAdulto) {
		this.totalPaqAdulto = totalPaqAdulto;
	}
	public Double getTotalPaqNinyo() {
		return totalPaqNinyo;
	}
	public void setTotalPaqNinyo(Double totalPaqNinyo) {
		this.totalPaqNinyo = totalPaqNinyo;
	}
	public Double getTotalReserva() {
		return totalReserva;
	}
	public void setTotalReserva(Double totalReserva) {
		this.totalReserva = totalReserva;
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
	public String getServicioFinal() {
		return servicioFinal;
	}
	public void setServicioFinal(String servicioFinal) {
		this.servicioFinal = servicioFinal;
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
    
}
