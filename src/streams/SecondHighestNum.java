package streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class SecondHighestNum {

	public static void main(String[] args) {

		List<Integer> list = Arrays.asList(1, 35, 4, 20, 7, 3, 9, 15, 18, 20, 50, 35, 40, 50, 70, 90, 100);

		int secondhighest = list.stream().
				map(x -> x.intValue())
				.distinct().sorted(Comparator.reverseOrder()).skip(1)
				.findFirst().get();

		System.out.println("second highest number ::" + secondhighest);

		System.out.println("======================== print duplicates");

		Set<Integer> duplicates=list.stream().
				filter(x-> list.stream().filter(y->y.equals(x)).count()>1)
		          .collect(Collectors.toSet());
		System.out.println(duplicates);

 	
	
			 

		}

	}

