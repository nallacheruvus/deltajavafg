package co.sa.cls;

import java.util.Arrays;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class MnClsC {
	public static void main(String[] args) {
		var aa=IntStream.range(1, 11).map(i->i*i).sum();
		IntStream.rangeClosed(1,11).forEach(System.out::println);
		System.out.println("*".repeat(50));
		System.out.println(aa);
		System.out.println("*".repeat(50));
		int[] arra=IntStream.rangeClosed(1, 10).toArray();
		System.out.println(Arrays.toString(arra));
		Stream<Integer> strb=IntStream.rangeClosed(1, 10).boxed();
		System.out.println("*".repeat(50));
		strb.skip(5).forEach(System.out::println);
	}
}
