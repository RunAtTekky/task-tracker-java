package mapper;

import entity.Task;
import entity.TaskStatus;

import java.time.Instant;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

public class TaskJsonMapper {
  public static Map<Integer, Task> parseJson(String jsonContent, AtomicInteger nextId) {
    if (jsonContent.isEmpty() || jsonContent.length() == 2) return Map.of();

    String parsedJson = Arrays.stream(jsonContent.split("\n"))
            .map(String::trim)
            .reduce("", (prev, nxt) -> prev + nxt);

    String[] lol = parsedJson.replace("[", "")
            .replace("]", "")
            .split("},");

    Map<Integer, Task> taskMap = new HashMap<>();
    for (String taskJson : lol) {
      if (!taskJson.endsWith("}")) {
        taskJson = taskJson + "}";
      }

      Task task = TaskJsonMapper.fromJson(taskJson);
      taskMap.put(task.getTaskId(), task);

      nextId.accumulateAndGet(task.getTaskId() + 1, Math::max);
    }

    return taskMap;
  }


  public static Task fromJson(String jsonTask) {
    if (
            !jsonTask.contains("taskId")
                    ||
                    !jsonTask.contains("taskMsg")
                    ||
                    !jsonTask.contains("status")
                    ||
                    !jsonTask.contains("createdAt")
                    ||
                    !jsonTask.contains("updatedAt")
    ) {
      throw new RuntimeException("Wrong json: " + jsonTask);
    }

    int taskId = Integer.parseInt(getProperty(jsonTask, "taskId"));
    String taskMsg = getProperty(jsonTask, "taskMsg");
    TaskStatus status = TaskStatus.valueOf(getProperty(jsonTask, "status"));
    Instant createdAt = Instant.parse(getProperty(jsonTask, "createdAt"));
    Instant updatedAt = Instant.parse(getProperty(jsonTask, "updatedAt"));

    return new Task(taskId, taskMsg, status, createdAt, updatedAt);
  }

  private static String getProperty(String jsonTask, String prop) {
    int idx = jsonTask.indexOf(prop);
    int endIdx = jsonTask.indexOf(",", idx);

    if (endIdx == -1) {
      endIdx = jsonTask.indexOf("}", idx);
    }
    return jsonTask.substring(idx + prop.length() + 2, endIdx).replace("\"", "");
  }

  public static String mapToJson(Map<Integer, Task> taskMap) {
    return taskMap.values().stream()
            .sorted(Comparator.comparingInt(Task::getTaskId))
            .map(TaskJsonMapper::toJson)
            .collect(Collectors.joining(",\n\t", "[\n\t", "\n]\n"));
  }

  public static String toJson(Task task) {
    return String.format(
            "{" +
                    "\"taskId\":%d," +
                    "\"taskMsg\":\"%s\"," +
                    "\"status\":\"%s\"," +
                    "\"createdAt\":\"%s\"," +
                    "\"updatedAt\":\"%s\"" +
                    "}",
            task.getTaskId(), task.getTaskMsg(), task.getStatus(), task.getCreatedAt(), task.getUpdatedAt()
    );

  }
}
