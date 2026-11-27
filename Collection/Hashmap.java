package Collection;
import java.util.HashMap;
import java.util.Map;

public class Hashmap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		HashMap<Integer,String> employees = new HashMap<>();
		employees.put(101,"Anupriya");
		employees.put(102, "kumaran");
		employees.put(103, "pragu");
		employees.put(104, "vishal");
		employees.put(105, "priya");
		System.out.println("Employee Details:");

        for (Map.Entry<Integer, String> entry : employees.entrySet()) {

            System.out.println("Employee ID: " + entry.getKey());
            System.out.println("Employee Name: " + entry.getValue());
        }
    }
}
