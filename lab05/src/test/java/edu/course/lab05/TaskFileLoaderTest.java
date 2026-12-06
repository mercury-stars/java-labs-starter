package edu.course.lab05;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TaskFileLoaderTest {

    @TempDir
    Path tempDir;

    private Path write(String name, String... lines) throws IOException {
        Path f = tempDir.resolve(name);
        Files.write(f, List.of(lines), StandardCharsets.UTF_8);
        return f;
    }

    private static final String HEADER = "id;title;category;estimatedHours;status";

    @Test
    void loadsValidFile() throws IOException {
        Path f = write("tasks.txt", HEADER,
                "1;Task 1;Category A;5;NEW",
                "2;Task 2;Category B;3;IN_PROGRESS");
        LoadResult res = new TaskFileLoader().load(f);
        assertTrue(res.getErrors().isEmpty());
        assertEquals(2, res.getTasks().size());
        assertEquals("1", res.getTasks().get(0).getId());
        assertEquals(TaskStatus.NEW, res.getTasks().get(0).getStatus());
    }

    @Test
    void loadsRusText() throws IOException {
        Path f = write("rus.txt",
            HEADER,
            "1;задача-1;категория01;5;NEW");
        LoadResult res = new TaskFileLoader().load(f);
        assertTrue(res.getErrors().isEmpty());
        assertEquals("задача-1", res.getTasks().get(0).getTitle());
        assertEquals("категория01", res.getTasks().get(0).getCategory());
    }

    @Test
    void emptyFieldIsError() throws IOException {
        Path f = write("empty.txt",
                HEADER,
                "123;;backend;8;READY");
        LoadResult r = new TaskFileLoader().load(f);
        assertTrue(r.getTasks().isEmpty());
        assertEquals(1, r.getErrors().size());
        assertEquals("title", r.getErrors().get(0).getField());
        assertEquals(2, r.getErrors().get(0).getLineNumber());
    }

    @Test
    void badNumberIsError() throws IOException {
        Path f = write("badnum.txt",
                HEADER,
                "321;X;backend;eight;READY");
        LoadResult r = new TaskFileLoader().load(f);
        assertTrue(r.getTasks().isEmpty());
        assertEquals("estimatedHours", r.getErrors().get(0).getField());
    }

    @Test
    void unknownStatusIsError() throws IOException {
        Path f = write("badstatus.txt",
                HEADER,
                "432;X;backend;8;WHATEVER");
        LoadResult r = new TaskFileLoader().load(f);
        assertTrue(r.getTasks().isEmpty());
        assertEquals("status", r.getErrors().get(0).getField());
    }

    @Test
    void wrongNumberOfInfoError() throws IOException {
        Path f = write("wrongNum.txt",
                HEADER,
                "234;X;backend;8");
        LoadResult r = new TaskFileLoader().load(f);
        assertTrue(r.getTasks().isEmpty());
        assertEquals(1, r.getErrors().size());
        assertEquals("row", r.getErrors().get(0).getField());
    }

    @Test
    void keepsValidRowsAndCollectsErrors() throws IOException {
        Path f = write("mixed.txt",
                HEADER,
                "001;Good;backend;8;READY",
                "002;;backend;8;READY",       
                "003;Bad;backend;nope;READY",
                "004;Good2;docs;2;DONE");
        LoadResult r = new TaskFileLoader().load(f);
        assertEquals(2, r.getTasks().size());
        assertEquals(2, r.getErrors().size());
        assertEquals(3, r.getErrors().get(0).getLineNumber());
        assertEquals(4, r.getErrors().get(1).getLineNumber());
    }

    @Test
    void missingFileThrowsWithCause() {
        Path missing = tempDir.resolve("does-not-exist.txt");
        DataLoadingException ex = assertThrows(
                DataLoadingException.class,
                () -> new TaskFileLoader().load(missing));
        assertNotNull(ex.getCause());
        assertTrue(ex.getCause() instanceof java.io.IOException);
    }
    
}
