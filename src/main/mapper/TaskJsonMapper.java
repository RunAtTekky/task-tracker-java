package mapper;

import entity.Task;
import entity.TaskStatus;

import java.time.Instant;
import java.util.Map;
import java.util.stream.Collectors;

public class TaskJsonMapper {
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
