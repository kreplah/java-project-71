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

    public static Map<String, Map<String, Object>> genDiff(
            Map<String, Object> data1, Map<String, Object> data2) {
        var result =
                new LinkedHashMap<
                        String,
                        Map<String, Object>>(); // создали мапу, сохраняющую порядок добавления
        var keys = new TreeSet<String>(data1.keySet()); // добавли ключи первого файла
        keys.addAll(data2.keySet()); // добавляем ключи второго файла,убирая дубликаты(Set) и
        // сохраняя порядок
        // с признаки - есть/нет/другой/такой же
        keys.forEach(
                key -> {
                    if (!data1.containsKey(key)) {
                        var str = new HashMap<String, Object>();
                        str.put("status", "added"); // значит есть во втором файле
                        str.put("secondValue", data2.get(key));
                        result.put(key, str);
                    } else if (!data2.containsKey(key)) {
                        var str = new HashMap<String, Object>();
                        str.put("status", "removed"); // значит есть в первом файле
                        str.put("firstValue", data1.get(key));
                        result.put(key, str);
                    } else if (Objects.equals(data1.get(key), data2.get(key))) {
                        var str = new HashMap<String, Object>();
                        str.put(
                                "status",
                                "unchanged"); // значит есть в обоих файлах с одним значением
                        str.put("firstValue", data1.get(key));
                        str.put("secondValue", data2.get(key));
                        result.put(key, str);
                    } else {
                        var str = new HashMap<String, Object>();
                        str.put("status", "changed"); // значит есть в обоих файлах
                        str.put("firstValue", data1.get(key));
                        str.put("secondValue", data2.get(key));
                        result.put(key, str);
                    }
                });
        return result;
    }

    public static String stringDiff(List<String> result, String formatname) {
        switch (formatname) {
            case "plain":
                return String.join("\n", result);
            case "stylish":
                return "{\n" + String.join("\n", result) + "\n}";
            default:
                throw new RuntimeException("Unknown formatname " + formatname);
        }
    }
}
