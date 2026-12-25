package repository;

import entity.Task;
import entity.TaskStatus;

import java.util.Set;

public interface TaskManager {
  Task getTask(int taskId);

  Set<Task> listAllTasks(TaskStatus status);

  void addTask(String taskMsg);

  void updateTaskMsg(int taskId, String taskMsg);

  void updateTaskStatus(int taskId, TaskStatus status);

  void deleteTask(int taskId);

  void saveToStore();
}
