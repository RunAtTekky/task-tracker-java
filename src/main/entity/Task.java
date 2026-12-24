package entity;

public class Task {
  private int taskId;
  private String taskMsg;
  private TaskStatus status;

  private int currentAvailableTaskId = 1;

  public Task(String taskMsg) {
    this.taskId = currentAvailableTaskId;
    this.taskMsg = taskMsg;
    this.status = TaskStatus.NOT_STARTED;

    currentAvailableTaskId++;
  }

  public int getTaskId() {
    return taskId;
  }

  public void setTaskMsg(String taskMsg) {
    this.taskMsg = taskMsg;
  }

  public void setStatus(TaskStatus status) {
    this.status = status;
  }

  @Override
  public String toString() {
    return "taskId: " + taskId + " taskMsg: " + taskMsg + " taskStatus: " + status;
  }
}
