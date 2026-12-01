package synthread;


public class Synthread {

    public void run() {

        for(int i = 0; i < 5; i++) {

          try {

             System.out.println("Order Processing: " + i);

             if(i == 2) {

                System.out.println("Thread is going to sleep");

                 Thread.sleep(2000);

                 System.out.println("Thread is running again");
                }

            } catch(InterruptedException e) {

                e.printStackTrace();
            }
        }

        System.out.println("Order Completed");
    }

    public static void main(String[] args) {

        Synthread syn_thread = new Synthread();

        Thread t1 = new Thread(() -> {
            syn_thread.run();
        });

   
        System.out.println("Thread State: " + t1.getState());
        t1.start();
        System.out.println("Thread started");

        try {
             Thread.sleep(500);
            System.out.println("Thread State: " + t1.getState());

            t1.join();

        } catch(InterruptedException e) {

            e.printStackTrace();
        }
        System.out.println("Thread State: " + t1.getState());
    }
}
