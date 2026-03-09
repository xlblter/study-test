package org.example.ParallelProcessorExample;

public class TaskResult {
    private String taskId;
    private String result;
    private long processTime;

    public TaskResult(String taskId, String result, long processTime) {
        this.taskId = taskId;
        this.result = result;
        this.processTime = processTime;
    }

    @Override
    public String toString() {
        return "Task " + taskId + " 结果: " + result + " (处理时间: " + processTime + "ms)";
    }
}
