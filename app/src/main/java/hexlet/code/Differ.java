package hexlet.code;

import hexlet.code.formatters.Formatter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class Differ {
    public static String generate(String filePath1, String filePath2, String formatname)
            throws Exception {
        var content1 = readFile(filePath1);
        var content2 = readFile(filePath2);
        var format1 = getDataFormat(filePath1);
        var format2 = getDataFormat(filePath2);
        var data1 = Parser.parse(content1, format1);
        var data2 = Parser.parse(content2, format2);
        return Formatter.chooseFormat(data1, data2, formatname);
    }

    public static String generate(String filePath1, String filePath2) throws Exception {
        return generate(filePath1, filePath2, "stylish");
    }

    private static String readFile(String filePath) throws IOException {
        var path = Path.of(filePath).toAbsolutePath().normalize();
        return Files.readString(path);
    }

    private static String getDataFormat(String filePath) {
        var index = filePath.lastIndexOf('.');
        return index > 0 ? filePath.substring(index + 1) : "";
    }
}
