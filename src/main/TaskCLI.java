import entity.TaskStatus;
import repository.TaskStore;
import repository.TaskStoreImpl;

public class TaskCLI {
  static void main(String[] args) {
    TaskStore taskStore = new TaskStoreImpl();

    String command = args[0];
    String taskMsg;
    int taskId;

    switch (command) {
      case "add":
        taskMsg = args[1];
        taskStore.addTask(taskMsg);
        break;
      case "update":
        taskId = Integer.parseInt(args[1]);
        taskMsg = args[2];
        taskStore.updateTaskMsg(taskId, taskMsg);
        break;
      case "delete":
        taskId = Integer.parseInt(args[1]);
        taskStore.deleteTask(taskId);
        break;
      case "mark-in-progress":
        taskId = Integer.parseInt(args[1]);
        taskStore.updateTaskStatus(taskId, TaskStatus.IN_PROGRESS);
        break;
      case "mark-done":
        taskId = Integer.parseInt(args[1]);
        taskStore.updateTaskStatus(taskId, TaskStatus.DONE);
        break;
      case "list":
        TaskStatus status = args.length == 1 ? null : TaskStatus.valueOf(args[1]);
        taskStore.listAllTasks(status);
        break;
    }

    System.out.println(taskStore.listAllTasks(null));

    taskStore.saveToFile();
  }
}
