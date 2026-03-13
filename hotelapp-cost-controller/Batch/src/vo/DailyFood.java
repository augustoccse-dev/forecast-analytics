package vo;

public class DailyFood {
	private String trxDate;
	private Double grossRevenue;
	private Double netRevenue;
	private Double consumption;
	private Double actcos;
	private Double otherUsage;
	private Double invDiff;
	private Double potcos;
	private Double totalReceiving;
	private Double purchase;
	private Double transfers;
	
	public DailyFood(){
		this.trxDate="";
		this.grossRevenue=new Double(0.0);
		this.netRevenue=new Double(0.0);
		this.consumption=new Double(0.0);
		this.actcos=new Double(0.0);
		this.otherUsage=new Double(0.0);
		this.invDiff=new Double(0.0);
		this.potcos=new Double(0.0);
		this.totalReceiving=new Double(0.0);
		this.purchase=new Double(0.0);
		this.transfers=new Double(0.0);
	}

	public String getTrxDate() {
		return trxDate;
	}

	public void setTrxDate(String trxDate) {
		this.trxDate = trxDate;
	}

	public Double getGrossRevenue() {
		return grossRevenue;
	}

	public void setGrossRevenue(Double grossRevenue) {
		this.grossRevenue = grossRevenue;
	}

	public Double getNetRevenue() {
		return netRevenue;
	}

	public void setNetRevenue(Double netRevenue) {
		this.netRevenue = netRevenue;
	}

	public Double getConsumption() {
		return consumption;
	}

	public void setConsumption(Double consumption) {
		this.consumption = consumption;
	}

	public Double getActcos() {
		return actcos;
	}

	public void setActcos(Double actcos) {
		this.actcos = actcos;
	}

	public Double getOtherUsage() {
		return otherUsage;
	}

	public void setOtherUsage(Double otherUsage) {
		this.otherUsage = otherUsage;
	}

	public Double getInvDiff() {
		return invDiff;
	}

	public void setInvDiff(Double invDiff) {
		this.invDiff = invDiff;
	}

	public Double getPotcos() {
		return potcos;
	}

	public void setPotcos(Double potcos) {
		this.potcos = potcos;
	}

	public Double getTotalReceiving() {
		return totalReceiving;
	}

	public void setTotalReceiving(Double totalReceiving) {
		this.totalReceiving = totalReceiving;
	}

	public Double getPurchase() {
		return purchase;
	}

	public void setPurchase(Double purchase) {
		this.purchase = purchase;
	}

	public Double getTransfers() {
		return transfers;
	}

	public void setTransfers(Double transfers) {
		this.transfers = transfers;
	}

}
