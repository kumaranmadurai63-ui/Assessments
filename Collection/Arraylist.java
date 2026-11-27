package Collection;
import java.util.ArrayList;

public class Arraylist {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<String> names = new ArrayList<>();
		
		names.add("Gopi");
		names.add("Vishal");
		names.add("Kumaran");
		names.add("Priya");
		names.add("jana");
		System.out.println(names);
		for (int i=0;i<names.size();i++) {
			System.out.println(names.get(i));
		}
	}

}