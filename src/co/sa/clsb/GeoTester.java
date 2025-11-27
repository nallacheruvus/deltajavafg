package co.sa.clsb;

import java.util.List;
import java.util.Scanner;

public class GeoTester {
	public static void drawShape(List<? extends Geometry> li) {
		int i=0;
		for(Geometry g:li) {
			g.draw(i);
			i++;
		}
		//Class Factory pattern iteration
	}
}
