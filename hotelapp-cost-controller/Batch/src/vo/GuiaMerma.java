package vo;

public class GuiaMerma {
	private String verbrDate;
	private Integer kstId;
    private String kstName;
    private Double verbrTotal;
    private String vbrInfo;
    private String vbrName;
    
    public String getVerbrDate() {
		return verbrDate;
	}

	public void setVerbrDate(String verbrDate) {
		this.verbrDate = verbrDate;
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

	public Double getVerbrTotal() {
		return verbrTotal;
	}

	public void setVerbrTotal(Double verbrTotal) {
		this.verbrTotal = verbrTotal;
	}

	public String getVbrInfo() {
		return vbrInfo;
	}

	public void setVbrInfo(String vbrInfo) {
		this.vbrInfo = vbrInfo;
	}

	public String getVbrName() {
		return vbrName;
	}

	public void setVbrName(String vbrName) {
		this.vbrName = vbrName;
	}

	public GuiaMerma(){
		this.verbrDate=new String("");
		this.kstId=new Integer(0);
		this.kstName=new String("");
		this.verbrTotal=new Double(0.0);
		this.vbrInfo=new String("");
		this.vbrName=new String("");
	}
    
	
}
