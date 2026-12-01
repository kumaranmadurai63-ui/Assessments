package synthread;

public class Product {

	   boolean available = false;
	     synchronized void consumer(String name) {

	        try {

	            System.out.println(name + " is waiting for product");

	            while (!available) {
	                wait();
	            }

	            System.out.println(name + " consumed the product");

	            available = false;

	            notify();

	        } catch (InterruptedException e) {
	            e.printStackTrace();
	        }
	    }
	    synchronized void producer() {

	        try {

	            for (int i = 1; i <= 3; i++) {

	               while (available) {
	                  wait();
	                }

	                System.out.println("Producer produced product " + i);

	                available = true;

	                if (i == 1) {
	                    notify();
	                    System.out.println("notify() called");
	                } else {
	                    notifyAll();
	                    System.out.println("notifyAll() called");
	                }

	                Thread.sleep(1000);
	            }

	        } catch (InterruptedException e) {
	            e.printStackTrace();
	        }
	    }


	    public static void main(String[] args) {

	        Product product = new Product();

	        Thread t1 = new Thread(() -> {
	            product.consumer("Consumer 1");
	        });

	        Thread t2 = new Thread(() -> {
	            product.consumer("Consumer 2");
	        });

	        Thread t3 = new Thread(() -> {
	            product.consumer("Consumer 3");
	        });

	        Thread t4 = new Thread(() -> {
	            product.producer();
	        });

	        t1.start();
	        t2.start();
	        t3.start();

	        try {
	            Thread.sleep(1000);
	        } catch (InterruptedException e) {
	            e.printStackTrace();
	        }

	        t4.start();
	    }
	}
