package org.example.ParallelProcessorExample;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public abstract class ParallelCaller<Param, Result> {
//    线程池
    private ExecutorService executor = Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors());

//    抽象方法：处理单个子任务
    public abstract Result handle(Param param);

//    执行并行方法
    public List<Result> execute(List<Param> params) throws InterruptedException, ExecutionException {
        List<Future<Result>> futures = new ArrayList<>();
//        提交任务到线程池
        for (Param param : params){
            futures.add(executor.submit(() -> handle(param)));
        }

//        收集结果
        List<Result> results = new ArrayList<>();
        for (Future<Result> future : futures) {
            results.add(future.get());   // 等待任务完成并获取结果
        }
        executor.shutdown();
        return results;
    }
}
