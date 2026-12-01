package synthread;

public class ExamResult {

    boolean result = false;

    synchronized void student(String name) {

        System.out.println(name + " is waiting for result");

        try {

            while (!result) {
                wait();
            }

            System.out.println(name + " received the result");
            System.out.println(name + " Exam Result: PASS");

        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    synchronized void teacher() {

        System.out.println("Teacher is preparing results...");

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        result = true;

        System.out.println("Teacher published the result");

        notifyAll();
    }


    public static void main(String[] args) {

        ExamResult exam_result = new ExamResult();

        Thread t1 = new Thread(() -> {
            exam_result.student("Student 1");
        });

        Thread t2 = new Thread(() -> {
            exam_result.student("Student 2");
        });

        Thread t3 = new Thread(() -> {
            exam_result.student("Student 3");
        });

        Thread t4 = new Thread(() -> {
            exam_result.teacher();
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
