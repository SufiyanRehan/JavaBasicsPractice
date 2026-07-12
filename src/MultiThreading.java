class MyThread extends Thread{
    public void start(){
        super.start();
        System.out.println("Start method");
    }

    public void run(){
        System.out.println("Run Method");
//        for(int i=0;i<=10;i++)
//        {
//            System.out.println("Child Thread");
//        }
    }
}
    class MyRunnable implements Runnable{
    public void run(){
        for(int j=0;j<5;j++) {
            System.out.println("Run method");
        }
        }
    }



public class MultiThreading {
    public static void main(String[] args) {
//        MyThread myThread= new  MyThread();
//        myThread.start();
//        System.out.println("Main Method");
        MyRunnable myRunnable= new MyRunnable();
        Thread t= new Thread(myRunnable);
        t.start();
//        myThread.run();
//        for (int i=0;i<5;i++){
//            System.out.println("Main Thread");
//        }
    }
}
