import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class GameControllerTest {
    private GameController gc;

    @Before
    public void setUp() {
        gc = new GameController();
    }

    @Test
    public void testGameController() {
        assertNotNull(gc.getSpaceCraft());
    }

    @Test
    public void testCheckGameResult() {
        gc.getSpaceCraft().setAltitude(10);
        assertEquals(0, gc.checkGameResult());
    }

    @Test
    public void testSafeLanding() {
        gc.getSpaceCraft().setAltitude(0);
        gc.getSpaceCraft().setVelocity(5);
        assertEquals(1, gc.checkGameResult());
    }

    @Test
    public void testCrash() {
        gc.getSpaceCraft().setAltitude(0);
        gc.getSpaceCraft().setVelocity(6);
        assertEquals(2, gc.checkGameResult());
    }

    @Test
    public void testJsonState() {
        JsonObject state = JsonParser.parseString(gc.getStateJson()).getAsJsonObject();
        assertEquals(1000, state.get("altitude").getAsInt());
        assertEquals(500, state.get("fuel").getAsInt());
    }
}
