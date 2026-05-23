package com.functionalinterface;

public class LoanInfo {

	private int loanId;
	private double loanamount;
	private double intrestRate;
	public int getLoanId() {
		return loanId;
	}
	public void setLoanId(int loanId) {
		this.loanId = loanId;
	}
	public double getLoanamount() {
		return loanamount;
	}
	public void setLoanamount(double loanamount) {
		this.loanamount = loanamount;
	}
	public double getIntrestRate() {
		return intrestRate;
	}
	public void setIntrestRate(double intrestRate) {
		this.intrestRate = intrestRate;
	}
	public LoanInfo(int loanId, double loanamount, double intrestRate) {
	
		this.loanId = loanId;
		this.loanamount = loanamount;
		this.intrestRate = intrestRate;
	}
}
