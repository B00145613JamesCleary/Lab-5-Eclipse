public class Lab5Part1b{
    public static void main(String[] args) {
        Lab5Part1 thread1 = new Lab5Part1();
        Lab5Part1 thread2 = new Lab5Part1();
       Lab5Part1 thread3 = new Lab5Part1();
      Lab5Part1 thread4 = new Lab5Part1();

        thread1.start();
        thread2.start();
        thread3.start();
        thread4.start();
    }
}
