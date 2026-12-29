package io.hexlet;

import static org.junit.jupiter.api.Assertions.assertEquals;

import hexlet.code.Differ;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Stream;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import tools.jackson.databind.ObjectMapper;

public class AppTest {
    private static String filePath1;
    private static String filePath2;
    private static String filePath3;
    private static String filePath4;
    private static final Map<String, String> RESULT = new HashMap<>();

    @BeforeAll
    public static void beforeAll() throws IOException {
        filePath1 = "src/test/resources/file1.json";
        filePath2 = "src/test/resources/file2.json";
        filePath3 = "src/test/resources/file3.yaml";
        filePath4 = "src/test/resources/file4.yml";

        String[] fixtures = {
            "src/test/resources/expected_1_2_stylish.txt",
            "src/test/resources/expected_1_2_json.txt",
            "src/test/resources/expected_1_2_plain.txt",
            "src/test/resources/expected_1_2_default.txt",
            "src/test/resources/expected_3_4_json.txt",
            "src/test/resources/expected_3_4_stylish.txt",
            "src/test/resources/expected_3_4_plain.txt",
            "src/test/resources/expected_3_4_default.txt"
        };

        for (String path : fixtures) {
            RESULT.put(path, Files.readString(Path.of(path)).trim().replace("\r\n", "\n"));
        }
    }

    static Stream<Arguments> provideDiffData() {
        return Stream.of(
                Arguments.of(
                        filePath1,
                        filePath2,
                        "stylish",
                        "src/test/resources/expected_1_2_stylish.txt"),
                Arguments.of(
                        filePath1, filePath2, "plain", "src/test/resources/expected_1_2_plain.txt"),
                Arguments.of(
                        filePath1, filePath2, "json", "src/test/resources/expected_1_2_json.txt"),
                Arguments.of(
                        filePath1, filePath2, null, "src/test/resources/expected_1_2_default.txt"),
                Arguments.of(
                        filePath3,
                        filePath4,
                        "stylish",
                        "src/test/resources/expected_3_4_stylish.txt"),
                Arguments.of(
                        filePath3, filePath4, "plain", "src/test/resources/expected_3_4_plain.txt"),
                Arguments.of(
                        filePath3, filePath4, "json", "src/test/resources/expected_3_4_json.txt"),
                Arguments.of(
                        filePath3, filePath4, null, "src/test/resources/expected_3_4_default.txt"));
    }

    @ParameterizedTest
    @MethodSource("provideDiffData")
    void testDiffer(String file1, String file2, String format, String expectedKey)
            throws Exception {
        var expected = RESULT.get(expectedKey);

        var actual =
                format == null
                        ? Differ.generate(file1, file2)
                        : Differ.generate(file1, file2, format);

        if ("json".equals(format)) {
            var mapper = new ObjectMapper();
            assertEquals(mapper.readTree(expected), mapper.readTree(actual));
        } else {
            assertEquals(expected, actual);
        }
    }
}
