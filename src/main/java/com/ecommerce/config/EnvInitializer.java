package com.ecommerce.config;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.context.ApplicationContextInitializer;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.env.MapPropertySource;

import java.util.HashMap;
import java.util.Map;

public class EnvInitializer implements ApplicationContextInitializer<ConfigurableApplicationContext> {

    @Override
    public void initialize(ConfigurableApplicationContext applicationContext) {
        Dotenv dotenv = Dotenv.configure().load();

        Map<String, Object> envMap = new HashMap<>();
        envMap.put("spring.datasource.url", dotenv.get("DB_URL"));
        envMap.put("spring.datasource.username", dotenv.get("DB_USERNAME"));
        envMap.put("spring.datasource.password", dotenv.get("DB_PASSWORD"));

        applicationContext.getEnvironment().getPropertySources()
                .addFirst(new MapPropertySource("dotenvProperties", envMap));
    }
}
