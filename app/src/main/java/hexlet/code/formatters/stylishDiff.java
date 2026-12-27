package hexlet.code.formatters;

import hexlet.code.findDiff;
import java.util.ArrayList;
import java.util.Map;

public class stylishDiff {
    public static String diff(Map<String, Object> data1, Map<String, Object> data2) {
        var result =
                findDiff.genDiff(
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
        return findDiff.stringDiff(listStr, "stylish");
    }
}
