package hexlet.code.formatters;

import hexlet.code.findDiff;
import java.util.Map;
import tools.jackson.databind.ObjectMapper;

public class jsonDiff {
    public static String diff(Map<String, Object> data1, Map<String, Object> data2) {
        var result = findDiff.genDiff(data1, data2);
        var objectMapper = new ObjectMapper();
        return objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(result);
    }
}
