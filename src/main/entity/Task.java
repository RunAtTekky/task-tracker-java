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

  public static Task fromJson(String jsonTask) {
    if (
            !jsonTask.contains("taskId")
                    ||
                    !jsonTask.contains("taskMsg")
                    ||
                    !jsonTask.contains("status")
                    ||
                    !jsonTask.contains("createdAt")
                    ||
                    !jsonTask.contains("updatedAt")
    ) {
      throw new RuntimeException("Wrong json: " + jsonTask);
    }

    int taskId = Integer.parseInt(getProperty(jsonTask, "taskId"));
    String taskMsg = getProperty(jsonTask, "taskMsg");
    TaskStatus status = TaskStatus.valueOf(getProperty(jsonTask, "status"));
    Instant createdAt = Instant.parse(getProperty(jsonTask, "createdAt"));
    Instant updatedAt = Instant.parse(getProperty(jsonTask, "updatedAt"));

    return new Task(taskId, taskMsg, status, createdAt, updatedAt);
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
    updatedAt = Instant.now();
  }

  public TaskStatus getStatus() {
    return status;
  }

  public void setStatus(TaskStatus status) {
    this.status = status;
    updatedAt = Instant.now();
  }

  @Override
  public String toString() {
    return String.format(
            "{" +
              "\"taskId\":%d," +
              "\"taskMsg\":\"%s\"," +
              "\"status\":\"%s\"," +
              "\"createdAt\":\"%s\"," +
              "\"updatedAt\":\"%s\"" +
            "}",
            taskId, taskMsg, status, createdAt, updatedAt
    );
  }
}
