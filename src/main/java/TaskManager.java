import java.util.ArrayList;
import java.util.List;
import com.google.gson.Gson;

public class TaskManager {
    private List<Task> tasks = new ArrayList<>();

    public void addTask(String name) {
        tasks.add(new Task(name));
    }

    public void completeTask(int index) {
        tasks.get(index).complete();
    }

    public List<Task> getTasks() {
        return tasks;
    }

    public String toJson() {
        Gson gson = new Gson();
        return gson.toJson(tasks);
    }
}