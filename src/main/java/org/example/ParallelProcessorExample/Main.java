package org.example.ParallelProcessorExample;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;

public class Main {
    public static void main(String[] args) {
        try {
            // 创建任务列表
            List<TaskParam> tasks = new ArrayList<>();
            tasks.add(new TaskParam("1", "数据A"));
            tasks.add(new TaskParam("2", "数据B"));
            tasks.add(new TaskParam("3", "数据C"));
            tasks.add(new TaskParam("4", "数据D"));

            // 创建并行处理器并执行任务
            ParallelCaller<TaskParam, TaskResult> processor = new ParallelCaller<TaskParam, TaskResult>() {
                @Override
                public TaskResult handle(TaskParam param) {
                    long startTime = System.currentTimeMillis();

                    // 模拟处理耗时操作
                    try {
                        Thread.sleep(1000); // 模拟1秒的处理时间
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }

                    String result = "处理完成: " + param.getData();
                    long processTime = System.currentTimeMillis() - startTime;

                    System.out.println("任务 " + param.getTaskId() + " 已完成 (线程: " + Thread.currentThread().getName() + ")");
                    return new TaskResult(param.getTaskId(), result, processTime);
                }
            };

            // 执行并行任务
            long totalStartTime = System.currentTimeMillis();
            List<TaskResult> results = processor.execute(tasks);
            long totalTime = System.currentTimeMillis() - totalStartTime;

            // 输出结果
            System.out.println("\n所有任务处理完成，总耗时: " + totalTime + "ms");
            for (TaskResult result : results) {
                System.out.println(result);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
