package entity;

public class Task {
  private int taskId;
  private String taskMsg;

  private int currentAvailableTaskId = 1;

  public Task(String taskMsg) {
    this.taskId = currentAvailableTaskId;
    this.taskMsg = taskMsg;

    currentAvailableTaskId++;
  }

  public int getTaskId() {
    return taskId;
  }

  public void setTaskMsg(String taskMsg) {
    this.taskMsg = taskMsg;
  }

  @Override
  public String toString() {
    return "taskId: " + taskId + " taskMsg: " + taskMsg;
  }
}
