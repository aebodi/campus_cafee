package campus_cafe.model;
import java.math.BigDecimal;
import java.math.RoundingMode;

/* 
 * final class LineItem with private Product and quantity fields, validated
setters, and a computed lineTotal()method.
 */

public class LineItem {
		private final Product product;
		private int quantity;
		
		public LineItem(Product product, int quantity) {
			if (product == null || product.toString().trim().isEmpty()) {
				throw new IllegalArgumentException("product required");
			}
			if (quantity <= 0 ) {
				throw new IllegalArgumentException("quantity must be > 0");
			} 
			this.product = product;
			this.quantity = quantity;
		}
		
		public Product getProduct() {
			return product;
		}
		
		public int getQuantity() {
			return quantity;
		}
		
		public void setQuantity(int quantity) {
			if (quantity <= 0 ) {
				throw new IllegalArgumentException("quantity must be > 0");
			} 
			 this.quantity = quantity;
		}
		 
		public BigDecimal lineTotal() {
			BigDecimal total = product.price().multiply(BigDecimal.valueOf(quantity));
			return total.setScale(2, RoundingMode.HALF_UP);
		}
	
		@Override
		public String toString() {
			return String.format("%d x %s @ %s = %s",
	                quantity,
	                product.getDisplayName(),
	                product.price().setScale(2, RoundingMode.HALF_UP),
	                lineTotal());
		}
}
