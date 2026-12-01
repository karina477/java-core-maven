import app.App;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AppTest {

    @Test
    void positive(){
        String name = "Karina";
        assertEquals(String.format("\"Привет, %s!\"", name), App.greet(name));
    }

    @Test
    void negativeEmpty(){
        assertEquals("\"Привет, !\"", App.greet(""));
    }

    @Test
    void negativeNull() {
        assertEquals("\"Привет, null!\"", App.greet(null));
    }
}