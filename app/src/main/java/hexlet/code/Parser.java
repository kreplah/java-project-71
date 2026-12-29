package hexlet.code;

import java.util.Map;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.dataformat.yaml.YAMLMapper;

public class Parser {
    public static Map<String, Object> parse(String content, String format) {
        return switch (format) {
            case "json" -> new ObjectMapper().readValue(content, new TypeReference<>() {});
            case "yaml", "yml" -> new YAMLMapper().readValue(content, new TypeReference<>() {});
            default -> throw new IllegalArgumentException("Unsupported format: " + format);
        };
    }
}
