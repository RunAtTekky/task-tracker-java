package entity;

import java.util.concurrent.atomic.AtomicInteger;

public class Task {
  private final int taskId;
  private String taskMsg;
  private TaskStatus status;

  AtomicInteger currentId = new AtomicInteger(1);

  public Task(String taskMsg) {
    this.taskId = currentId.getAndAdd(1);
    this.taskMsg = taskMsg;
    this.status = TaskStatus.NOT_STARTED;
  }

  public int getTaskId() {
    return taskId;
  }

  public void setTaskMsg(String taskMsg) {
    this.taskMsg = taskMsg;
  }

  public TaskStatus getStatus() {
    return status;
  }

  public void setStatus(TaskStatus status) {
    this.status = status;
  }

  @Override
  public String toString() {
    return "taskId: " + taskId + " taskMsg: " + taskMsg + " taskStatus: " + status;
  }
}
