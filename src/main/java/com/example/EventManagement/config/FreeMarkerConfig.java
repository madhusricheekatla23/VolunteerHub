package com.example.EventManagement.config;

import freemarker.template.Configuration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
public class FreeMarkerConfig {

    @Bean
    @Primary
    public Configuration freemarkerConfiguration() {
        Configuration config =
                new Configuration(Configuration.VERSION_2_3_32);
        config.setClassLoaderForTemplateLoading(
                getClass().getClassLoader(), "/templates/email");
        config.setDefaultEncoding("UTF-8");
        return config;
    }
}