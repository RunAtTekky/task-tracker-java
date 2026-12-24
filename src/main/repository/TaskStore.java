package repository;

import entity.Task;
import entity.TaskStatus;

import java.util.Set;

public interface TaskStore {
  Task getTask(int taskId);

  Set<Task> listAllTasks(TaskStatus status);

  void addTask(String taskMsg);

  boolean updateTask(int taskId, String taskMsg);

  boolean deleteTask(int taskId);
}
