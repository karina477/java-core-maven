package app;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class App {
    public static void main(String[] args) {
        Properties properties = new Properties();

        try (InputStream inputStream = App.class.getResourceAsStream("/app.properties")) {
            properties.load(inputStream);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        System.out.println(greet(properties.getProperty("student.name")));
    }

    public static String greet(String name) {
        return String.format("\"Привет, %s!\"", name);
    }
}