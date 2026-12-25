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
  static final String FIELD_TASK_ID = "\"taskId\":";
  static final String FIELD_TASK_MSG = "\"taskMsg\":";
  static final String FIELD_STATUS = "\"status\":";
  static final String FIELD_CREATED_AT = "\"createdAt\":";
  static final String FIELD_UPDATED_AT = "\"updatedAt\":";

  public static Map<Integer, Task> parseJson(String jsonContent, AtomicInteger nextId) {
    if (jsonContent.isEmpty() || jsonContent.replace("\t", "").replace("\n", "").trim().length() == 2) {
      return new HashMap<>();
    }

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
            !jsonTask.contains(FIELD_TASK_ID)
                    ||
                    !jsonTask.contains(FIELD_TASK_MSG)
                    ||
                    !jsonTask.contains(FIELD_STATUS)
                    ||
                    !jsonTask.contains(FIELD_CREATED_AT)
                    ||
                    !jsonTask.contains(FIELD_UPDATED_AT)
    ) {
      throw new RuntimeException("Wrong json: " + jsonTask);
    }

    int taskId = Integer.parseInt(getProperty(jsonTask, FIELD_TASK_ID));
    String taskMsg = getProperty(jsonTask, FIELD_TASK_MSG);
    TaskStatus status = TaskStatus.valueOf(getProperty(jsonTask, FIELD_STATUS));
    Instant createdAt = Instant.parse(getProperty(jsonTask, FIELD_CREATED_AT));
    Instant updatedAt = Instant.parse(getProperty(jsonTask, FIELD_UPDATED_AT));

    return new Task(taskId, taskMsg, status, createdAt, updatedAt);
  }

  private static String getProperty(String jsonTask, String prop) {
    int idx = jsonTask.indexOf(prop);
    int endIdx = jsonTask.indexOf(",", idx);

    if (endIdx == -1) {
      endIdx = jsonTask.indexOf("}", idx);
    }
    return jsonTask.substring(idx + prop.length(), endIdx).replace("\"", "");
  }

  public static String toJson(Map<Integer, Task> taskMap) {
    return taskMap.values().stream()
            .sorted(Comparator.comparingInt(Task::getTaskId))
            .map(TaskJsonMapper::toJson)
            .collect(Collectors.joining(",\n\t", "[\n\t", "\n]\n"));
  }

  private static String toJson(Task task) {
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
