package entities_enum;

public enum OrderStatus {
	PENDING_PAYMENT (0),
	PROCESSING (1),
	SHIPPED(2),
	DELIVERED(3);
	
	private final int orderNumber;
	OrderStatus (int orderNumber){
		this.orderNumber = orderNumber;
	}
	public int getOrderNumber() {
		return orderNumber;
	}
}
