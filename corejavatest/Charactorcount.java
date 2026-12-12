package corejavatest;


public class Charactorcount {

    public static void main(String[] args) {
    	// TODO Auto-generated method stub

        String str = "Java";

        int count = 0;

        for (char ch : str.toCharArray()) {

            count++;
        }

        System.out.println("Number of Characters: " + count);
    }
}