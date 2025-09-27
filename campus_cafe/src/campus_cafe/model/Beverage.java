package campus_cafe.model;

import java.math.BigDecimal;

public class Beverage extends Product{
	private Size size;
	
	public Beverage(String id, String name, BigDecimal basePrice) {
		this(id, name, basePrice, Size.Medium);
	}
	
	public Beverage(String id, String name, BigDecimal basePrice, Size size) {
		super(id, name, basePrice);
		setSize(size);
	} 
	
	public Size getSize() {
		return size;
	}

	public void setSize(Size size) {
		if (size==null||size.toString().trim().isEmpty()) {
			throw new IllegalArgumentException("The beverage must have a size.");
		}
		this.size = size;
	}
	
	@Override
	public BigDecimal price() {
		BigDecimal finalPrice = getBasePrice();
		BigDecimal m = size.getMultiplier();
		finalPrice = finalPrice.multiply(m);
		return finalPrice;
	}
}
