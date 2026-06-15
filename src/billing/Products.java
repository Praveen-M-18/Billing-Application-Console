package billing;

import java.util.ArrayList;
import java.util.Scanner;

public class Products {
	int count=0;
	
	int prodId;
	String proName;
	float proPrice;
	int proQuantity;
	ArrayList<Products> proArr=new ArrayList<>();
	
	Products(){
		
	}
	
	public Products(int id, String name, int quantity, float cost) {
		this.prodId=id;
		this.proName=name;
		this.proQuantity=quantity;
		this.proPrice=cost;
	}

	void createProduct(Scanner sc) {
		sc.nextLine();
		System.out.println("Enter product Name: ");
		String name=sc.nextLine();
		System.out.println("Enter product quantity: ");
		int quantity=sc.nextInt();
		System.out.println("Enter product price: ");
		float cost=sc.nextFloat();
		Products pro=new Products(count,name,quantity,cost);
		proArr.add(pro);
		System.out.println("Added Successfully");
		count++;
	}
	
	void displayProducts() {
		for(int i=0;i<proArr.size();i++) {
		System.out.println("Product Id: "+proArr.get(i).prodId);
		System.out.println("Product Name: "+proArr.get(i).proName);
		System.out.println("Product Quantity: "+proArr.get(i).proQuantity);
		System.out.println("Product price: "+proArr.get(i).proPrice);
		}
	}

}
