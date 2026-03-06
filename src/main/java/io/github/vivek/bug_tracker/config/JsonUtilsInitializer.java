package io.github.vivek.bug_tracker.config;


import io.github.vivek.bug_tracker.utility.JsonUtils;
import org.springframework.context.annotation.Configuration;
import tools.jackson.databind.ObjectMapper;

@Configuration
public class JsonUtilsInitializer {

    public JsonUtilsInitializer(ObjectMapper objectMapper) {
        JsonUtils.init(objectMapper);
    }
}
