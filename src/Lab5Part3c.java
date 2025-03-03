public class Lab5Part3c {
    public static void main(String[] args) {

        Lab5Part3 thread1 = new Lab5Part3();
        Lab5Part3 thread2 = new Lab5Part3();
        thread1.start();
        thread2.start();
        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("----------");


        Lab5Part3b runnable1 = new  Lab5Part3b();
         Lab5Part3b runnable2 = new  Lab5Part3b();
        Thread thread3 = new Thread(runnable1);
        Thread thread4 = new Thread(runnable2);
        thread3.start();
        thread4.start();
        try {
            thread3.join();
            thread4.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}