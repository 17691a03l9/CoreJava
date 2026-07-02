package day01_basics;

public class Operators {
	
	public static void main(String[] args) {
	int a = 10;
	int b = 5;

	System.out.println(a + b); // 15
	System.out.println(a - b); // 5
	System.out.println(a * b); // 50
	System.out.println(a / b); // 2
	System.out.println(a % b); // 0
	int age = 25;

	if(age > 18 && age < 60){
	    System.out.println("Eligible");
	};
	
	if(age < 18 || age > 60){
	    System.out.println("Special Category");
	};
	int num = 10;

	if(num > 5){
	    System.out.println("Number is greater than 5");
	}
	}
}
