package com.nishakar.service;

import com.nishakar.records.CommentRecord;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Component;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.type.CollectionType;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class JsonReaderService {

    private final ObjectMapper objectMapper;

    private final ResourceLoader resourceLoader;

    @Value("classpath:static/comments.json")
    private Resource resourceFile;

    private List<CommentRecord> commentRecord = new ArrayList<>();

    //Approach-1
    public List<CommentRecord> readJsonFileUsingTypeReference() throws IOException {
        ClassPathResource resource = new ClassPathResource("static/comments.json");
        InputStream inputStream = resource.getInputStream();
        // Using TypeReference to preserve generic type information
        return objectMapper.readValue(
                inputStream,
                new TypeReference<List<CommentRecord>>() {}
        );
    }

    //Approach-2
    public List<CommentRecord> readJsonFileUsingCollectionType() throws IOException {
        ClassPathResource resource = new ClassPathResource("static/comments.json");

        CollectionType listType = objectMapper.getTypeFactory()
                .constructCollectionType(List.class, CommentRecord.class);

        return objectMapper.readValue(resource.getInputStream(), listType);
    }

    //Approach-3
    /*
    * This is working but commented as this will get triggered at the system startup,
    * bcoz of @PostConstruct
    * */
    /*@PostConstruct
    public void loadUsersOnApplicationStartup() throws IOException {
        try {
            this.commentRecord = objectMapper.readValue(
                    resourceFile.getInputStream(),
                    new TypeReference<List<CommentRecord>>() {}
            );
            System.out.println("Loaded " + commentRecord.size() + " users from JSON file");
        } catch (IOException e) {
            System.err.println("Failed to load users: " + e.getMessage());
            this.commentRecord = new ArrayList<>();
        }
    }

    public List<CommentRecord> getAllComments() {
        return commentRecord;
    }*/

    //Approach-4
    public List<CommentRecord> readJsonFileUsingResourceLoader() throws IOException {
        Resource resource = resourceLoader.getResource("classpath:static/comments.json");

        return objectMapper.readValue(
                resource.getInputStream(),
                new TypeReference<List<CommentRecord>>() {}
        );
    }
}
