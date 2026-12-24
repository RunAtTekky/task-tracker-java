package repository;

import entity.Task;
import entity.TaskStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class TaskManagerImplTest {
  @TempDir Path tempDir;
  TaskManagerImpl taskManager;

  @BeforeEach
  void setup() throws IOException {

    Path FILE_PATH = tempDir.resolve("tasks.json");
    Files.writeString(FILE_PATH, "[]");
    taskManager = new TaskManagerImpl(FILE_PATH);
  }

  @Test
  void saveToStore() {
  }

  @Test
  void getKnownTask() {
    int taskId = 1;
    String taskMsg = "Test task";

    taskManager.addTask(taskMsg);
    Task actual = taskManager.getTask(taskId);

    assertEquals(1, actual.getTaskId());
    assertEquals(taskMsg, actual.getTaskMsg());
    assertEquals(TaskStatus.NOT_STARTED, actual.getStatus());
  }

  @Test
  void getUnknownTask() {
    assertThrows(RuntimeException.class, () -> taskManager.getTask(99));
  }

  @Test
  void listAllTasks() {
  }

  @Test
  void addTask_storesNewTaskAsNotStarted() {
    int taskId = 1;
    String taskMsg = "Test task";

    taskManager.addTask(taskMsg);
    Task actual = taskManager.getTask(taskId);

    assertEquals(1, actual.getTaskId());
    assertEquals(taskMsg, actual.getTaskMsg());
    assertEquals(TaskStatus.NOT_STARTED, actual.getStatus());
  }

  @Test
  void addTask_assignsIncrementalUniqueIds() {
    taskManager.addTask("Hi");
    taskManager.addTask("Hii");

    Task first = taskManager.getTask(1);
    Task second = taskManager.getTask(2);

    assertEquals("Hi", first.getTaskMsg());
    assertEquals("Hii", second.getTaskMsg());
  }


  @Test
  void updateTaskMsg() {
  }

  @Test
  void updateTaskStatus() {
  }

  @Test
  void deleteTask() {
  }
}