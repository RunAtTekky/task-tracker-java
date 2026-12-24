import entity.Task;

void main(String[] args) {
  System.out.println("Hello World");

  int sz = args.length;

  Arrays.stream(args)
                  .forEach(System.out::println);

  System.out.println("Args length: " + sz);

  Task task = new Task();
  System.out.println(task);
}
