package my.uum;

import java.util.Scanner;
import my.uum.SharedNumber;
import org.apache.commons.lang3.time.StopWatch;

class SharedNumber {
    private int number = 0;

    public synchronized void increment() {
        number++;
    }

    public synchronized void decrement() {
        number--;
    }

    public int getNumber() {
        return number;
    }
}

public class MyTime {

    public static void main(String[] args) {
        // Scanner to take input from user
        Scanner scanner = new Scanner(System.in);
        System.out.print("Please input x: ");
        int x = scanner.nextInt();

        // Shared number instance
        SharedNumber sharedNumber = new SharedNumber();

        // Creating instances of threads
        MyIncrement incrementThread = new MyIncrement(sharedNumber, x);
        MyDecrement decrementThread = new MyDecrement(sharedNumber, x);

        // Apache StopWatch to measure execution time
        StopWatch stopWatch = new StopWatch();
        stopWatch.start(); // Start stopwatch

        // Start both threads
        incrementThread.start();
        decrementThread.start();

        // Wait for both threads to finish
        try {
            incrementThread.join();
            decrementThread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Stop the stopwatch
        stopWatch.stop();

        // Output the results
        System.out.println("Total: " + sharedNumber.getNumber());
        System.out.println("Execution Time: " + stopWatch.getTime() + " milliseconds");

        scanner.close();
    }
}

