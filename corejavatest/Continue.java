package corejavatest;

public class Continue {

	    public static void main(String[] args) {
	    	// TODO Auto-generated method stub

	        System.out.println("Break Example:");

	        for (int i = 1; i <= 5; i++) {

	            if (i == 3) {
	                break;
	            }

	            System.out.println(i);
	        }

	        System.out.println("Continue Example:");

	        for (int i = 1; i <= 5; i++) {

	            if (i == 3) {
	                continue;
	            }

	            System.out.println(i);
	        }
	    }
	}