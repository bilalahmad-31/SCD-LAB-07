package scdlab07;



import java.util.concurrent.locks.ReentrantLock;

public class LockDemo {

    static ReentrantLock lock = new ReentrantLock();

    public static void main(String[] args) {

        lock.lock();

        try {

            System.out.println("Lock Acquired");
            System.out.println("Thread is Working");

        } finally {

            lock.unlock();

            System.out.println("Lock Released");
        }
    }
}