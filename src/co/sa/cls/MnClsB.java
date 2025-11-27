package co.sa.cls;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javax.print.event.PrintServiceAttributeListener;

import com.sa.mods.Product;

public class MnClsB {
	public static void main(String[] args) {
		DbClass cls=new DbClass();
		List<Product> lip=cls.retProds();
		Float totPrice=lip.stream().map(n->n.price())
				.reduce(0.0f, (s,p)->s+p);
		System.out.println(totPrice);
		System.out.println("*".repeat(50));
		Float totPricea=lip.stream().map(n->n.price())
				.reduce(0.0f, Float::sum);
		System.out.println(totPricea);
		System.out.println("*".repeat(50));
		var totPriceb=lip.stream().collect(Collectors.summarizingDouble(p->p.price()));
		System.out.println(totPriceb.getSum());
		//select max(price) as a from product
		var summa=lip.stream().collect(Collectors.summarizingDouble(p->p.price()));
		System.out.println("max of the price column "+summa.getMax());
		System.out.println("min of the price column "+summa.getMin());
		//select avg(price) as a from product
		System.out.println("avg of the price column "+summa.getAverage());
		System.out.println("*".repeat(50));
		Map<Integer, String> myMap=lip.stream().collect(Collectors.toMap(p->p.id(), p->p.name()));
		//only when using iterator use this 
		myMap.entrySet().iterator().forEachRemaining((a)->{
			System.out.println(a.getKey()+" "+a.getValue());
		});
		System.out.println("*".repeat(50));
		System.out.println(lip.stream().collect(Collectors.toSet()));//mutable
		System.out.println(lip.stream().collect(Collectors.toUnmodifiableSet()));//immutable
		System.out.println("*".repeat(50));
		List<Product> lipab=cls.retProdsa();
//		System.out.println(Arrays.deepToString(lipab.toArray()));
		lipab.stream().forEach(System.out::println);
		
		
	}
}
