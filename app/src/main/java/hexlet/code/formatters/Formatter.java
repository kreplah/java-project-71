package hexlet.code.formatters;

import java.util.List;
import java.util.Map;

public class Formatter {
    public static String chooseFormat(
            Map<String, Object> filePath1, Map<String, Object> filePath2, String formatname) {
        switch (formatname) {
            case "stylish" -> {
                return stylishDiff.diff(filePath1, filePath2);
            }
            case "plain" -> {
                return plainDiff.diff(filePath1, filePath2);
            }
            case "json" -> {
                return jsonDiff.diff(filePath1, filePath2);
            }
            default -> throw new RuntimeException("Unknown formatname " + formatname);
        }
    }

    public static Object stringify(Object obj) {
        if (obj instanceof Map || obj instanceof List) {
            return "[complex value]";
        } else if (obj instanceof String) {
            return "'" + obj + "'";
        }
        return obj;
    }
}
