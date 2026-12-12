package corejavatest;

public class SecondLargest {

    public static void main(String[] args) {
    	// TODO Auto-generated method stub

        int arr[] = {10, 25, 5, 40, 30};

        int largest = arr[0];
        int secondLargest = Integer.MIN_VALUE;

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] > largest) {

                secondLargest = largest;
                largest = arr[i];
            }
            else if (arr[i] > secondLargest && arr[i] != largest) {

                secondLargest = arr[i];
            }
        }

        System.out.println("Second Largest Number: " + secondLargest);
    }
}
