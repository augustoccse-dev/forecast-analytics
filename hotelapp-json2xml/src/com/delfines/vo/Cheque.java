package com.delfines.vo;

import com.delfines.Constante;
import com.delfines.business.Util;

public class Cheque {
	private String CNUMCTA;
	private String CNUMCHE;
	private String CFECCHE;
	private String CDESCTA;
	private String CCODMON;
	private String CNOMCHE;
	private Double NIMPOCH;
	private String CCODIGO;
	private String CCONCEP;
	private Double NTIPCAM;
	private String DFECCHE;
	private Integer CARTERA;
	private String CARTERADESC;
	private Integer ESTADOCARTERA;
	private String ESTADOCARTERADESC;
	
	private String colorEstado;
	private String FNIMPOCH;
	private String colorEstadoCartera;
	
	private String CHDFECENT;
	
	public String getColorEstadoCartera() {
		if(ESTADOCARTERA==Constante.ESTADO_CARTERA_PENDIENTE_1){
			colorEstadoCartera="#FFFFFF";
		}else if(ESTADOCARTERA==Constante.ESTADO_CARTERA_PARA_PAGO_2){
			colorEstadoCartera="#98FB98";
		}else if(ESTADOCARTERA==Constante.ESTADO_CARTERA_PAGADO_3){
			colorEstadoCartera="#FFE4B5";
		}
		return colorEstadoCartera;
	}
	
    public String getColorEstado() {
		if(CARTERA==Constante.ESTADO_CHEQUE_GIRADO_3){
			colorEstado="default";
		}else if(CARTERA==Constante.ESTADO_CHEQUE_CARTERA_1){
			colorEstado="success";
		}else if(CARTERA==Constante.ESTADO_CHEQUE_ENTREGADO_2){
			colorEstado="danger";
		}
		return colorEstado;
	}

    public String getCHDFECENT() {
		return CHDFECENT;
	}

	public void setCHDFECENT(String cHDFECENT) {
		CHDFECENT = cHDFECENT;
	}
	
    public String getESTADOCARTERADESC() {
		return ESTADOCARTERADESC;
	}

	public void setESTADOCARTERADESC(String eSTADOCARTERADESC) {
		ESTADOCARTERADESC = eSTADOCARTERADESC;
	}
	
	public Integer getESTADOCARTERA() {
		return ESTADOCARTERA;
	}

	public void setESTADOCARTERA(Integer eSTADOCARTERA) {
		ESTADOCARTERA = eSTADOCARTERA;
	}
	
	public String getFNIMPOCH() {
		return Util.format(NIMPOCH);
	}

	public String getCARTERADESC() {
		return CARTERADESC;
	}

	public void setCARTERADESC(String cARTERADESC) {
		CARTERADESC = cARTERADESC;
	}
	
	public String getCNUMCTA() {
		return CNUMCTA;
	}

	public void setCNUMCTA(String cNUMCTA) {
		CNUMCTA = cNUMCTA;
	}

	public String getCNUMCHE() {
		return CNUMCHE;
	}

	public void setCNUMCHE(String cNUMCHE) {
		CNUMCHE = cNUMCHE;
	}

	public String getCFECCHE() {
		return CFECCHE;
	}

	public void setCFECCHE(String cFECCHE) {
		CFECCHE = cFECCHE;
	}

	public String getCDESCTA() {
		return CDESCTA;
	}

	public void setCDESCTA(String cDESCTA) {
		CDESCTA = cDESCTA;
	}

	public String getCCODMON() {
		return CCODMON;
	}

	public void setCCODMON(String cCODMON) {
		CCODMON = cCODMON;
	}

	public String getCNOMCHE() {
		return CNOMCHE;
	}

	public void setCNOMCHE(String cNOMCHE) {
		CNOMCHE = cNOMCHE;
	}

	public Double getNIMPOCH() {
		return NIMPOCH;
	}

	public void setNIMPOCH(Double nIMPOCH) {
		NIMPOCH = nIMPOCH;
	}

	public String getCCODIGO() {
		return CCODIGO;
	}

	public void setCCODIGO(String cCODIGO) {
		CCODIGO = cCODIGO;
	}

	public String getCCONCEP() {
		return CCONCEP;
	}

	public void setCCONCEP(String cCONCEP) {
		CCONCEP = cCONCEP;
	}

	public Double getNTIPCAM() {
		return NTIPCAM;
	}

	public void setNTIPCAM(Double nTIPCAM) {
		NTIPCAM = nTIPCAM;
	}

	public String getDFECCHE() {
		return DFECCHE;
	}

	public void setDFECCHE(String dFECCHE) {
		DFECCHE = dFECCHE;
	}

	public Integer getCARTERA() {
		return CARTERA;
	}

	public void setCARTERA(Integer cARTERA) {
		CARTERA = cARTERA;
	}
	
}
