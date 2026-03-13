package com.delfines.vo;

import com.delfines.business.Util;

public class MicrosInvoice {
	
	private String cfcnumser;
	private String cfcnumdoc;
	private String cfdfecdoc;
	private String cfdfecven;
	private String cfccodcli;
	private String cfcnombre;
	private String cfccodmon;
	
	private Double cfntipcam;
	private Double cfnprecio;
	private Double cfnigv;
	private Double others;
	private Double cfnimport;
	
	public String getSfntipcam(){
		return Util.format(cfntipcam);
	}
	public String getSfnprecio(){
		return Util.format(cfnprecio);
	}
	public String getSfnigv(){
		return Util.format(cfnigv);
	}
	public String getSothers(){
		return Util.format(others);
	}
	public String getSfnimport(){
		return Util.format(cfnimport);
	}
	
	public String getCfcnumser() {
		return cfcnumser;
	}
	public void setCfcnumser(String cfcnumser) {
		this.cfcnumser = cfcnumser;
	}
	public String getCfcnumdoc() {
		return cfcnumdoc;
	}
	public void setCfcnumdoc(String cfcnumdoc) {
		this.cfcnumdoc = cfcnumdoc;
	}
	public String getCfdfecdoc() {
		return cfdfecdoc;
	}
	public void setCfdfecdoc(String cfdfecdoc) {
		this.cfdfecdoc = cfdfecdoc;
	}
	public String getCfdfecven() {
		return cfdfecven;
	}
	public void setCfdfecven(String cfdfecven) {
		this.cfdfecven = cfdfecven;
	}
	public String getCfccodcli() {
		return cfccodcli;
	}
	public void setCfccodcli(String cfccodcli) {
		this.cfccodcli = cfccodcli;
	}
	public String getCfcnombre() {
		return cfcnombre;
	}
	public void setCfcnombre(String cfcnombre) {
		this.cfcnombre = cfcnombre;
	}
	public String getCfccodmon() {
		return cfccodmon;
	}
	public void setCfccodmon(String cfccodmon) {
		this.cfccodmon = cfccodmon;
	}
	public Double getCfntipcam() {
		return cfntipcam;
	}
	public void setCfntipcam(Double cfntipcam) {
		this.cfntipcam = cfntipcam;
	}
	public Double getCfnprecio() {
		return cfnprecio;
	}
	public void setCfnprecio(Double cfnprecio) {
		this.cfnprecio = cfnprecio;
	}
	public Double getCfnigv() {
		return cfnigv;
	}
	public void setCfnigv(Double cfnigv) {
		this.cfnigv = cfnigv;
	}
	public Double getOthers() {
		return others;
	}
	public void setOthers(Double others) {
		this.others = others;
	}
	public Double getCfnimport() {
		return cfnimport;
	}
	public void setCfnimport(Double cfnimport) {
		this.cfnimport = cfnimport;
	}
}
