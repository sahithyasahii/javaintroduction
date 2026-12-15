package constructors;

class Animal{
	int age=2;
	String breed="Retriver";
	public static void main(String[] args) {
		System.out.println("Animal");
	}
}

public class Dog extends Animal {
	int age=2;
	String breed="unknown";
	/*Dog(){
		System.out.println("No-arg constructor");
		int age;
		String breed;
	}*/

	public static void main(String[] args) {
          Dog d=new Dog();
          System.out.println("Dog");
          d.display();
         
	}
	
	void display() {
		System.out.println("constructor");
		System.out.println("Age is:"+age);
		System.out.println("Breed is :"+breed);
		System.out.println("Age is:"+super.age);
		System.out.println("Breed is :"+super.breed);
		System.out.println("Age is:"+this.age);
		System.out.println("Breed is :"+this.breed);
		
	}

}
