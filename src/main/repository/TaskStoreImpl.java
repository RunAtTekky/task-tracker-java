package repository;

import entity.Task;
import entity.TaskStatus;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class TaskStoreImpl implements TaskStore {

  Map<Integer, Task> taskMap = new HashMap<>();

  @Override
  public Task getTask(int taskId) {
    return taskMap.getOrDefault(taskId, null);
  }

  @Override
  public Set<Task> listAllTasks(TaskStatus status) {
//    if (status != null) {
//      return Set.of();
//    }
    return new HashSet<>(taskMap.values());
  }

  @Override
  public boolean addTask(String taskMsg) {
    Task task = new Task(taskMsg);
    taskMap.put(task.getTaskId(), task);
    return false;
  }

  @Override
  public boolean updateTask(int taskId) {
    return false;
  }

  @Override
  public boolean deleteTask(int taskId) {
    return false;
  }
}
