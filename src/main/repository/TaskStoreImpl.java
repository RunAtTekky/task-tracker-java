package repository;

import entity.Task;
import entity.TaskStatus;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

public class TaskStoreImpl implements TaskStore {
  final Path FILE_PATH = Path.of("src/main/resources/tasks.json");
  Map<Integer, Task> taskMap = new HashMap<>();
  AtomicInteger nextId = new AtomicInteger(1);

  public TaskStoreImpl() {
    try {
      String jsonContent = Files.readString(FILE_PATH);
      parseFileData(jsonContent);
    } catch (IOException e) {
      throw new IllegalStateException(e);
    }
  }

  private void parseFileData(String jsonContent) {
    String parsedJson = Arrays.stream(jsonContent.split("\n"))
            .map(String::trim)
            .reduce("", (prev, nxt) -> prev + nxt);

    String[] lol = parsedJson.replace("[", "")
            .replace("]", "")
            .split("},");

    for (String taskJson : lol) {
      if (!taskJson.endsWith("}")) {
        taskJson = taskJson + "}";
      }

      Task task = Task.fromJson(taskJson);
      taskMap.put(task.getTaskId(), task);

      nextId.accumulateAndGet(task.getTaskId() + 1, Math::max);
    }
  }

  @Override
  public void saveToFile() {
    try {
      Files.write(FILE_PATH, toJson().getBytes());
    } catch (IOException e) {
      throw new IllegalStateException(e);
    }
  }

  private String toJson() {
    return taskMap.values().toString();
  }

  @Override
  public Task getTask(int taskId) {
    if (!taskMap.containsKey(taskId)) {
      throw new RuntimeException("Task for this task id not found");
    }
    return taskMap.get(taskId);
  }

  @Override
  public Set<Task> listAllTasks(TaskStatus status) {
    if (status == null) {
      return new HashSet<>(taskMap.values());
    }

    return taskMap.values().stream()
            .filter(task -> task.getStatus().equals(status))
            .collect(Collectors.toSet());
  }

  @Override
  public void addTask(String taskMsg) {
    Task task = new Task(nextId.getAndAdd(1), taskMsg, TaskStatus.NOT_STARTED);
    taskMap.put(task.getTaskId(), task);
  }

  @Override
  public boolean updateTaskMsg(int taskId, String taskMsg) {
    if (!taskMap.containsKey(taskId)) return false;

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
    if (!taskMap.containsKey(taskId)) return false;
    taskMap.remove(taskId);
    return true;
  }
}
