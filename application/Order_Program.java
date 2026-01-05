package application;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Scanner;

import entities.Client;
import entities.Order;
import entities.OrderItem;
import entities.Product;
import entities_enum.OrderStatus;


public class Order_Program {

	public static void main(String[] args) throws ParseException {
		// TODO Auto-generated method stub
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner (System.in);
		SimpleDateFormat sdf2 = new SimpleDateFormat ("dd/MM/yyyy");
				
		System.out.println("Enter client data");
		System.out.print("Name:");
		String clientName = sc.nextLine();
		System.out.print("Email: ");
		String clientEmail = sc.nextLine();
		System.out.print("Birth date (DD/MM/YYYY): ");
		Date clientBirth = sdf2.parse(sc.next());
		
		Client client = new Client(clientName,clientEmail,clientBirth);
		
		System.out.println("Enter order data: ");
		System.out.print("Status: ");
		OrderStatus status = OrderStatus.valueOf(sc.next());
		
		Order order = new Order(new Date(), status, client);
		
		System.out.print("How many items to this order? ");
		int n = sc.nextInt();

		
		for (int i = 1;i<=n;i++) {
			System.out.println("Enter #" + i +" item data:");
			System.out.print("Product name: ");
			sc.nextLine();
			String productName = sc.nextLine();
			System.out.print("Product price: ");
			Double productPrice = sc.nextDouble();
			Product product = new Product (productPrice, productName);
			
			System.out.print("Product quantity: ");
			Integer productQuantity = sc.nextInt();
			
			OrderItem orderItem = new OrderItem(productQuantity,productPrice, product);
			order.addItem(orderItem);
		}
		
			System.out.println();
			System.out.println("ORDER SUMMARY: ");
			System.out.print(order);
		
	sc.close();
			
	
		

}
}