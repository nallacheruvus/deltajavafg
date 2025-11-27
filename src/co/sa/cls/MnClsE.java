package co.sa.cls;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import com.sa.mods.Product;

public class MnClsE {
	public static void main(String[] args) {
		List<Integer> liInte=List.of(21, 22, 23,24,25,26,27,29,28,30);
		Stream<Integer> stra=liInte.parallelStream();
//		Stream<Integer> stra=liInte.stream();
		stra.forEach(System.out::println);
	}

	private static void methA() {
		DbClass cls=new DbClass();
		List<Product> lip=cls.retProds();
		lip.stream().forEach(System.out::println);
		lip.parallelStream().forEach(System.out::println);//specifically used to 
		//improve the iteration with the help of
		//underlying hardware
		System.out.println("*".repeat(50));
		List<Integer> lipa= lip.parallelStream().map(n->n.id()).collect(Collectors.toList());
		System.out.println(lipa);
		System.out.println("*".repeat(50));
		List<String> lipb=lip.parallelStream().map(n->n.name()).collect(Collectors.toList());
		System.out.println(lipb);
		System.out.println("*".repeat(50));
		lip.parallelStream().iterator().forEachRemaining(System.out::println);
		System.out.println("*".repeat(50));
		lip.parallelStream().forEachOrdered(n->System.out.println(n));
	}
}
