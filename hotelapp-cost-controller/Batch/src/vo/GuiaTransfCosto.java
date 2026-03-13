package vo;

public class GuiaTransfCosto {
	private String lbwDate;
	private Integer kstId;
	private String kstName;
	private String lbwName;
	private Double lbwTotal;
	private String lbwInfo;
	private String kstNameTransferTo;
	private String bstName;
    
	public GuiaTransfCosto(){
		this.lbwDate=new String("");
		this.kstId=new Integer(0);
		this.kstName=new String("");
		this.lbwName=new String("");
		this.lbwTotal=new Double(0.0);
		this.lbwInfo=new String("");	
		this.kstNameTransferTo=new String("");
		this.bstName=new String("");
	}

	public String getBstName() {
		return bstName;
	}

	public void setBstName(String bstName) {
		this.bstName = bstName;
	}
	
	public String getKstNameTransferTo() {
		return kstNameTransferTo;
	}

	public void setKstNameTransferTo(String kstNameTransferTo) {
		this.kstNameTransferTo = kstNameTransferTo;
	}
	
	public String getLbwDate() {
		return lbwDate;
	}
	public void setLbwDate(String lbwDate) {
		this.lbwDate = lbwDate;
	}
	public Integer getKstId() {
		return kstId;
	}
	public void setKstId(Integer kstId) {
		this.kstId = kstId;
	}
	public String getKstName() {
		return kstName;
	}
	public void setKstName(String kstName) {
		this.kstName = kstName;
	}
	public String getLbwName() {
		return lbwName;
	}
	public void setLbwName(String lbwName) {
		this.lbwName = lbwName;
	}
	public Double getLbwTotal() {
		return lbwTotal;
	}
	public void setLbwTotal(Double lbwTotal) {
		this.lbwTotal = lbwTotal;
	}
	public String getLbwInfo() {
		return lbwInfo;
	}
	public void setLbwInfo(String lbwInfo) {
		this.lbwInfo = lbwInfo;
	}
	
}
