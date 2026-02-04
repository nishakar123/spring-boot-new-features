package com.nishakar.config;

import com.nishakar.client.FileServiceHttpClient;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.service.registry.ImportHttpServices;

@Configuration
@ImportHttpServices(basePackages = "com.nishakar.client",
                    types = {FileServiceHttpClient.class})
public class HttpClientConfig {

}
