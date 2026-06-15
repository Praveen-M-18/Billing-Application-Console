package billing;

import java.util.ArrayList;
import java.util.Scanner;

public class Customers {
	int cusCount=0;
	int id;
	String name;
	String phoneno;
	ArrayList<Customers> cusArr=new ArrayList<>();
	Customers() {
	
	}
	
	Customers(String Name,String phNo,int id){
		this.name=Name;
		this.phoneno=phNo;
		this.id=id;
	}

	void createcustomer(Scanner sc) {
		System.out.println("---Enter Details---");
		sc.nextLine();
		System.out.println("Enter Name:");
		String name=sc.nextLine();
		System.out.println("Enter Phone Number:");
		String phNo=sc.nextLine();
		Customers cus=new Customers(name,phNo,cusCount); 
		cusArr.add(cus);
		cusCount++;
		
	}
	
	void displaycustomer() {
		System.out.println("---Customer Details---");
		for(int i=0;i<cusArr.size();i++) {
			System.out.println("Customer id: "+cusArr.get(i).id);
			System.out.println("Customer Name: "+cusArr.get(i).name);
			System.out.println("Customer Phone Number: "+cusArr.get(i).phoneno);
			
		}
	}

}
