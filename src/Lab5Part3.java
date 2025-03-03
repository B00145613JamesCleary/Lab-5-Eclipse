
public class Lab5Part3 extends Thread {
    private static final String[] letters = {"A", "B", "C", "D"};
    private static Object lock = new Object();

    @Override
    public void run() {
        synchronized (lock) {
            for (int i = 0; i < 10; i++) {
                for (String letter : letters) {
                    System.out.println(letter);
                }
            }
        }
    }
}
