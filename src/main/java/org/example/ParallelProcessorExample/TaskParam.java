package org.example.ParallelProcessorExample;

// 任务参数类
public class TaskParam {
    private String taskId;
    private String data;
    public TaskParam(String taskId, String data) {
        this.taskId = taskId;
        this.data = data;
    }
    public String getTaskId() {
        return taskId;
    }
    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }
    public String getData() {
        return data;
    }
    public void setData(String data) {
        this.data = data;
    }
    @Override
    public String toString() {
        return "TaskParam{" +
                "taskId='" + taskId + '\'' +
                ", data='" + data + '\'' +
                '}';
    }
}
