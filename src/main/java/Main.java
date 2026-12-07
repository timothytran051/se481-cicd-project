public class Main {
    public static void main(String[] args) {
        TaskManager manager = new TaskManager();

        manager.addTask("task1");

        manager.completeTask(0);

        System.out.println("Task Manager Application");
        System.out.println(manager.toJson());
    }
}