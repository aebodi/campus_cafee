package campus_cafe.model;
import java.math.BigDecimal;

public enum Size {
	Small("1.00"),
	Medium("1.25"),
	Large("1.50");
	
	private final BigDecimal multiplier;
	Size(String multiplier) {
		this.multiplier = new BigDecimal(multiplier);
	}
	
	public BigDecimal getMultiplier() {
		return multiplier;
	}
}
