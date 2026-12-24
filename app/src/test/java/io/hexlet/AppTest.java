package io.hexlet;

import static org.junit.jupiter.api.Assertions.assertEquals;

import hexlet.code.Differ;
import hexlet.code.Parser;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class AppTest {
    String filePath1;
    String filePath2;
    String filePath3;
    String filePath4;

    @BeforeEach
    public void beforeEach() {
        filePath1 = "src/test/resources/file1.json";
        filePath2 = "src/test/resources/file2.json";
        filePath3 = "src/test/resources/file3.yaml";
        filePath4 = "src/test/resources/file4.yml";
    }

    @Test
    public void testDifferOne() throws Exception {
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

    @Test
    public void testDifferTwo() throws Exception {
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
        assertEquals(result, Differ.generate(filePath3, filePath2));
    }

    @Test
    public void testDifferThree() throws Exception {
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
        assertEquals(result, Differ.generate(filePath3, filePath4));
    }

    @Test
    public void testParserJSON() throws IOException {
        var result =
                Map.of(
                        "host",
                        "hexlet.io",
                        "timeout",
                        50,
                        "proxy",
                        "123.234.53.22",
                        "follow",
                        false);
        assertEquals(result, Parser.parse(filePath1));
    }

    @Test
    public void testParserYAML() throws IOException {
        var result = new HashMap<String, Object>();
        result.put("timeout", 50);
        result.put("proxy", "123.234.53.22");
        result.put("host", "hexlet.io");
        result.put("follow", false);
        assertEquals(result, Parser.parse(filePath3));
    }
}
