package com.library.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.library.domain.Book;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;

public class GutendexService {
    private final HttpClient client;
    private final ObjectMapper objectMapper;

    public GutendexService() {
        this.client = HttpClient.newBuilder()
                .followRedirects(HttpClient.Redirect.ALWAYS)
                .build();
        this.objectMapper = new ObjectMapper();
    }

    public List<Book> searchBooks(String topic) {
        List<Book> foundBooks = new ArrayList<>();
        try {
            System.out.println("Fetching books from Gutendex API... Please wait.");
            
            String formattedTopic = topic.replace(" ", "%20");
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("https://gutendex.com/books?search=" + formattedTopic))
                    .header("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64)")
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            
            if (response.statusCode() != 200) {
                System.out.println("Error: API returned status code " + response.statusCode());
                return foundBooks;
            }

            JsonNode root = objectMapper.readTree(response.body());
            JsonNode results = root.path("results");
            
            int count = 0;
            for (JsonNode node : results) {
                if (count >= 5) break;
                
                String id = "G-" + node.path("id").asText();
                String title = node.path("title").asText().replace("\n", "").replace("\r", "");
                
                String author = "Unknown";
                JsonNode authorsNode = node.path("authors");
                if (authorsNode.isArray() && !authorsNode.isEmpty()) {
                    author = authorsNode.get(0).path("name").asText();
                }
                
                foundBooks.add(new Book(id, title, author));
                count++;
            }
        } catch (Exception e) {
            System.out.println("Error fetching from API: " + e.getMessage());
        }
        return foundBooks;
    }
}
