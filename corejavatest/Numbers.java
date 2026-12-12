package corejavatest;


public class Numbers {

    public static void main(String[] args) {
    	// TODO Auto-generated method stub

        int firstNumber = 10;
        int secondNumber = 20;

        int temp = firstNumber;
        firstNumber = secondNumber;
        secondNumber = temp;

        System.out.println("First Number: " + firstNumber);
        System.out.println("Second Number: " + secondNumber);
    }
}
