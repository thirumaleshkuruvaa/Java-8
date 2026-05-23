package com.lamdaExpression;

import com.functionalinterface.CalOperation;

public class Calculator {
	public static void main(String[] args) {
		
	// lambda expression implementation
	CalOperation operation = (int value1,int value2) ->{
		
	//logic
		System.out.println("Addition happening");
		int result=value1+value2;
		
		return result;
		
	};
	//how to excuete /call lamda expression
	int output = operation.add(10, 20);
	System.out.println( output);
	
	
	//2nd solution
	CalOperation operation2=(int value1,int value2) ->{
		//logic
		int result =value1-value2;
		System.out.println("Substraction happening");
		return result;
		
	};
	int output2 =operation2.add(50, 30);
System.out.println(output2);

//2nd solution
CalOperation operation3=(int value1,int value2) ->{
	//logic
	int result =value1*value2;
	System.out.println("Multiplication happening");
	return result;
	
};
int output3 =operation3.add(5, 3);
System.out.println(output3);


}
}
	
