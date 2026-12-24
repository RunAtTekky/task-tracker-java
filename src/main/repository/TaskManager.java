package repository;

import entity.Task;
import entity.TaskStatus;

import java.util.Set;

public interface TaskManager {
  Task getTask(int taskId);

  Set<Task> listAllTasks(TaskStatus status);

  void addTask(String taskMsg);

  boolean updateTaskMsg(int taskId, String taskMsg);

  boolean updateTaskStatus(int taskId, TaskStatus status);

  boolean deleteTask(int taskId);

  void saveToStore();
}
