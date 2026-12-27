package hexlet.code.formatters;

import hexlet.code.findDiff;
import java.util.ArrayList;
import java.util.Map;

public class plainDiff {
    public static String diff(Map<String, Object> data1, Map<String, Object> data2) {
        var result =
                findDiff.genDiff(
                        data1,
                        data2); // получили маппу, где есть ключи, результат сравнения и значение
        var listStr = new ArrayList<String>();
        result.forEach(
                (key, value) -> {
                    String status = String.valueOf(value.get("status"));
                    var firstValue = Formatter.stringify(value.get("firstValue"));
                    var secondValue = Formatter.stringify(value.get("secondValue"));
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
                                            + Formatter.stringify(value.get("secondValue")));
                            break;
                        default:
                            throw new RuntimeException("Unknown operation " + value.get("status"));
                    }
                });
        return findDiff.stringDiff(listStr, "plain");
    }
}
