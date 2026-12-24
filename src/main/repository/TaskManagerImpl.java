package repository;

import entity.Task;
import entity.TaskStatus;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

public class TaskManagerImpl implements TaskManager {
  final Path FILE_PATH = Path.of("src/main/resources/tasks.json");
  Map<Integer, Task> taskMap = new HashMap<>();
  AtomicInteger nextId = new AtomicInteger(1);

  public TaskManagerImpl() {
    try {
      String jsonContent = Files.readString(FILE_PATH);
      parseJson(jsonContent);
    } catch (IOException e) {
      throw new IllegalStateException(e);
    }
  }

  private void parseJson(String jsonContent) {
    if (jsonContent.isEmpty() || jsonContent.length() == 2) return;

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
  public void saveToStore() {
    try {
      Files.write(FILE_PATH, taskMapToJson().getBytes());
    } catch (IOException e) {
      throw new IllegalStateException(e);
    }
  }

  private String taskMapToJson() {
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
      return taskMap.values().stream()
              .filter(task -> !task.getStatus().equals(TaskStatus.DELETED))
              .collect(Collectors.toSet());
    }

    return taskMap.values().stream()
            .filter(task -> !task.getStatus().equals(TaskStatus.DELETED))
            .filter(task -> task.getStatus().equals(status))
            .collect(Collectors.toSet());
  }

  @Override
  public void addTask(String taskMsg) {
    Task task = new Task(nextId.getAndAdd(1), taskMsg, TaskStatus.NOT_STARTED, Instant.now(), Instant.now());
    taskMap.put(task.getTaskId(), task);
  }

  @Override
  public boolean updateTaskMsg(int taskId, String taskMsg) {
    getTask(taskId).setTaskMsg(taskMsg);
    return true;
  }

  @Override
  public boolean updateTaskStatus(int taskId, TaskStatus status) {
    getTask(taskId).setStatus(status);
    return true;
  }

  @Override
  public boolean deleteTask(int taskId) {
    getTask(taskId).setStatus(TaskStatus.DELETED);
    return true;
  }
}
