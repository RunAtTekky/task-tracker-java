package entity;

import java.time.Instant;

public class Task {
  private final int taskId;
  private String taskMsg;
  private TaskStatus status;
  private final Instant createdAt;
  private Instant updatedAt;

  public Task(int taskId, String taskMsg, TaskStatus status, Instant createdAt, Instant updatedAt) {
    this.taskId = taskId;
    this.taskMsg = taskMsg;
    this.status = status;
    this.createdAt = createdAt;
    this.updatedAt = updatedAt;
  }

  public static Task create(int taskId, String taskMsg) {
    return new Task(taskId, taskMsg, TaskStatus.NOT_STARTED, Instant.now(), Instant.now());
  }

  public int getTaskId() {
    return taskId;
  }

  public String getTaskMsg() {
    return taskMsg;
  }

  public void setTaskMsg(String taskMsg) {
    this.taskMsg = taskMsg;
    updatedAt = Instant.now();
  }

  public TaskStatus getStatus() {
    return status;
  }

  public void setStatus(TaskStatus status) {
    this.status = status;
    updatedAt = Instant.now();
  }

  public Instant getCreatedAt() {
    return createdAt;
  }

  public Instant getUpdatedAt() {
    return updatedAt;
  }

  @Override
  public String toString() {
    return String.format(
            "#%d \t[%s] \t%s",
            taskId, status, taskMsg
    );
  }
}
