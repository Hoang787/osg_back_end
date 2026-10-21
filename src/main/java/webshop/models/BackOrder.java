package webshop.models;

public class BackOrder {
	
	
	private Order order;
	
	private Line line;

	public BackOrder() {
		
	}

	public BackOrder(Order order, Line line) {
		
		this.order = order;
		this.line = line;
	}

	public Order getOrder() {
		return order;
	}

	public void setOrder(Order order) {
		this.order = order;
	}

	public Line getLine() {
		return line;
	}

	public void setLine(Line line) {
		this.line = line;
	}
	
	
	

}
