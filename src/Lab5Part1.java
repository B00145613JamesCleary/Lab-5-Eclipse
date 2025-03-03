public class Lab5Part1 extends Thread {
    private static final String[] letters = {"A", "B", "C", "D"};

    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            for (String letter : letters) {
                System.out.print(letter + " ");
            }
            System.out.println();
        }
    }
}
