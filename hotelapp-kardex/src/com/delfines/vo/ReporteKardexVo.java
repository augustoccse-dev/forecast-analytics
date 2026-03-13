package com.delfines.vo;

public class ReporteKardexVo {
	
	private Integer KST_ID;// NUMBER(*,0), 
	private String KST_ADRESSE;// VARCHAR2(254 BYTE), 
	private String KST_NAME;// VARCHAR2(60 BYTE), 
	private String FEC_INI_PER;// DATE, 
	private String FEC_FIN_PER;// DATE, 
	private Integer ART_ID;// NUMBER(*,0), 
	private Integer WES_TYP;// NUMBER(*,0), 
	private Integer ART_COD;// NUMBER(15,0), 
	private String ART_NAME;// VARCHAR2(60 BYTE), 
	private String ART_INFO;// VARCHAR2(254 BYTE), 
	private Integer VPK_NR;// NUMBER(*,0), 
	private String VPK_NAME;// VARCHAR2(60 BYTE), 
		private String TIPO_OPE;// VARCHAR2(2 BYTE), 
	private Integer LFS_STATUS;// NUMBER(*,0), 
	private Integer LFP_STATUS;// NUMBER(*,0), 
	private Integer WES_ID1;// NUMBER(*,0), 
	private Integer WES_ID2;// NUMBER(*,0), 
		private String WES_DOCDATE;// DATE, 
		private String TIPO_DOC;// VARCHAR2(2 BYTE), 
	private String SERIE_DOC;// VARCHAR2(12 BYTE), 
		private String NRO_DOC;// VARCHAR2(60 BYTE), 
	
	private Double CNT_COM;// NUMBER(12,2), 
	private Double CST_UNI_COM;// NUMBER(12,2), 
	private Double CST_TOT_COM;// NUMBER(12,2), 
	
	private Double CNT_VTA;// NUMBER(12,2), 
	private Double CST_UNI_VTA;// NUMBER(12,2), 
	private Double CST_TOT_VTA;// NUMBER(12,2), 
	
	private Double CNT_SLD_FIN;// NUMBER(12,2), 
	private Double CST_UNI_SLD_FIN;// NUMBER(12,2), 
	private Double CST_TOT_SLD_FIN;// NUMBER(12,2),
	
