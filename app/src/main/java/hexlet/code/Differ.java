package hexlet.code;

import hexlet.code.formatters.Formatter;
import java.util.*;

public class Differ {
    public static String generate(String filePath1, String filePath2, String formatname)
            throws Exception {
        var fileContent1 = Parser.parse(filePath1);
        var fileContent2 = Parser.parse(filePath2);
        return Formatter.chooseFormat(fileContent1, fileContent2, formatname);
    }

    public static String generate(String filePath1, String filePath2) throws Exception {
        return generate(filePath1, filePath2, "stylish");
    }
}
