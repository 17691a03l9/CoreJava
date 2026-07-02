package day10_collections;
import java.util.*;
public class ArrayListDemo {
	public static void main(String[] args) {
		ArrayList<String> students = new ArrayList<>();
		System.out.println(students.size());
		students.add("Manoj");
		students.add("Venu");
		students.add("Sumanth");
		Collections.addAll(students, "Adhil","Rupes","Devi", "Nikhil", "Satya");
		students.remove(1);
		System.out.println(students.get(1));
		ArrayList<Integer> list = new ArrayList<>();
		System.out.println(list);
		list.add(10);
		list.add(20);
		list.add(30);
		System.out.println(list.get(2));
	}
}
