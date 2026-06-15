package billing;

import java.util.ArrayList;
import java.util.Scanner;

class Billing{
	int countBill = 0;
	
	int cusId,billId;
	float totalBillPrice;
	ProductList proObj;
	ArrayList<Billing> billArr = new ArrayList<>();
	public Billing() {
		
	}
	public Billing(int countBill2, int cusId2, ProductList cusPro, float totalcost) {
		this.billId=countBill2;
		this.cusId=cusId2;
		this.proObj=cusPro;
		this.totalBillPrice=totalcost;
	}
	
	
	
	class ProductList{
		int proId,qua;
		ArrayList<ProductList> proLi = new ArrayList<>();
		//li
		public ProductList() {
			
		}
		public ProductList(int proId2, int qua2) {
			this.proId=proId2;
			this.qua=qua2;
		}
	}
	
	

	

	void createBill(Scanner in,Products pro) {
		ProductList cusPro = new ProductList();
		float totalcost = 0;
		System.out.println("Enter the your Id: ");
		int cusId = in.nextInt();
		boolean shopping = true;
		in.nextLine();
		while(shopping) {
			
			pro.displayProducts();
			System.out.println("want to buy another(yes/no): ");
			String isYes = in.nextLine();
			if(isYes.equals("no") || isYes.equals("No") || isYes.equals("NO")) {
				shopping=false;
			}
			else {
				System.out.println("Enter the Product Id: ");
				int proId = in.nextInt();
				System.out.println("Enter the Product Quantity: ");
				int qua  = in.nextInt();
				ProductList li = new ProductList(proId,qua);
				cusPro.proLi.add(li);
				totalcost = totalcost+((pro.proArr.get(proId).proPrice)*qua);
			}
			in.nextLine();
			
		}
		System.out.println("Total Bill Cost: "+totalcost);
		Billing bill = new Billing(countBill,cusId,cusPro,totalcost);
		billArr.add(bill);
		countBill++;
		System.out.println("Bill Created Successfully");
		
	}
	
	void displayBill() {
		for(int i=0;i<billArr.size();i++) {
			System.out.println("Customer Id: "+billArr.get(i).billId);
			System.out.println("Customer Id: "+billArr.get(i).cusId);
			for(int j=0;j<billArr.get(i).proObj.proLi.size();j++) {
				System.out.println(proObj.proLi.get(j).proId);
				System.out.println(proObj.proLi.get(j).qua);
			}
		}
	}
}