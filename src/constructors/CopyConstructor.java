package constructors;

public class CopyConstructor {
    String productName;
    int price;
    String category;
	
   public CopyConstructor( String productName,int price){
    	      this.productName=productName;
    	      this.price=price;
    }
   CopyConstructor( CopyConstructor c2,String category){
	   this.productName=c2.productName;
	      this.price=c2.price;
	      this.category=category;
   }
   
	public static void main(String[] args) {
		CopyConstructor c=new CopyConstructor("Book",50);
	     c.display();
	     CopyConstructor c3=new CopyConstructor(c,"Study");
	     c3.display();
		
	}
	void display() {
		System.out.println("Name of the product:" +productName);
		System.out.println("price of the product:"+price);
		System.out.println("Category of the product:"+category);
		
	}

}
