package String;

public class DeadLock {
private class ClassA {
			synchronized void team1(ClassB classb) {
				System.out.println("thread class A");
				try {
					Thread.sleep(100);
				}
				catch(Exception e) {
					System.out.println(e);
				}
				classb.normal2();

			}

			synchronized void normal1() {
				System.out.println("normal 1");

			}

		}

		private class ClassB {
			synchronized void team2(ClassA classA) {
				System.out.println("thread class B");
				try {
					Thread.sleep(100);
				}
				catch(Exception e) {
					System.out.println(e);
				}
				classA.normal1();

			}

			synchronized void normal2() {
				System.out.println("normal 2");

			}

		}

		public static void main(String[] args) {

			// **TODO** Auto-generated method stub

			DeadLock Deadlock=new DeadLock();
			ClassA t1=Deadlock.new ClassA();
			ClassB t2=Deadlock.new ClassB();
			
			Thread thread1= new Thread(()->{
				t1.team1(t2); 
			});

			thread1.start();
			Thread thread2= new Thread(()->{
				t2.team2(t1);

			});
			thread2.start();

		}

	

}
