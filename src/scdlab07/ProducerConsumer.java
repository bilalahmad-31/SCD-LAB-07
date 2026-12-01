package scdlab07;


class Box {

    int item;
    boolean available = false;

    synchronized void produce(int value) {

        try {

            while (available) {
                wait();
            }

            item = value;

            System.out.println("Produced: " + item);

            available = true;

            notify();

        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }

    synchronized void consume() {

        try {

            while (!available) {
                wait();
            }

            System.out.println("Consumed: " + item);

            available = false;

            notify();

        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }
}

public class ProducerConsumer {

    public static void main(String[] args) {

        Box box = new Box();

        Thread producer = new Thread(() -> {

            for (int i = 1; i <= 5; i++) {
                box.produce(i);
            }

        });

        Thread consumer = new Thread(() -> {

            for (int i = 1; i <= 5; i++) {
                box.consume();
            }

        });

        producer.start();
        consumer.start();
    }
}