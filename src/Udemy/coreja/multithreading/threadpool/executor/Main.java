package Udemy.coreja.multithreading.threadpool.executor;

/*use case:
    task1, 2, 3, 4
    Queue Size 2 ---0 1
    Thread Pool
            Min size = 2
            Max size =4*/


import java.util.concurrent.*;

public class Main {
    public static void main(String[] args) {

        ThreadPoolExecutor executor = new ThreadPoolExecutor(2, 4, 5, TimeUnit.MINUTES,
                new ArrayBlockingQueue<>(2), new CustomThreadFactory(), new CustomRejectHandler());

        for (int i = 1; i<= 4; i++) {
            executor.submit(() -> {
                try {

                } catch (Exception e) {
                    // handle exception here
                }
                System.out.println("task processed by : " + Thread.currentThread().getName());

            });
        }
        executor.shutdown();

    }
}
// CustomThreadFactory yacha jaggi bedefault  pn thewta yette---------------Executors.defaultThreadFactory()
class CustomThreadFactory implements ThreadFactory{

    @Override
    public Thread newThread(Runnable r) {
        Thread th = new Thread(r);
        th.setPriority(Thread.NORM_PRIORITY);
        th.setDaemon(false);
        return th;



    }
}

// // CustomThreadFactory yacha jaggi bedefault  pn thewta yette -----new ThreadPoolExecutor.DiscardOldestPolicy() asa

class CustomRejectHandler implements RejectedExecutionHandler{

    @Override
    public void rejectedExecution(Runnable r, ThreadPoolExecutor executor) {

        System.out.println("task Rejected : " + r.toString());

    }
}




