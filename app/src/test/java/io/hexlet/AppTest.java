package io.hexlet;

import static org.junit.jupiter.api.Assertions.assertEquals;

import hexlet.code.Differ;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class AppTest {
    String filePath1;
    String filePath2;

    @BeforeEach
    public void beforeEach() {
        filePath1 = "src/test/resources/file1.json";
        filePath2 = "src/test/resources/file2.json";
    }

    @Test
    public void testDiffer() throws Exception {
        var result =
                """
                {
                  + debug: null
                  - follow: false
                    host: hexlet.io
                  + port: 8080
                  - proxy: 123.234.53.22
                  - timeout: 50
                  + timeout: 20
                  + verbose: true
                }""";
        assertEquals(result, Differ.generate(filePath1, filePath2));
    }
}
