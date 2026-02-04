package com.nishakar.client;

import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

@HttpExchange("http://localhost:8081/api/file-handling-service")
public interface FileServiceHttpClient {

    @GetExchange("/v1/hello")
    String hello();
}
