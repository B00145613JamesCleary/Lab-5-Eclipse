public class Lab5Part2 implements Runnable {
    private static final int[] numbers = {1, 2, 3, 4};

    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            for (int number : numbers) {
                System.out.println(number);
            }
        }
    }
}