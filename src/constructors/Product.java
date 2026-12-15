package constructors;

public class Product {
	String model;
	String brand;
	double price;

	Product() {

	}

	public Product(String model, String brand, double price) {
		System.out.println("Parameterzied constructor called ");
		this.model = model;
		this.brand = brand;
		this.price = price;
	}
	public static void main(String[] args) {
		System.out.println("main method strated from product");
		Product p=new MobileTest();
		p.mobileInfo();

	}

	void mobileInfo() {
		System.out.println("Brand of the Mobile  : " + brand);
		System.out.println("Model of the Mobile  : " + model);
		System.out.println("Price of the Mobile  : " + price);
	}

}

///
class MobileTest extends Product {

	public MobileTest() {
		super();
		 //super("iPhone 18", "Apple", 80000.0);

	}

	public static void main(String[] args) {
		System.out.println("main method started from Mobile ");

		MobileTest m1 = new MobileTest();
		m1.mobileInfo();

		System.out.println("main method ended from Mobile ");
	}

	@Override
	void mobileInfo() {
		System.out.println("child");
		System.out.println("Brand of the Mobile  : " + brand);
		System.out.println("Model of the Mobile  : " + model);
		System.out.println("Price of the Mobile  : " + price);
	}

}



