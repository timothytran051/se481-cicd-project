import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class TaskManagerTest {

    private TaskManager manager;

    @Before
    public void setUp() {
        manager = new TaskManager();
    }

    @Test
    public void testAddTask() {
        manager.addTask("Test task");

        assertEquals(1, manager.getTasks().size());
        assertEquals("Test task", manager.getTasks().get(0).getName());
    }

    @Test
    public void testDefaultTaskStatus() {
        manager.addTask("Test task");

        assertFalse(manager.getTasks().get(0).isCompleted());
    }

    @Test
    public void testCompleteTask() {
        manager.addTask("Test task");
        manager.completeTask(0);

        assertTrue(manager.getTasks().get(0).isCompleted());
    }

    @Test
    public void testJsonConversion() {
        manager.addTask("Test task");

        String json = manager.toJson();

        assertTrue(json.contains("\"name\":\"Test task\""));
        assertTrue(json.contains("\"completed\":false"));
    }
}