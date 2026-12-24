package io.hexlet;

import static org.junit.jupiter.api.Assertions.assertEquals;

import hexlet.code.Differ;
import hexlet.code.Parser;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.ObjectMapper;

public class AppTest {
    String filePath1;
    String filePath2;
    String filePath3;
    String filePath4;
    String formatname;

    @BeforeEach
    public void beforeEach() {
        filePath1 = "src/test/resources/file1.json";
        filePath2 = "src/test/resources/file2.json";
        filePath3 = "src/test/resources/file3.yaml";
        filePath4 = "src/test/resources/file4.yml";
        formatname = "stylish";
    }

    @Test
    public void testDifferOne() throws Exception {
        var result =
                """
                        {
                            chars1: [a, b, c]
                          - chars2: [d, e, f]
                          + chars2: false
                          - checked: false
                          + checked: true
                          - default: null
                          + default: [value1, value2]
                          - id: 45
                          + id: null
                          - key1: value1
                          + key2: value2
                            numbers1: [1, 2, 3, 4]
                          - numbers2: [2, 3, 4, 5]
                          + numbers2: [22, 33, 44, 55]
                          - numbers3: [3, 4, 5]
                          + numbers4: [4, 5, 6]
                          + obj1: {nestedKey=value, isNested=true}
                          - setting1: Some value
                          + setting1: Another value
                          - setting2: 200
                          + setting2: 300
                          - setting3: true
                          + setting3: none
                        }""";
        assertEquals(result, Differ.generate(filePath1, filePath2, formatname));
    }

    @Test
    public void testDifferTwo() throws Exception {
        var result =
                """
                        {
                          + chars1: [a, b, c]
                          + chars2: false
                          + checked: true
                          + default: [value1, value2]
                          - follow: false
                          - host: hexlet.io
                          + id: null
                          + key2: value2
                          + numbers1: [1, 2, 3, 4]
                          + numbers2: [22, 33, 44, 55]
                          + numbers4: [4, 5, 6]
                          + obj1: {nestedKey=value, isNested=true}
                          - proxy: 123.234.53.22
                          + setting1: Another value
                          + setting2: 300
                          + setting3: none
                          - timeout: 50
                        }""";
        assertEquals(result, Differ.generate(filePath3, filePath2, formatname));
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
        assertEquals(result, Differ.generate(filePath3, filePath4, formatname));
    }

