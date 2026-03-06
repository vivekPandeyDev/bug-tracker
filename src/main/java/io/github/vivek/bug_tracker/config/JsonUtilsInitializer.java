package io.github.vivek.bug_tracker.config;


import com.fasterxml.jackson.databind.ObjectMapper;
import io.github.vivek.bug_tracker.utility.JsonUtils;
import org.springframework.context.annotation.Configuration;


@Configuration
public class JsonUtilsInitializer {

    public JsonUtilsInitializer(ObjectMapper objectMapper) {
        JsonUtils.init(objectMapper);
    }
}
