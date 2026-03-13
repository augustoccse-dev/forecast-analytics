package vo;

public class SalesArticleRVC {
	private String overGroup;
	private String outlet;
	private String salesLocation;
	
	private String noProduct;
	private String product;
	private String dateRvc;
	
	private Double qty;
	private Double price;
	private Double netTotal;
	private Double grossTotal;
	private Double cosUni;
	private Double cosPorc;
	private Double cm;
	private Double cmTotal;
	private Double mu;
	private Double potMu;
	
	private Double cosTotal;
	private Double venTotal;
	
	public SalesArticleRVC(){
		this.overGroup=new String("");
		this.outlet=new String("");
		this.salesLocation=new String("");
		
		this.noProduct=new String("");
		this.product=new String("");
		this.dateRvc=new String("");
		
		this.qty=new Double(0.0);
		this.price=new Double(0.0);
		this.netTotal=new Double(0.0);
		this.grossTotal=new Double(0.0);
		this.cosUni=new Double(0.0);
		this.cosPorc=new Double(0.0);
		this.cm=new Double(0.0);
		this.cmTotal=new Double(0.0);
		this.mu=new Double(0.0);
		this.potMu=new Double(0.0);
		
		this.cosTotal=new Double(0.0);
		this.venTotal=new Double(0.0);
	}
	
	public String getNoProduct() {
		return noProduct;
	}
	public void setNoProduct(String noProduct) {
		this.noProduct = noProduct;
	}
	public String getProduct() {
		return product;
	}
	public void setProduct(String product) {
		this.product = product;
	}
	public String getDateRvc() {
		return dateRvc;
	}
	public void setDateRvc(String dateRvc) {
		this.dateRvc = dateRvc;
	}
	public Double getQty() {
		return qty;
	}
	public void setQty(Double qty) {
		this.qty = qty;
	}
	public Double getPrice() {
		return price;
	}
	public void setPrice(Double price) {
		this.price = price;
	}
	public Double getNetTotal() {
		return netTotal;
	}
	public void setNetTotal(Double netTotal) {
		this.netTotal = netTotal;
	}
	public Double getGrossTotal() {
		return grossTotal;
	}
	public void setGrossTotal(Double grossTotal) {
		this.grossTotal = grossTotal;
	}
	public Double getCosUni() {
		return cosUni;
	}
	public void setCosUni(Double cosUni) {
		this.cosUni = cosUni;
	}
	public Double getCosPorc() {
		return cosPorc;
	}
	public void setCosPorc(Double cosPorc) {
		this.cosPorc = cosPorc;
	}
	public Double getCm() {
		return cm;
	}
	public void setCm(Double cm) {
		this.cm = cm;
	}
	public Double getCmTotal() {
		return cmTotal;
	}
	public void setCmTotal(Double cmTotal) {
		this.cmTotal = cmTotal;
	}
	public Double getMu() {
		return mu;
	}
	public void setMu(Double mu) {
		this.mu = mu;
	}
	public Double getPotMu() {
		return potMu;
	}
	public void setPotMu(Double potMu) {
		this.potMu = potMu;
	}
	public Double getCosTotal() {
		return cosTotal;
	}
	public void setCosTotal(Double cosTotal) {
		this.cosTotal = cosTotal;
	}
	public Double getVenTotal() {
		return venTotal;
	}
	public void setVenTotal(Double venTotal) {
		this.venTotal = venTotal;
	}
	public String getOverGroup() {
		return overGroup;
	}
	public void setOverGroup(String overGroup) {
		this.overGroup = overGroup;
	}
	public String getOutlet() {
		return outlet;
	}
	public void setOutlet(String outlet) {
		this.outlet = outlet;
	}
	public String getSalesLocation() {
		return salesLocation;
	}
	public void setSalesLocation(String salesLocation) {
		this.salesLocation = salesLocation;
	}
	
}

