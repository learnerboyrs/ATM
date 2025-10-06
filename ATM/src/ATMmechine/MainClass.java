package ATMmechine;

import java.util.Scanner;

public class MainClass {
public static void main(String[] args) {
	final int atmnumber = 12345;
	final int atmpin = 123;
	
	Scanner scan = new Scanner(System.in);
	ATMOperationInterface op = new ATMOperationImp();
	
	System.out.print("Enter the ATM number : ");
	int atmNumber = scan.nextInt();
	System.out.print("Enter the Atm pin : ");
	int atmPin = scan.nextInt();
	
	
	if((atmnumber == atmNumber) && (atmpin == atmPin)) {
	while(true) {
		System.out.println("==========================================");
		System.out.println("Welcome to the ATM");
		System.out.println("1.View the Available Balance\n2.Withdraw Amount\n3.Deposite\n4.View Ministatement\n5.Exit");
		System.out.println("==========================================");
		System.out.print("Enter the Option : ");
		int choose = scan.nextInt();
		switch(choose) {
		case 1:
			op.viewBalance();
			break;
			
		case 2:
			System.out.println("Enter amount to Withdraw");
			double withdrawAmount = scan.nextInt();
			op.withdrawAmount(withdrawAmount);
			break;
			
		case 3:
			System.out.print("Enter Amount to Deposite : ");
			double depositeAmount = scan.nextInt();
			op.depositeAmount(depositeAmount);
			break;
			
		case 4:
			op.viewMiniStatement();
			break;
			
		case 5:
			System.out.println("Thanks for using the ATM!");
			System.out.println("*****************************************");
			System.exit(0);
			
		break;
		
		default:
         System.out.println("Invalid option\nPlease enter correct option !!");	
		}
		
		}
		
	}
	else {
		System.out.println("Incorrect ATM number or ATM pin!");
		
		System.out.println("**************************************");
		System.exit(0);
	}
	scan.close();

}
}
