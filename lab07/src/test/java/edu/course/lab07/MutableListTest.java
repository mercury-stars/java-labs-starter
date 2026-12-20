package edu.course.lab07;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MutableListTest {
    @Test
    void processesAndDoesNotMutateSource() {
        List<String> source = new ArrayList<>(List.of("java", "", "git", "maven", "api"));
        List<String> copy = List.copyOf(source);

        List<String> result = MutableList.process(source);

        assertEquals(List.of("API", "GIT", "JAVA", "MAVEN"), result);
        assertEquals(copy, source, "исходный список не должен изменяться");
    }

    @Test
    void emptySourceReturnsEmpty() {
        assertTrue(MutableList.process(List.of()).isEmpty());
    }
    
}
