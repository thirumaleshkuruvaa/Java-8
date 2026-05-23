package com.functionalinterface;

public class ConsumerInterface {
	public static void main(String[] args) {
		

	LoanInfo loan =new LoanInfo(1 ,2000, 10);
	 java.util.function.Consumer<LoanInfo>emiValue =  (LoanInfo l)->{
		 //calculate emi value
		System.out.println("EMI Value for: " +l.getLoanamount() + "," +l.getIntrestRate()+"," + l.getLoanId());
		double finalEmiValue = 5000.00;
		System.out.println(finalEmiValue);
	 };
	 emiValue.accept(loan);
	}		 

}
