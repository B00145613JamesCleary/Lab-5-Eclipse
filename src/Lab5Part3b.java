public class Lab5Part3b implements Runnable {
    private static final int[] numbers = {1, 2, 3, 4};
    private static Object lock = new Object();

    @Override
    public void run() {
        synchronized (lock) {
            for (int i = 0; i < 10; i++) {
                for (int number : numbers) {
                    System.out.println(number);
                }
            }
        }
    }
}
