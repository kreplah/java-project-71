package hexlet.code.formatters;

import hexlet.code.Differ;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import tools.jackson.databind.ObjectMapper;

public class Formatter {
    public static String chooseFormat(
            Map<String, Object> filePath1, Map<String, Object> filePath2, String formatname) {
        switch (formatname) {
            case "stylish" -> {
                return stylishDiff(filePath1, filePath2);
            }
            case "plain" -> {
                return plainDiff(filePath1, filePath2);
            }
            case "json" -> {
                return jsonDiff(filePath1, filePath2);
            }
            default -> throw new RuntimeException("Unknown formatname " + formatname);
        }
    }

    public static String stylishDiff(Map<String, Object> data1, Map<String, Object> data2) {
        var result =
                Differ.genDiff(
                        data1,
                        data2); // получили маппу, где есть ключи, результат сравнения и значение
        var listStr = new ArrayList<String>();
        result.forEach(
                (key, value) -> {
                    String status = String.valueOf(value.get("status"));
                    switch (status) {
                        case "added":
                            listStr.add("  + " + key + ": " + value.get("secondValue"));
                            break;
                        case "removed":
                            listStr.add("  - " + key + ": " + value.get("firstValue"));
                            break;
                        case "unchanged":
                            listStr.add("    " + key + ": " + value.get("firstValue"));
                            break;
                        case "changed":
                            listStr.add("  - " + key + ": " + value.get("firstValue"));
                            listStr.add("  + " + key + ": " + value.get("secondValue"));
                            break;
                        default:
                            throw new RuntimeException("Unknown operation " + value.get("status"));
                    }
                });
        return Differ.stringDiff(listStr, "stylish");
    }

    public static String plainDiff(Map<String, Object> data1, Map<String, Object> data2) {
        var result =
                Differ.genDiff(
                        data1,
                        data2); // получили маппу, где есть ключи, результат сравнения и значение
        var listStr = new ArrayList<String>();
        result.forEach(
                (key, value) -> {
                    String status = String.valueOf(value.get("status"));
                    var firstValue = stringify(value.get("firstValue"));
                    var secondValue = stringify(value.get("secondValue"));
                    switch (status) {
                        case "added":
                            listStr.add(
                                    "Property '" + key + "' was added with value: " + secondValue);
                            break;
                        case "removed":
                            listStr.add("Property '" + key + "' was removed");
                            break;
                        case "unchanged":
                            break;
                        case "changed":
                            listStr.add(
                                    "Property '"
                                            + key
                                            + "' was updated. From "
                                            + firstValue
                                            + " to "
                                            + stringify(value.get("secondValue")));
                            break;
                        default:
                            throw new RuntimeException("Unknown operation " + value.get("status"));
                    }
                });
        return Differ.stringDiff(listStr, "plain");
    }

    public static String jsonDiff(Map<String, Object> data1, Map<String, Object> data2) {
        var result = Differ.genDiff(data1, data2);
        var objectMapper = new ObjectMapper();
        return objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(result);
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