    @Test
    public void testParserJSON() throws IOException {
        var result = new HashMap<String, Object>();
        result.put("setting1", "Some value");
        result.put("setting2", 200);
        result.put("setting3", true);
        result.put("key1", "value1");
        result.put("numbers1", List.of(1, 2, 3, 4));
        result.put("numbers2", List.of(2, 3, 4, 5));
        result.put("id", 45);
        result.put("default", null);
        result.put("checked", false);
        result.put("numbers3", List.of(3, 4, 5));
        result.put("chars1", List.of("a", "b", "c"));
        result.put("chars2", List.of("d", "e", "f"));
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

    @Test
    public void testDifferOnePlain() throws Exception {
        formatname = "plain";
        var result =
                """
                Property 'chars2' was updated. From [complex value] to false
                Property 'checked' was updated. From false to true
                Property 'default' was updated. From null to [complex value]
                Property 'id' was updated. From 45 to null
                Property 'key1' was removed
                Property 'key2' was added with value: 'value2'
                Property 'numbers2' was updated. From [complex value] to [complex value]
                Property 'numbers3' was removed
                Property 'numbers4' was added with value: [complex value]
                Property 'obj1' was added with value: [complex value]
                Property 'setting1' was updated. From 'Some value' to 'Another value'
                Property 'setting2' was updated. From 200 to 300
                Property 'setting3' was updated. From true to 'none'""";
        assertEquals(result, Differ.generate(filePath1, filePath2, formatname));
    }

    @Test
    public void testDifferThreePlain() throws Exception {
        formatname = "plain";
        var result =
                """
                 Property 'debug' was added with value: null
                 Property 'follow' was removed
                 Property 'port' was added with value: 8080
                 Property 'proxy' was removed
                 Property 'timeout' was updated. From 50 to 20
                 Property 'verbose' was added with value: true""";
        assertEquals(result, Differ.generate(filePath3, filePath4, formatname));
    }

    @Test
    public void testDifferOneJson() throws Exception {
        formatname = "json";
        var result =
                """
                {
                  "chars1" : {
                    "firstValue" : [ "a", "b", "c" ],
                    "secondValue" : [ "a", "b", "c" ],
                    "status" : "unchanged"
                  },
                  "chars2" : {
                    "firstValue" : [ "d", "e", "f" ],
                    "secondValue" : false,
                    "status" : "changed"
                  },
                  "checked" : {
                    "firstValue" : false,
                    "secondValue" : true,
                    "status" : "changed"
                  },
                  "default" : {
                    "firstValue" : null,
                    "secondValue" : [ "value1", "value2" ],
                    "status" : "changed"
                  },
                  "id" : {
                    "firstValue" : 45,
                    "secondValue" : null,
                    "status" : "changed"
                  },
                  "key1" : {
                    "firstValue" : "value1",
                    "status" : "removed"
                  },
                  "key2" : {
                    "secondValue" : "value2",
                    "status" : "added"
                  },
                  "numbers1" : {
                    "firstValue" : [ 1, 2, 3, 4 ],
                    "secondValue" : [ 1, 2, 3, 4 ],
                    "status" : "unchanged"
                  },
                  "numbers2" : {
                    "firstValue" : [ 2, 3, 4, 5 ],
                    "secondValue" : [ 22, 33, 44, 55 ],
                    "status" : "changed"
                  },
                  "numbers3" : {
                    "firstValue" : [ 3, 4, 5 ],
                    "status" : "removed"
                  },
                  "numbers4" : {
                    "secondValue" : [ 4, 5, 6 ],
                    "status" : "added"
                  },
                  "obj1" : {
                    "secondValue" : {
                      "nestedKey" : "value",
                      "isNested" : true
                    },
                    "status" : "added"
                  },
                  "setting1" : {
                    "firstValue" : "Some value",
                    "secondValue" : "Another value",
                    "status" : "changed"
                  },
                  "setting2" : {
                    "firstValue" : 200,
                    "secondValue" : 300,
                    "status" : "changed"
                  },
                  "setting3" : {
                    "firstValue" : true,
                    "secondValue" : "none",
                    "status" : "changed"
                  }
                }""";

        var mapper = new ObjectMapper();
        assertEquals(
                mapper.readTree(result),
                mapper.readTree(Differ.generate(filePath1, filePath2, formatname)));
    }

    @Test
    public void testDifferThreeJson() throws Exception {
        formatname = "json";
        var result =
                """
                {
                  "debug" : {
                    "secondValue" : null,
                    "status" : "added"
                  },
                  "follow" : {
                    "firstValue" : false,
                    "status" : "removed"
                  },
                  "host" : {
                    "firstValue" : "hexlet.io",
                    "secondValue" : "hexlet.io",
                    "status" : "unchanged"
                  },
                  "port" : {
                    "secondValue" : 8080,
                    "status" : "added"
                  },
                  "proxy" : {
                    "firstValue" : "123.234.53.22",
                    "status" : "removed"
                  },
                  "timeout" : {
                    "firstValue" : 50,
                    "secondValue" : 20,
                    "status" : "changed"
                  },
                  "verbose" : {
                    "secondValue" : true,
                    "status" : "added"
                  }
                }""";

        var mapper = new ObjectMapper();
        assertEquals(
                mapper.readTree(result),
                mapper.readTree(Differ.generate(filePath3, filePath4, formatname)));
    }
}
