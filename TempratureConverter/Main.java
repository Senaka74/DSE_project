
import java.util.Scanner;
public class Main{
	public static void main(String[]args){
		
		
		
		String item ;
		double price;
		char currancy = '$';
		int quantity;
		double total;
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("What is the item you buying: ");
		item = scanner.nextLine();
		
		System.out.print("What is the price: ");
		price = scanner.nextDouble();
		
		System.out.print("What is the quantity you buying: ");
		quantity = scanner.nextInt();
		
		total = price*quantity;
		
		System.out.print("You are buying "+quantity+" "+item+" for each "+currancy+price+" and your total is: "+currancy+total);
		
	}
}



