package constructors;

public class Car {

	String brand;
	String model;
	int year;
	
	public Car(String brand, String model, int year) {
		this.brand=brand;
		this.model=model;
		this.year=year;
	}
	
	public Car(String brand,String model) {
          this(brand,model,2026);
		
	}
	public Car(String brand){
		this(brand,"unknown");
		System.out.println("on arg");
	}

public Car() {
	this("suzuki");
}
	public static void main(String[] args) {
        System.out.println("Main method started");
        Car c=new Car();
        c.carInfo();
        Car c1=new Car("suzuki","victorius");
        c1.carInfo();
        
        Car c2=new Car("suzuki","victorius",2026);
        c2.carInfo();
        
	}
	void carInfo() {
		System.out.println("brand of the car:"+brand);

		System.out.println("model of the car:"+model);

		System.out.println("year of the car:"+year);
		System.out.println("----------------------------");
	}

}
