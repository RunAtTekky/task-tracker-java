import entity.Task;
import repository.TaskStore;
import repository.TaskStoreImpl;

void main(String[] args) {
  TaskStore taskStore = new TaskStoreImpl();

  Arrays.stream(args)
                  .forEach(System.out::println);

  if (Objects.equals(args[0], "add")) {
    System.out.println("You asked to add");
    taskStore.addTask("Hi this is a task");
  }


  var tasks = taskStore.listAllTasks(null);
  System.out.println(tasks);

  System.out.println("Now we are updating it");
  taskStore.updateTask(1, "Changed it");

  tasks = taskStore.listAllTasks(null);
  System.out.println(tasks);
}
