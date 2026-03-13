package com.delfines.vo;

import com.delfines.business.Util;

public class MicrosCheck {
	
	private Long checkDetailId;
	private Long checkid;
	private Integer checkNumber;
	private Integer detailIndex;
	private Integer salesCount;
	private Double salesTotal;
	private String serviceText;
	private Integer numTable;
	private String secureDetail;
	private String outlet;
	private String postingTime;
	private Integer covers;
	private String postinghhmm;
	private Integer postingMinute;
	private Double payment;
	private String empleado;
	
	public Double getPayment() {
		return payment;
	}

	public void setPayment(Double payment) {
		this.payment = payment;
	}
	
	public String getEmpleado() {
		return empleado;
	}

	public void setEmpleado(String empleado) {
		this.empleado = empleado;
	}

	public Integer getPostingMinute() {
		return postingMinute;
	}

	public void setPostingMinute(Integer postingMinute) {
		this.postingMinute = postingMinute;
	}

	public String getPostinghhmm() {
		return postinghhmm;
	}

	public void setPostinghhmm(String postinghhmm) {
		this.postinghhmm = postinghhmm;
	}

	public Integer getCovers() {
		return covers;
	}

	public void setCovers(Integer covers) {
		this.covers = covers;
	}

	public String getPostingTime() {
		return postingTime;
	}

	public void setPostingTime(String postingTime) {
		this.postingTime = postingTime;
	}

	public String getfSalesTotal() {
		return Util.format(this.salesTotal);
	}

	public Long getCheckDetailId() {
		return checkDetailId;
	}

	public void setCheckDetailId(Long checkDetailId) {
		this.checkDetailId = checkDetailId;
	}
	public Long getCheckid() {
		return checkid;
	}
	public void setCheckid(Long checkid) {
		this.checkid = checkid;
	}
	public Integer getCheckNumber() {
		return checkNumber;
	}
	public void setCheckNumber(Integer checkNumber) {
		this.checkNumber = checkNumber;
	}
	public Integer getDetailIndex() {
		return detailIndex;
	}
	public void setDetailIndex(Integer detailIndex) {
		this.detailIndex = detailIndex;
	}
	public Integer getSalesCount() {
		return salesCount;
	}
	public void setSalesCount(Integer salesCount) {
		this.salesCount = salesCount;
	}
	public Double getSalesTotal() {
		return salesTotal;
	}
	public void setSalesTotal(Double salesTotal) {
		this.salesTotal = salesTotal;
	}
	public String getServiceText() {
		return serviceText;
	}
	public void setServiceText(String serviceText) {
		this.serviceText = serviceText;
	}
	public Integer getNumTable() {
		return numTable;
	}
	public void setNumTable(Integer numTable) {
		this.numTable = numTable;
	}
	public String getSecureDetail() {
		return secureDetail;
	}
	public void setSecureDetail(String secureDetail) {
		this.secureDetail = secureDetail;
	}
	public String getOutlet() {
		return outlet;
	}
	public void setOutlet(String outlet) {
		this.outlet = outlet;
	}
	
	
}
