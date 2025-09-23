package campus_cafe.model;

import java.math.BigDecimal;

public abstract class Product {
	private String id;
	private String name;
	private BigDecimal basePrice;
	public Product(String id, String name, BigDecimal basePrice) {
		setId(id);
		setName(name);
		setBasePrice(basePrice);
	}
	
	public String getId() {
		return id;
	}
	
	public void setId(String id) {
		if (id == null || id.trim().isEmpty()) {
			throw new IllegalArgumentException("The item's id can't be empty");
		} 
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		if (name == null || name.trim().isEmpty()) {
			throw new IllegalArgumentException("The item's name can't be empty");
		}
		this.name = name.trim();
	}
	
	public BigDecimal getBasePrice() {
		return basePrice;
	}
	
	public void setBasePrice(BigDecimal basePrice) {
		if (basePrice == null || basePrice.toString().trim().isEmpty()) {
			throw new IllegalArgumentException("The item must have a price");
		}
		if (basePrice.compareTo(BigDecimal.ZERO) < 0) {
		    throw new IllegalArgumentException("The item's price can't be negative");
		}
		this.basePrice = basePrice;
	}
	
	public abstract BigDecimal price();
	
	public String getDisplayName() {
        return String.format("%s - %s", id, name);
    }
}
