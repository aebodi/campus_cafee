package campus_cafe.data;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import campus_cafe.model.*;

/*class Menu responsible for storing available Product instances and returning
them by index or code. Keep its internal collection private.
*/

public class Menu {
	private List<Product> products = new ArrayList<>();
	
	public Menu() {
		products.add(new Food("F01", "Sandwich", new BigDecimal("8.99")));
		products.add(new Food("F02", "Croissant", new BigDecimal("4.50")));
		products.add(new Beverage("B01", "Water", new BigDecimal("2.50")));
		products.add(new Beverage("B02", "Coffee", new BigDecimal("3.50")));
	}
	
	public Product getProductByIndex(int index) {
		if (index < 0 || index > products.size() - 1) {
			throw new IndexOutOfBoundsException("Invalid Menu Index");
		}
		return products.get(index);
	}
	
	public Product findById(String id) {
		for (Product p: products) {
			if(p.getId().equalsIgnoreCase(id)) return p;
		}
		return null;
	}
	
	public List<Product> getAllProducts(){
		return new ArrayList<Product>(products);
	}
}	
