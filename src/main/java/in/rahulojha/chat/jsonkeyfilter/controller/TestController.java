package in.rahulojha.chat.jsonkeyfilter.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import in.rahulojha.chat.jsonkeyfilter.service.JsonParserAndFilterService;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/test")
public class TestController {
    JsonParserAndFilterService service;
    TestController(JsonParserAndFilterService jsonParserService) {
        this.service = jsonParserService;
    }

    @PostMapping
    ResponseEntity<?> getParsed(@RequestBody List<String> items) throws IOException {
        return ResponseEntity.ok(service.getParsedData(items));
    }
}
