package ATMmechine;

import java.util.HashMap;
import java.util.Map;

public class ATMOperationImp implements ATMOperationInterface {
	
     ATM atm = new ATM();
	Map<Double,String> ministatement = new HashMap<Double,String>();
	@Override
	public void viewBalance() {
		 System.out.println("Available Balance is : " + atm.getBalanceAmount());
		
	}

	@Override
	public void withdrawAmount(double withdrawAmount) {
		if(withdrawAmount%500==0) {
		if(withdrawAmount <= atm.getBalanceAmount()) {
			ministatement.put(withdrawAmount, "amount WithDrawn");
			System.out.println("Collect the cash " + withdrawAmount);
			atm.setbalanceAmount(atm.getBalanceAmount()-withdrawAmount);
			viewBalance();
		}
		else {
			System.out.println("Insufficient fund :(");
		}
		}
		else {
			System.out.println("only 500 note is Available");
		}
	}

	@Override
	public void depositeAmount(double depositeAmount) {
		ministatement.put(depositeAmount, "amount Deposite");
	  System.out.println(depositeAmount +" Deposited Successfully !!");
	  atm.setbalanceAmount(atm.getBalanceAmount()+depositeAmount);
	  viewBalance();
	}

	@Override
	public void viewMiniStatement() {
		for(Map.Entry<Double, String> m : ministatement.entrySet()) {
			System.out.println(m.getKey()+" "+m.getValue());
		}
		
	
		
	}
	

}
