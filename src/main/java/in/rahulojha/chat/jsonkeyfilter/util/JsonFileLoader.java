package in.rahulojha.chat.jsonkeyfilter.util;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.Map;

public class JsonFileLoader {

    private static final ObjectMapper objectMapper = new ObjectMapper();

    /**
     * Loads a JSON file and converts it into a Map<String, Object>.
     *
     * @param filePath the path to the JSON file
     * @return a Map representing the JSON data
     * @throws IOException if the file cannot be read or parsed
     */
    public static Map<String, Object> loadJsonAsMap(String filePath) throws IOException {
        return objectMapper.readValue(
                new File(filePath),
                new TypeReference<>() {
                }
        );
    }
}