	public Integer getKST_ID() {
		return KST_ID;
	}
	public void setKST_ID(Integer kST_ID) {
		KST_ID = kST_ID;
	}
	public String getKST_ADRESSE() {
		return KST_ADRESSE;
	}
	public void setKST_ADRESSE(String kST_ADRESSE) {
		KST_ADRESSE = kST_ADRESSE;
	}
	public String getKST_NAME() {
		return KST_NAME;
	}
	public void setKST_NAME(String kST_NAME) {
		KST_NAME = kST_NAME;
	}
	public String getFEC_INI_PER() {
		return FEC_INI_PER;
	}
	public void setFEC_INI_PER(String fEC_INI_PER) {
		FEC_INI_PER = fEC_INI_PER;
	}
	public String getFEC_FIN_PER() {
		return FEC_FIN_PER;
	}
	public void setFEC_FIN_PER(String fEC_FIN_PER) {
		FEC_FIN_PER = fEC_FIN_PER;
	}
	public Integer getART_ID() {
		return ART_ID;
	}
	public void setART_ID(Integer aRT_ID) {
		ART_ID = aRT_ID;
	}
	public Integer getWES_TYP() {
		return WES_TYP;
	}
	public void setWES_TYP(Integer wES_TYP) {
		WES_TYP = wES_TYP;
	}
	public Integer getART_COD() {
		return ART_COD;
	}
	public void setART_COD(Integer aRT_COD) {
		ART_COD = aRT_COD;
	}
	public String getART_NAME() {
		return ART_NAME;
	}
	public void setART_NAME(String aRT_NAME) {
		ART_NAME = aRT_NAME;
	}
	public String getART_INFO() {
		return ART_INFO;
	}
	public void setART_INFO(String aRT_INFO) {
		ART_INFO = aRT_INFO;
	}
	public Integer getVPK_NR() {
		return VPK_NR;
	}
	public void setVPK_NR(Integer vPK_NR) {
		VPK_NR = vPK_NR;
	}
	public String getVPK_NAME() {
		return VPK_NAME;
	}
	public void setVPK_NAME(String vPK_NAME) {
		VPK_NAME = vPK_NAME;
	}
	public String getTIPO_OPE() {
		return TIPO_OPE;
	}
	public void setTIPO_OPE(String tIPO_OPE) {
		TIPO_OPE = tIPO_OPE;
	}
	public Integer getLFS_STATUS() {
		return LFS_STATUS;
	}
	public void setLFS_STATUS(Integer lFS_STATUS) {
		LFS_STATUS = lFS_STATUS;
	}
	public Integer getLFP_STATUS() {
		return LFP_STATUS;
	}
	public void setLFP_STATUS(Integer lFP_STATUS) {
		LFP_STATUS = lFP_STATUS;
	}
	public Integer getWES_ID1() {
		return WES_ID1;
	}
	public void setWES_ID1(Integer wES_ID1) {
		WES_ID1 = wES_ID1;
	}
	public Integer getWES_ID2() {
		return WES_ID2;
	}
	public void setWES_ID2(Integer wES_ID2) {
		WES_ID2 = wES_ID2;
	}
	public String getWES_DOCDATE() {
		return WES_DOCDATE;
	}
	public void setWES_DOCDATE(String wES_DOCDATE) {
		WES_DOCDATE = wES_DOCDATE;
	}
	public String getTIPO_DOC() {
		return TIPO_DOC;
	}
	public void setTIPO_DOC(String tIPO_DOC) {
		TIPO_DOC = tIPO_DOC;
	}
	public String getSERIE_DOC() {
		return SERIE_DOC;
	}
	public void setSERIE_DOC(String sERIE_DOC) {
		SERIE_DOC = sERIE_DOC;
	}
	public String getNRO_DOC() {
		return NRO_DOC;
	}
	public void setNRO_DOC(String nRO_DOC) {
		NRO_DOC = nRO_DOC;
	}
	public Double getCNT_COM() {
		return CNT_COM;
	}
	public void setCNT_COM(Double cNT_COM) {
		CNT_COM = cNT_COM;
	}
	public Double getCST_UNI_COM() {
		return CST_UNI_COM;
	}
	public void setCST_UNI_COM(Double cST_UNI_COM) {
		CST_UNI_COM = cST_UNI_COM;
	}
	public Double getCST_TOT_COM() {
		return CST_TOT_COM;
	}
	public void setCST_TOT_COM(Double cST_TOT_COM) {
		CST_TOT_COM = cST_TOT_COM;
	}
	public Double getCNT_VTA() {
		return CNT_VTA;
	}
	public void setCNT_VTA(Double cNT_VTA) {
		CNT_VTA = cNT_VTA;
	}
	public Double getCST_UNI_VTA() {
		return CST_UNI_VTA;
	}
	public void setCST_UNI_VTA(Double cST_UNI_VTA) {
		CST_UNI_VTA = cST_UNI_VTA;
	}
	public Double getCST_TOT_VTA() {
		return CST_TOT_VTA;
	}
	public void setCST_TOT_VTA(Double cST_TOT_VTA) {
		CST_TOT_VTA = cST_TOT_VTA;
	}
	public Double getCNT_SLD_FIN() {
		return CNT_SLD_FIN;
	}
	public void setCNT_SLD_FIN(Double cNT_SLD_FIN) {
		CNT_SLD_FIN = cNT_SLD_FIN;
	}
	public Double getCST_UNI_SLD_FIN() {
		return CST_UNI_SLD_FIN;
	}
	public void setCST_UNI_SLD_FIN(Double cST_UNI_SLD_FIN) {
		CST_UNI_SLD_FIN = cST_UNI_SLD_FIN;
	}
	public Double getCST_TOT_SLD_FIN() {
		return CST_TOT_SLD_FIN;
	}
	public void setCST_TOT_SLD_FIN(Double cST_TOT_SLD_FIN) {
		CST_TOT_SLD_FIN = cST_TOT_SLD_FIN;
	}
}
