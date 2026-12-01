package scdlab07;

import java.io.FileWriter;
import java.io.IOException;

public class logDemo {

    public static void main(String[] args) {

        try {

            FileWriter file = new FileWriter("log.txt");

            file.write("Thread Started\n");
            file.write("Thread Waiting\n");
            file.write("Thread Working\n");
            file.write("Thread Finished\n");

            file.close();

            System.out.println("Log Saved Successfully");

            System.out.println("File Location: " +
                    new java.io.File("log.txt").getAbsolutePath());

        } catch (IOException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }
}