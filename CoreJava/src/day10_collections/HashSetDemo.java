package day10_collections;
import java.util.*;
public class HashSetDemo {
	public static void main(String[] args) {
		Set<String> names = new HashSet<>();
		names.add("Subash");
		names.add("adhil");
		names.add("Subash");
		System.out.println(names);
		HashSet<Integer> numbers = new HashSet<>();

		numbers.add(10);
		numbers.add(20);
		numbers.add(30);

		System.out.println(numbers);
	}
}
