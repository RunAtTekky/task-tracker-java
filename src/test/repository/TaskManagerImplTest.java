package repository;

import entity.Task;
import entity.TaskStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Set;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;

class TaskManagerImplTest {
  @TempDir Path tempDir;
  TaskManagerImpl taskManager;
  Path FILE_PATH;

  @BeforeEach
  void setup() throws IOException {
    FILE_PATH = tempDir.resolve("tasks.json");
    Files.writeString(FILE_PATH, "[]");
    taskManager = new TaskManagerImpl(FILE_PATH);
  }

  @Test
  void saveToStore() {
    taskManager.addTask("Hi");
    taskManager.addTask("Hii");
    taskManager.saveToStore();

    taskManager = new TaskManagerImpl(FILE_PATH);
    assertEquals("Hii", taskManager.getTask(2).getTaskMsg());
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
  void listAllTasks_withNullStatus_returnsAllExceptDeleted() {
    taskManager.addTask("Hi");
    taskManager.addTask("Hii");

    assertEquals(Set.of("Hi", "Hii"), messagesWithStatus(null));
  }

  @Test
  void listAllTasks_withStatus_returnsOnlyThatStatus() {
    taskManager.addTask("todo");
    taskManager.addTask("in-progress");
    taskManager.addTask("done");
    taskManager.addTask("deleted");

    taskManager.updateTaskStatus(2, TaskStatus.IN_PROGRESS);
    taskManager.updateTaskStatus(3, TaskStatus.DONE);
    taskManager.deleteTask(4);

    assertEquals(Set.of("todo"), messagesWithStatus(TaskStatus.NOT_STARTED));
    assertEquals(Set.of("in-progress"), messagesWithStatus(TaskStatus.IN_PROGRESS));
    assertEquals(Set.of("done"), messagesWithStatus(TaskStatus.DONE));
    assertEquals(Set.of("deleted"), messagesWithStatus(TaskStatus.DELETED));
  }

  private Set<String> messagesWithStatus(TaskStatus status) {
    return taskManager.listAllTasks(status).stream()
            .map(Task::getTaskMsg)
            .collect(Collectors.toSet());
  }

  @Test
  void listAllTasks_whenEmpty_returnsEmptySet() {
    assertEquals(Set.of(), taskManager.listAllTasks(null));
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
    taskManager.addTask("Hi");
    taskManager.updateTaskMsg(1, "Hello");

    assertEquals("Hello", taskManager.getTask(1).getTaskMsg());
  }

  @Test
  void updateTaskStatus() {
    taskManager.addTask("Done");
    taskManager.updateTaskStatus(1, TaskStatus.DONE);

    assertEquals(TaskStatus.DONE, taskManager.getTask(1).getStatus());
  }

  @Test
  void deleteTask() {
    taskManager.addTask("Deleted");
    taskManager.deleteTask(1);

    assertEquals(TaskStatus.DELETED, taskManager.getTask(1).getStatus());
  }
}