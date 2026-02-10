package MethodOverloading;

class Payment{
	void pay(int amount) {
		System.out.println("Paying Cash: " + amount);
	}
	
	void pay(int amount, String CardType) {
		System.out.println("Paying " + amount + " using " + CardType);
	}
	
	void pay(double amount) {
		System.out.println("Paying online: " + amount);
	}
}

public class DemoMethodOver {

	public static void main(String[] args) {
		Payment p = new Payment();
		p.pay(100);
		p.pay(2500, "Credit Card");
		p.pay(1999.99);

	}

}
