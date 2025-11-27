package co.sa.cls;

import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Collectors;

import com.sa.mods.RegAddView;
import com.sa.mods.Register;

public class ClsDbTester {

	public static void main(String[] args) {
		DbClass cls=new DbClass();
		List<RegAddView> v=cls.retAddView();
		v.stream().forEach(n->{
			System.out.println(n);
		});
	}

	private static void methParStr() {
		DbClass cls=new DbClass();
		List<Register> lr=cls.retRegs();
		lr.parallelStream().forEach(new Consumer<Register>() {
			@Override
			public void accept(Register t) {
				System.out.println(t.id()+" "+t.name()+" "+t.email()+" "+t.mobile());
			}
		});
		System.out.println("*".repeat(50));
		lr.parallelStream().filter(n->n.id()>5).forEach(System.out::println);
		System.out.println("*".repeat(50));
		List<String> li= lr.parallelStream().map(n->n.name()).collect(Collectors.toList());
		System.out.println(li);
	}

}
