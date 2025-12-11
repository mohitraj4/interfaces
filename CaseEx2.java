package interfaces.ineuron;

import java.util.Scanner;

interface Payment{
	void pay();
	
}
class UpiPayment implements Payment
{
	public void pay() {
		System.out.println("paying through Upi");
	}
	
}
class NetBankingPayment implements Payment
{
	public void pay() {
		System.out.println("Paying through NetBanking");
	}
}
class Checkouts
{
	public void ProcessPayment(Payment payment) {
		payment.pay();
	}
	
}

public class CaseEx2 {
	public static void main(String[] args) {
		UpiPayment upi=new UpiPayment();
		
		NetBankingPayment netbanking=new NetBankingPayment();
		
		Checkouts check=new Checkouts();
		
		//check.ProcessPayment(netbanking); // METHOD 1
		
		// TAKE USER INPUT FOR PAYING BILLS
		System.out.println("1.pay using upiPayment");
		System.out.println("2.pay using netBanking");
		Scanner sc=new Scanner(System.in);
		int userInput=sc.nextInt();
		switch(userInput)
		{
		case 1: check.ProcessPayment(upi);
		break;
		
		case 2: check.ProcessPayment(netbanking);
		break;
		default:
	
		
		System.out.println("Invalid");
		break;
		
		
		}
	}

}
