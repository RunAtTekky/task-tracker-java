package entity;

public class Task {
  private int taskId;

  private int currentAvailableTaskId = 1;

  Task() {
    this.taskId = currentAvailableTaskId++;
  }

  public int getTaskId() {
    return taskId;
  }
}
