package constructors;

public class Book {
    String title;
    double price;
    Book(String title,double price){
    	  this.title=title;
    	  this.price=price;
    }
    
	public static void main(String[] args) {
    	Book b=new Book("Ignited minds",500.00);
    	b.display();
	}
	void display() {
		System.out.println(title);
		System.out.println(price);
	}

}
