package exceptions;

public class TaskNotFoundException extends RuntimeException {
  public TaskNotFoundException(int taskId) {
    super("Task not found: " + taskId);
  }
}
