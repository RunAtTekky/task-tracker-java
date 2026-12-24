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

  public Task(int taskId, String taskMsg, TaskStatus status) {
    this.taskId = taskId;
    this.taskMsg = taskMsg;
    this.status = status;
  }

  public static Task fromJson(String jsonTask) {
    if (
            !jsonTask.contains("taskId")
                    ||
                    !jsonTask.contains("taskMsg")
                    ||
                    !jsonTask.contains("status")
    ) {
      throw new RuntimeException("Wrong json");
    }

    int taskId = Integer.parseInt(getProperty(jsonTask, "taskId"));
    String taskMsg = getProperty(jsonTask, "taskMsg");
    TaskStatus status = TaskStatus.valueOf(getProperty(jsonTask, "status"));

    return new Task(taskId, taskMsg, status);
  }

  private static String getProperty(String jsonTask, String prop) {
    int idx = jsonTask.indexOf(prop);

    int endIdx = jsonTask.indexOf(",", idx);
    if (endIdx == -1) {
      endIdx = jsonTask.indexOf("}", idx);
    }
    return jsonTask.substring(idx + prop.length() + 2, endIdx).replace("\"", "");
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
    return "{\"taskId\":" + taskId + ",\"taskMsg\":\"" + taskMsg + "\",\"taskStatus\":\"" + status + "\"}";
  }
}
