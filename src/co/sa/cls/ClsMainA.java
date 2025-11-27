package co.sa.cls;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import com.sa.mods.Cars;

/**
 * Main class for demonstrating various Java features including records,
 * streams, predicates, and functional interfaces with Cars objects.
 */
public class ClsMainA {

	/**
	 * Main method to run the demonstration of Cars list and stream operations.
	 * @param args command line arguments
	 * @author satish
	 */
	public static void main(String[] args) {
		List<Cars> liCars = retCars();
		System.out.println(Arrays.deepToString(liCars.toArray()));
		System.out.println("*".repeat(50));
		liCars.stream().forEach(System.out::println);
		//once a record is created it cannot be modified
	}

	/**
	 * Returns a list of Cars objects created from sample names and brands.
	 * @return List of Cars instances
	 * @author satish
	 */
	private static List<Cars> retCars() {
		String[] names= {"Punto","Empala","Octavio","Continental","Thar"};
		String[] brands= {"Fiat","Ambassador","Skoda","Lincoln","Jeep"};
		List<Cars> liCars=new ArrayList<Cars>();
		Cars c=null;
		for (int i = 0; i < brands.length; i++) {
			c=new Cars(names[i], brands[i]);
			liCars.add(c);
		}
		return liCars;
	}

	/**
	 * Tests the Cars record by creating an instance and printing its properties.
	 * @author satish
	 */
	private static void recTestera() {
		Cars c=new Cars("Octavio", "Skoda");
		System.out.println(c.name()+" "+c.brand());
		System.out.println(c.toString());
	}

	/**
	 * Demonstrates Predicate and Stream operations for filtering odd numbers
	 * and collecting even numbers into a list.
	 * @author satish
	 */
	private static void methA() {
		Predicate<Integer> preda=n->n%2==0;
		Stream.iterate(1, e->e+1).filter(preda.negate()).limit(30).forEach(System.out::println);
		List<Integer> lia=Stream.iterate(0,palak->palak+2).limit(100).collect(Collectors.toList());
		System.out.println(Arrays.toString(lia.toArray()) );
	}

	/**
	 * Demonstrates BiConsumer with a Map, printing key-value pairs.
	 * @author satish
	 */
	private static void biConsu() {
		Map<Integer, String> map=Map.of(1, "Physics", 2, "Numismatics", 3, "Linux", 4, "Lindows", 5, "Couplets");
		map.forEach(new BiConsumer<Integer, String>() {
			@Override
			public void accept(Integer t, String u) {
				System.out.println(t+" "+u);
			}
		});
		
//		map.forEach((a,b)->{
//			System.out.println(a+" "+b);
//		});
		System.out.println("*".repeat(50));
		Object[] arr=map.entrySet().toArray();
		Arrays.asList(arr).stream().forEach(System.out::println);
	}

	/**
	 * Demonstrates BiFunction for calculating the hypotenuse of a right triangle.
	 * @author satish
	 */
	private static void bifSamp() {
		BiFunction<Integer, Integer, Double> bifa=(a,b)->{
			return Math.hypot(a, b);
		};
		System.out.println(bifa.apply(1,2));
		System.out.println(Math.sqrt(5));
	}

}
