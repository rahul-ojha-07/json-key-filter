package in.rahulojha.chat.jsonkeyfilter.service;

import in.rahulojha.chat.jsonkeyfilter.util.JsonFileLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;


@Service
public class JsonParserAndFilterService {

    private Logger log = LoggerFactory.getLogger(JsonParserAndFilterService.class);

    private Executor executor;

    @Value("${app.file.name}")
    String fileName;

    @Value("${app.file.chunkSize}")
    private int chunkSize;

    @Value("${app.file.threadCount}")
    private int threadCount;

    public JsonParserAndFilterService() {
        this.executor = Executors.newFixedThreadPool(threadCount);
    }


    public Map<String, Object> getParsedData(List<String> patterns) throws IOException {
        log.info("Parsed data: {}", patterns);


        final Map<String, Object>  jsonFileData;
        try {
            jsonFileData = JsonFileLoader.loadJsonAsMap(fileName);
            var chunks = divideChunks(jsonFileData);
            return jsonFileData;
        } catch (Exception e) {
            log.error("{}", e.getCause());
            throw new RuntimeException("Unable to proceed");
        }
    }
    /*------------------------------------------Venkata's Space Start---------------------------------*/

    private List<List<Object>> divideChunks(Map<String, Object> jsonData) {
        if (jsonData.containsKey("users") && jsonData.get("users") instanceof List<?> user) {

            List<List<Object>> chunks = new LinkedList<>();
            int size = user.size();

            for (int chunkIndex = 0; chunkIndex < size; chunkIndex += chunkSize) {
                int end = Math.min(size, chunkIndex + chunkSize);

                chunks.add(new LinkedList<>(user.subList(chunkIndex, end)));
            }

            return chunks;

        } else {
            log.error("No users key in the data");
        }
        return new ArrayList<>();
    }

   /*------------------------------------------ Venkata's Space End ---------------------------------*/
   /*------------------------------------------ Rahul's Space Start ---------------------------------*/

    @SuppressWarnings("unchecked")
    private Map<String, Object> parseBasic(Map<String, Object> jsonData, String pattern) {
        if (pattern.contains("[")) {
            // TODO: check later for array case
        }
        String[] keys = pattern.split("\\.");
        Map<String, Object> finalData = new LinkedHashMap<>();
        Map<String, Object> result = finalData;
        for (int i = 0; i < keys.length; i++) {
            String key = keys[i];
            if (i == keys.length - 1) {
                if (jsonData.containsKey(key)) {
                    finalData.put(key, jsonData.get(key));
                }
                return null;
            } else {
                if (jsonData.containsKey(key)) {
                    var nestedObjet = (Map<String, Object>) jsonData.get(key);
                    Map<String, Object> temp = new LinkedHashMap<>();
                    finalData.put(key, temp);
                    finalData = temp;
                    jsonData = nestedObjet;
                } return null;
            }
        }
        return result;
    }

    private void parseSingle() {

    }



    /*------------------------------------------Rahul's Space End---------------------------------*/




}
