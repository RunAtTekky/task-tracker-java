import entity.TaskStatus;
import repository.TaskStore;
import repository.TaskStoreImpl;

import java.util.Arrays;
import java.util.Objects;

void main(String[] args) {
  TaskStore taskStore = new TaskStoreImpl();

  Arrays.stream(args)
          .forEach(System.out::println);

  if (Objects.equals(args[0], "add")) {
    System.out.println("You asked to add");
    taskStore.addTask("Hi this is a task");
  }

  printCurrentTask(taskStore, null);

  System.out.println("Now we are updating the task msg");
  taskStore.updateTaskMsg(1, "Changed it");

  printCurrentTask(taskStore, null);

  System.out.println("Now we are updating the task status");
  taskStore.updateTaskStatus(1, TaskStatus.IN_PROGRESS);

  printCurrentTask(taskStore, TaskStatus.IN_PROGRESS);
}

private static void printCurrentTask(TaskStore taskStore, TaskStatus status) {
  var tasks = taskStore.listAllTasks(status);
  System.out.println(tasks);
}
