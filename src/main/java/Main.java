public class Main {
    public static void main(String[] args) {
        TaskManager manager = new TaskManager();

        manager.addTask("Complete SE 481 project");
        manager.addTask("Configure Jenkins");
        manager.addTask("Deploy Docker container");

        manager.completeTask(0);

        System.out.println("Task Manager Application");
        System.out.println(manager.toJson());
    }
}