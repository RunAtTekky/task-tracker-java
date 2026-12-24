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
  public void addTask(String taskMsg) {
    Task task = new Task(taskMsg);
    taskMap.put(task.getTaskId(), task);
  }

  @Override
  public boolean updateTaskMsg(int taskId, String taskMsg) {
    if (!taskMap.containsKey(taskId)) {
      return false;
    }

    Task task = taskMap.get(taskId);
    task.setTaskMsg(taskMsg);

    return true;
  }

  @Override
  public boolean updateTaskStatus(int taskId, TaskStatus status) {
    if (!taskMap.containsKey(taskId)) return false;
    taskMap.get(taskId).setStatus(status);
    return true;
  }

  @Override
  public boolean deleteTask(int taskId) {
    return false;
  }
}
