package campus_cafe.model;

import java.math.BigDecimal;

public class Food extends Product{
	private boolean extraCheese = false;
	private static final BigDecimal extraCheeseCharge = new BigDecimal("0.50");
	
	public Food(String id, String name, BigDecimal basePrice) {
		this(id, name, basePrice, false);
	}
	
	
	// Meaningless
	public Food(String id, String name, BigDecimal basePrice, boolean extraCheese) {
		super(id, name, basePrice);
		this.extraCheese = extraCheese;
	}
	
	public boolean getExtraCheese() {
		return extraCheese;
	}
	
	public void setExtraCheese(boolean extraCheese) {
		this.extraCheese = extraCheese;
	}
	
	@Override
	public BigDecimal price() {
		BigDecimal finalPrice = getBasePrice();
		if (extraCheese) {
			finalPrice = finalPrice.add(extraCheeseCharge);
		}
		return finalPrice;
	}
	
}
