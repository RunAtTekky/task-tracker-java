import entity.Task;
import entity.TaskStatus;
import exceptions.TaskNotFoundException;
import repository.TaskManager;
import repository.TaskManagerImpl;

import java.util.Comparator;
import java.util.Set;

void main(String[] args) {
  try {
    run(args);
  } catch (IllegalArgumentException | TaskNotFoundException e) {
    System.err.println("Error: " + e.getMessage());
    System.exit(1);
  } catch (Exception e) {
    System.err.println("Unexpected error: " + e.getMessage());
    System.exit(2);
  }
}

void run(String[] args) {
  if (args.length == 0) {
    throw new IllegalArgumentException("Usage: add <msg> | update <id> <msg> |" +
            "delete <id> | mark-in-progress <id> | mark-done <id> | list [status]");
  }

  TaskManager taskManager = new TaskManagerImpl();
  switch (args[0]) {
    case "add" -> taskManager.addTask(arg(args, 1));
    case "update" -> taskManager.updateTaskMsg(parseInt(arg(args, 1)), arg(args, 2));
    case "delete" -> taskManager.deleteTask(parseInt(arg(args, 1)));
    case "mark-in-progress" -> taskManager.updateTaskStatus(parseInt(arg(args, 1)), TaskStatus.IN_PROGRESS);
    case "mark-done" -> taskManager.updateTaskStatus(parseInt(arg(args, 1)), TaskStatus.DONE);
    case "list" -> printTasks(taskManager.listAllTasks(args.length == 1 ? null : TaskStatus.fromDisplayName(arg(args, 1))));
    default -> throw new IllegalArgumentException("Unknown command: " + args[0]);
  }

  taskManager.saveToStore();
}

static int parseInt(String s) {
  try {
    return Integer.parseInt(s);
  } catch (NumberFormatException e) {
    throw new IllegalArgumentException("Task id must be a number: " + s);
  }
}

static String arg(String[] args, int i) {
  if (i >= args.length) throw new IllegalArgumentException("Missing argument #" + i);
  return args[i];
}

static void printTasks(Set<Task> tasks) {
  tasks.stream()
          .sorted(Comparator.comparingInt(Task::getTaskId).reversed())
          .forEach(System.out::println);
}
