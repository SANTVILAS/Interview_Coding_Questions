package module12_multithreading;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/*
//// How to run multiple thread in specific Order
public class Test04_Thread_Execute_In_Specific_Order {

    public static void main(String[] args) {

        Thread t1 = new Thread(() -> System.out.println("Thread 1 Executing"));
        Thread t2 = new Thread(() -> System.out.println("Thread 2 Executing"));
        Thread t3 = new Thread(() -> System.out.println("Thread 3 Executing"));

        try {
            t1.start();
            t1.join(); // Ensures t1 finishes before t2 starts

            t2.start();
            t2.join(); // Ensures t2 finishes before t3 starts

            t3.start();
            t3.join(); // Ensures t3 finishes completely
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt(); // Preserve interrupt status
            System.err.println("Thread execution interrupted: " + e.getMessage());
        }
    }
}
*/

//Method -2

public class ExecutorExample {
    public static void main(String[] args) {
        ExecutorService executor = Executors.newSingleThreadExecutor();

        executor.submit(() -> System.out.println("Task 1 is running"));
        executor.submit(() -> System.out.println("Task 2 is running"));
        executor.submit(() -> System.out.println("Task 3 is running"));

        executor.shutdown();
    }
}
