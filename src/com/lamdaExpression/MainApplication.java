package com.lamdaExpression;

public class MainApplication {

    public static void main(String[] args) {
        // Creating object of MainApplication class
        MainApplication app = new MainApplication();

        // Calling checkBalance method
        app.checkBalance();
    }

    public void checkBalance() {
    	
    	Numbers eo = (n) ->{
    	boolean result =	n%2==0;
    	return result;
    	};

    	
        // ================= HDFC BANK =================
        // Lambda expression implementation for BankLoan FI
        // Parameters: principle, noOfMonths, roi
        BankLoan hdfc = (long principle, int noOfMonths, double roi) -> {

            // Printing input details
            System.out.println("calculatin emivalue of hdfc bank: Principle Amount :" + principle);
            System.out.println("calculatin emivalue of hdfc bank: noOfMonths :" + noOfMonths);
            System.out.println("calculatin emivalue of hdfc bank:  ROI :" + roi);

            // Returning EMI amount
            return 1890.00;
        };

        // Passing values to lambda expression by calling FI method
        double emiAmount = hdfc.getloanEmivalue(3000, 50, 6.7);

        // Printing returned EMI amount
        System.out.println(emiAmount);

        System.out.println("==========");

        // ================= ICICI BANK =================
        // Rule: In lambda, datatype can be removed if compiler can infer types
        // Arguments are mandatory
        BankLoan icic = (principle, noOfMonths, roi) -> {

            // Printing input details
            System.out.println("calculatin emivalue of hdfc bank: Principle Amount :" + principle);
            System.out.println("calculatin emivalue of hdfc bank: noOfMonths :" + noOfMonths);
            System.out.println("calculatin emivalue of hdfc bank:  ROI :" + roi);

            // Returning EMI amount
            return 18786.00;
        };
        
        // check evenorodd:
        boolean result =eo.check(2);
        System.out.println(result);

        // Calling FI method and passing values
        double emiAmount1 = icic.getloanEmivalue(3000, 50, 6.7);

        // Printing EMI result
        System.out.println(emiAmount1);
        
        
        //case: logic of implementation in oneline
        BankLoan axisLoan = (principle ,noOfMonths, roi) -> 5555.0;
       emiAmount=  axisLoan.getloanEmivalue(2000, 10, 2.1);
        System.out.println("Checking emi a value:" + emiAmount);
        
    }
}