package repository;

import entity.Task;
import entity.TaskStatus;

import java.util.Set;

public interface TaskStore {
  Task getTask(int taskId);

  Set<Task> listAllTasks(TaskStatus status);

  boolean addTask(Task task);

  boolean updateTask(int taskId);

  boolean deleteTask(int taskId);
}
