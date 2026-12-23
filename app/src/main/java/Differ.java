package hexlet.code;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.ArrayList;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

public class Differ {
    public static String generate(String filePath1, String filePath2) throws Exception {
        var fileContent1 = readSettings(filePath1);
        var fileContent2 = readSettings(filePath2);
        var resultMap = genDiff(fileContent1, fileContent2);
        var resultList = parseDiff(resultMap);
        var resultString = stringDiff(resultList);
        return resultString;
    }

    public static Map<String, Object> readSettings(String filePath) throws IOException {
        var path = Path.of(filePath).toAbsolutePath().normalize();
        String content = Files.readString(path);
        Map<String, Object> invoice =
                new ObjectMapper().readValue(content, new TypeReference<>() {});
        return invoice;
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

    public static List<String> parseDiff(Map<String, Map<String, Object>> result) {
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
        return listStr;
    }

    public static String stringDiff(List<String> result) {
        var str = new StringBuilder();
        str.append("{\n");
        result.forEach(
                line -> {
                    str.append(line);
                    str.append("\n");
                });
        str.append("}");
        return str.toString();
    }
}
