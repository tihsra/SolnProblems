package Composite;

import java.util.List;
import java.util.ArrayList;

public class ProductBundle implements CartItem{
	
	private List<CartItem> bundle;
	
	ProductBundle(){
		this.bundle = new ArrayList<>();
	}
	
	public void add(CartItem item) {   
		bundle.add(item);
	}

	@Override
	public int calculatePrice() {
		int ans = 0;
		for(CartItem e : bundle) {
			ans+=e.calculatePrice();
		}
		return ans;
	}
	
	
}
