class MyThreadExt extends Thread {
    @Override
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println("Thread Class -> step " + i);
        }
    }
}

class MyRunnableImpl implements Runnable {
    @Override
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println("Runnable Interface -> step " + i);
        }
    }
}

public class P11a1 {
    public static void main(String[] args) throws InterruptedException {
        MyThreadExt t1 = new MyThreadExt();
        Thread t2 = new Thread(new MyRunnableImpl());

        t1.start();
        t2.start();
        t1.join();
        t2.join();
    }
}
