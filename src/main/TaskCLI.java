import entity.Task;
import entity.TaskStatus;
import repository.TaskManager;
import repository.TaskManagerImpl;

import java.util.Comparator;
import java.util.Set;

void main(String[] args) {
  TaskManager taskManager = new TaskManagerImpl();

  String command = args[0];
  String taskMsg;
  int taskId;
  boolean ok;

  switch (command) {
    case "add":
      taskMsg = args[1];
      taskManager.addTask(taskMsg);
      break;
    case "update":
      taskId = Integer.parseInt(args[1]);
      taskMsg = args[2];
      ok = taskManager.updateTaskMsg(taskId, taskMsg);
      if (!ok) {
        System.out.println("Failed to update");
      }
      break;
    case "delete":
      taskId = Integer.parseInt(args[1]);
      ok = taskManager.deleteTask(taskId);
      if (!ok) {
        System.out.println("Failed to update");
      }
      break;
    case "mark-in-progress":
      taskId = Integer.parseInt(args[1]);
      ok = taskManager.updateTaskStatus(taskId, TaskStatus.IN_PROGRESS);
      if (!ok) {
        System.out.println("Failed to update");
      }
      break;
    case "mark-done":
      taskId = Integer.parseInt(args[1]);
      taskManager.updateTaskStatus(taskId, TaskStatus.DONE);
      break;
    case "list":
      TaskStatus status = args.length == 1 ? null : TaskStatus.fromDisplayName(args[1]);
      printTasks(taskManager.listAllTasks(status));
      break;
  }

  taskManager.saveToStore();
}

static void printTasks(Set<Task> tasks) {
  tasks.stream()
          .sorted(Comparator.comparingInt(Task::getTaskId).reversed())
          .forEach(System.out::println);
}
