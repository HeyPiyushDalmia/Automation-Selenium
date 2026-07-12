package SeleniumIntroduction;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.testng.Assert;

public class Streams1 {

	// Count the numbers of names starting with Alphabet A in lisy
	public static void regular() {
		ArrayList<String> names = new ArrayList<String>();
		names.add("Abhisheek");
		names.add("Prerna");
		names.add("Sarvagya");
		names.add("Aditya");
		names.add("Deepak");
		names.add("Shikha");
		int count = 0;
		for (int i = 0; i < names.size(); i++) {
			String actual = names.get(i);
			if (actual.startsWith("A")) {
				count++;
			}

		}
		System.out.print("Total numbers of names start with Alaphabet A: " + count);
	}

	public static void streamFilter() {
		ArrayList<String> names = new ArrayList<String>();
		names.add("Abhisheek");
		names.add("Prerna");
		names.add("Sarvagya");
		names.add("Aditya");
		names.add("Deepak");
		names.add("Shikha");

		// there is no life for intermediate operations if there is no terminal
		// operation
		// terminal operation will execute only if intermediate operation (filter)
		// returns true
		// We can create stream
		// how to use filter in Stream API
		Long c = names.stream().filter(s -> s.startsWith("A")).count();
		System.out.println("Total numbers of names starts with Alphabet A using Streams : " + c);

		long d = Stream.of("Abhisheek", "Prerna", "Sarvagya", "Aditya", "Deepak", "Shikha")
				.filter(s -> s.startsWith("A")).count();

		System.out.println("Total numbers of names starts with Alphabet A using Streams API : " + d);

		// print all the names in the list

		names.stream().forEach(s -> System.out.println(s));

		names.stream().filter(s -> s.length() > 6).forEach(s -> System.out.println(s));
		System.out.println(names.stream().filter(s -> s.length() > 6).findFirst());
		names.stream().filter(s -> s.length() > 6).limit(1).forEach(s -> System.out.println(s));

	}

	public static void streamMap() {

		ArrayList<String> names = new ArrayList<String>();
		names.add("Abhisheek");
		names.add("Prerna");
		names.add("Sarvagya");
		names.add("Aditya");
		names.add("Deepak");
		names.add("Shikha");

		// Print all the names end with alphabet a in uppercase
		Stream.of("Aditya", "Prerna", "Sarvagya", "Abhisheek", "Deepak", "Shikha").filter(s -> s.endsWith("a"))
				.map(s -> s.toUpperCase()).forEach(s -> System.out.println(s));

		// print all the names starts with a in uppercase and in sorted order

		List<String> names1 = Arrays.asList("Aditya", "Prerna", "Sarvagya", "Abhisheek", "Deepak", "Shikha");
		names1.stream().filter(s -> s.startsWith("A")).sorted().map(s -> s.toUpperCase())
				.forEach(s -> System.out.println(s));

		// merge 2 list in one stream
		Stream<String> newStream = Stream.concat(names.stream(), names1.stream());
//		newStream.sorted().forEach(s->System.out.println(s));
		boolean flag = newStream.anyMatch(s -> s.equalsIgnoreCase("Deepak"));
		Assert.assertTrue(flag);
	}
	
	public static void streamCollect()
	{
		List<String> names = Stream.of("Aditya", "Prerna", "Sarvagya", "Abhisheek", "Deepak", "Shikha").filter(s -> s.endsWith("a"))
		.map(s -> s.toUpperCase()).collect(Collectors.toList());
		System.out.println(names.get(0));
		
		// print the unique values present in the array after converting them in List
		List<Integer> values = Arrays.asList(1,2,7,4,8,1,2,3,5,6,7,8,9);
		values.stream().distinct().forEach(s->System.out.println(s));
		List<Integer> li = values.stream().distinct().sorted().collect(Collectors.toList());
		System.out.println("Values at 3rd place : "+li.get(2));
		
		
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		regular();
//		streamFilter();
//		streamMap();
		streamCollect();
	}

}
