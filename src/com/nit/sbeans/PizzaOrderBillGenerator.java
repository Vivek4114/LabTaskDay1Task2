package com.nit.sbeans;

public class PizzaOrderBillGenerator {
	int quantity;
	double pricePerPizza;
	 
	public void setQuantity(int quantity) {
		System.out.println("PizzaOrderBillGenerator.setQuantity()");
		this.quantity = quantity;
	}
	 
	public void setPricePerPizza(double pricePerPizza) {
		System.out.println("PizzaOrderBillGenerator.setPricePerPizza()");
		this.pricePerPizza = pricePerPizza;
	}
	
	
	
	public double generateBill()
	{	
		return quantity * pricePerPizza;
	}

	

}
