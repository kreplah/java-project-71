package hexlet.code;

import java.nio.file.Path;
import java.util.Map;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.dataformat.yaml.YAMLMapper;

public class Parser {
    public static Map<String, Object> parse(String filePath) {
        Map<String, Object> invoice = null;
        var path = Path.of(filePath).toAbsolutePath().normalize();
        var pathStr = path.getFileName().toString();
        var format = pathStr.substring(pathStr.lastIndexOf('.') + 1);
        return switch (format) {
            case "json" -> new ObjectMapper().readValue(path, new TypeReference<>() {});
            case "yaml", "yml" -> new YAMLMapper().readValue(path, new TypeReference<>() {});
            default -> throw new IllegalArgumentException("Unsupported format: " + format);
        };
    }
}
