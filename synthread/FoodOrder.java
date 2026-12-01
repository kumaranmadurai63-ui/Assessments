package synthread;

public class FoodOrder {

    boolean foodReady = false;

    synchronized void customer() {

        System.out.println("Customer: Waiting for food...");

        while (!foodReady) {
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println("Customer: Food received!");
    }

    synchronized void chef() {

        System.out.println("Chef: Preparing food...");

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        foodReady = true;

        System.out.println("Chef: Food is ready!");

        notify();

    }



    public static void main(String[] args) {

        FoodOrder food_order = new FoodOrder();

        Thread t1 = new Thread(() -> {
            food_order.customer();
        });

        Thread t2 = new Thread(() -> {
            food_order.chef();
        });

        t1.start();
        t2.start();
    }
}
