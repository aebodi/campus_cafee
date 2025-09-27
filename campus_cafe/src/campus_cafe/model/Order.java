package campus_cafe.model;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
/*
 * class Order that holds a List<LineItem>, computes subtotal(), tax(),
and total(). Keep the list private and expose safe methods
(e.g., addItem(Product p, int qty))
 */

public class Order {
	private final List<LineItem> items = new ArrayList<>();
	private final BigDecimal taxRate = new BigDecimal("0.08");
	
	public void addItem(Product product, int quantity) {
		if (product == null || product.toString().trim().isEmpty()) {
			throw new IllegalArgumentException("Error adding item, product can't be empty");
		}
		
		if (quantity <= 0) {
			throw new IllegalArgumentException("Error adding item, quantity must be > 0");
		}
		
		items.add(new LineItem(product, quantity));
	}
	
	public BigDecimal subTotal() {
		BigDecimal subTotal = new BigDecimal("0.0");
		for (LineItem li : items) {
			subTotal = subTotal.add(li.lineTotal());
		}
		return subTotal;
	}
	
	public BigDecimal tax() {
		BigDecimal tax = BigDecimal.ZERO;
		tax = subTotal().multiply(taxRate).setScale(2, RoundingMode.HALF_UP);
		return tax;
	}
	
    public List<LineItem> getItems() {
        return new ArrayList<>(items); // defensive copy
    }
    
	public BigDecimal total() {
		BigDecimal total = subTotal().add(tax()).setScale(2, RoundingMode.HALF_UP);
		return total;
	}	
}
