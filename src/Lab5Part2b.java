public class Lab5Part2b {
    public static void main(String[] args) {
        Lab5Part2 runnable1 = new Lab5Part2();
        Lab5Part2 runnable2 = new Lab5Part2();
       Lab5Part2 runnable3 = new Lab5Part2();
        Lab5Part2 runnable4 = new Lab5Part2();

        Thread thread1 = new Thread(runnable1);
        Thread thread2 = new Thread(runnable2);
        Thread thread3 = new Thread(runnable3);
        Thread thread4 = new Thread(runnable4);

        thread1.start();
        thread2.start();
        thread3.start();
        thread4.start();
    }
}

