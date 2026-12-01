package scdlab07;


public class ThreadDemo {

    public static void main(String[] args) {

        MyThread T1 = new MyThread("Calculation Thread");
        MyThread T2 = new MyThread("Logging Thread");

        T1.start();
        T2.start();

        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        T1.stopThread();
        T2.stopThread();

        try {
            T1.join();
            T2.join();
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("Main Thread Finished");
    }
}

class MyThread extends Thread {

    volatile boolean running = true;

    MyThread(String name) {
        super(name);
    }

    public void run() {

        int i = 1;

        while (running) {

            if (getName().equals("Calculation Thread")) {
                System.out.println("Calculation: " + (i * 10));
            } else {
                System.out.println("Logging: Task " + i);
            }

            i++;

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }

        System.out.println(getName() + " Stopped");
    }

    public void stopThread() {
        running = false;
    }
}