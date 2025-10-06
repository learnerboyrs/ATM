package ATMmechine;

public class ATM {

		 private double balance;
		 private double depositeAmount;
		 private double withdrawAmount;
		 
		 // default constructor
		 public ATM() {
			 
		 }
		 
		 // getter and setter method
		 
		 public void setbalanceAmount(double balance) {
			 this.balance = balance;
		 }
		 
		 public double getBalanceAmount() {
			 return balance;
		 }
		 
		 public void setDepositeAmount(double deposite) {
			 this.depositeAmount = deposite;
		 }
		 
		 public double getDepositeAmount() {
			 return depositeAmount;
		 }
		 
		 public void setWithdrawAmount(double withdrawAmount) {
			 this.withdrawAmount = withdrawAmount;
		 }
		 
		 public double getWithdrawAmount() {
			 return withdrawAmount;
		 }
	}


