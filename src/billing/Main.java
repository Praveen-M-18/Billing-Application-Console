package billing;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		Customers cus = new Customers();
		Products pro = new Products();
		Billing bill=new Billing();
		while (true) {
			System.out.println("1) Create customer: \n2) Display customer: \n3) Create products: "
					+ "\n4) Display products: \n5) Create bill: \n6) display bill");
			System.out.println("Enter your choice: ");
			int choice = sc.nextInt();

			switch (choice) {
			case 1:
				cus.createcustomer(sc);
				break;
			case 2:
				cus.displaycustomer();
				break;
			case 3:
				pro.createProduct(sc);
				break;
			case 4:
				pro.displayProducts();
				break;
			case 5:
				bill.createBill(sc,pro);
				break;
			case 6:
				bill.displayBill();
			}

		}

	}

}
