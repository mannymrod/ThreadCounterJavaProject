package application;

public class ThreadCounterApp {

    public static void main(String[] args) {
        System.out.println("== Starting Java Thread Counter ==");

        // Thread to count up from 1 to 20
        Thread countUpThread = new Thread(() -> {
            for (int i = 1; i <= 20; i++) {
                System.out.println("[Thread 1] Counting Up: " + i);
                try {
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });

        // Thread to count down from 20 to 0
        Thread countDownThread = new Thread(() -> {
            for (int i = 20; i >= 0; i--) {
                System.out.println("[Thread 2] Counting Down: " + i);
                try {
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });

        // Start the count-up thread
        countUpThread.start();
        try {
            countUpThread.join();  // Wait for count-up to finish
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // Start the count-down thread
        countDownThread.start();
        try {
            countDownThread.join(); // Wait for count-down to finish
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("== Both Threads Completed ==");
    }
}

