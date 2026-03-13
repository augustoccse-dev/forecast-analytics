package vo;

public class FinJrnlArticles {
	
	private Integer quantity;
	private String room;
	private Integer articleId;
	private String articleCode;
	private String description;
	private Double guestAccountDebit;
	private Double guestAccountCredit;
	private Integer cashierId;
	private String cashierName;
	private String trxDate;
	
	public FinJrnlArticles(){
		this.quantity=new Integer(0);
		this.room=new String("");
		this.articleId=new Integer(0);
		this.articleCode=new String("");
		this.description=new String("");
		this.guestAccountDebit=new Double(0.0);
		this.guestAccountCredit=new Double(0.0);
		this.cashierId=new Integer(0);
		this.cashierName=new String("");
		this.trxDate=new String("");
	}
	
	public Integer getQuantity() {
		return quantity;
	}
	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}
	public String getRoom() {
		return room;
	}
	public void setRoom(String room) {
		this.room = room;
	}
	public Integer getArticleId() {
		return articleId;
	}
	public void setArticleId(Integer articleId) {
		this.articleId = articleId;
	}
	public String getArticleCode() {
		return articleCode;
	}
	public void setArticleCode(String articleCode) {
		this.articleCode = articleCode;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public Double getGuestAccountDebit() {
		return guestAccountDebit;
	}
	public void setGuestAccountDebit(Double guestAccountDebit) {
		this.guestAccountDebit = guestAccountDebit;
	}
	public Double getGuestAccountCredit() {
		return guestAccountCredit;
	}
	public void setGuestAccountCredit(Double guestAccountCredit) {
		this.guestAccountCredit = guestAccountCredit;
	}
	public Integer getCashierId() {
		return cashierId;
	}
	public void setCashierId(Integer cashierId) {
		this.cashierId = cashierId;
	}
	public String getCashierName() {
		return cashierName;
	}
	public void setCashierName(String cashierName) {
		this.cashierName = cashierName;
	}
	public String getTrxDate() {
		return trxDate;
	}
	public void setTrxDate(String trxDate) {
		this.trxDate = trxDate;
	}

	
}
