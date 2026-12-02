
public class PencilPurchase {

	static int priceOfPencil=7;
	static int totalAmount=100;
	public static void main(String[] args) {
		purchase();
		balance();
		moneySpent();
	}
	public static int purchase() {
	 int PurchasePencil=totalAmount/priceOfPencil;
	 System.out.println("Pencils purchased:"+PurchasePencil);
	return PurchasePencil;
}
	public static int balance() {
    int balance=totalAmount% priceOfPencil;
    System.out.println("Balance:"+balance);
    return balance;
}
	public static int moneySpent() {
		 int PurchasePencil=totalAmount/priceOfPencil;
		int moneySpent=PurchasePencil*priceOfPencil;
	    System.out.println("Moneyspent:"+ moneySpent);
	    return moneySpent;
	}
}
