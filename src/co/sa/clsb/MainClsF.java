package co.sa.clsb;

import java.util.Calendar;
import java.util.List;

public class MainClsF {
	public static void main(String[] args) {
		List<GeoRect> lir=List.of(new GeoRect(), new GeoRect(),new GeoRect(),new GeoRect(),new GeoRect());
		List<GeoCircle> lic=List.of(new GeoCircle(), new GeoCircle(),new GeoCircle(),new GeoCircle());
		GeoTester.drawShape(lic);
	}//core i5
}
