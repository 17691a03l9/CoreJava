package day01_basics;
import java.util.Scanner;

public class Variables {
	public static void main(String[] args) {
	int age = 25;
	double salary = 50000.5;
	char grade = 'A';
	boolean isJavaFun = true;
//	String name = "Venu";
	Scanner sc = new Scanner(System.in);

    System.out.print("Enter your name: ");
    String name = sc.nextLine();

    System.out.println("Hello " + name);
	}
}
