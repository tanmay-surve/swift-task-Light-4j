package com.networknt.petstore.handler;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.networknt.handler.LightHttpHandler;
import com.networknt.petstore.config.MongoDBConfig;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import io.undertow.server.HttpServerExchange;
import org.bson.Document;

import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.URI;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

public class LoadUsersHandler implements LightHttpHandler {

    @Override
    public void handleRequest(HttpServerExchange exchange) throws Exception {
        MongoDBConfig.initialize();

        loadUsersFromAPI();
        exchange.setStatusCode(200);
        exchange.getResponseSender().send("");
    }

    private void loadUsersFromAPI() {
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://jsonplaceholder.typicode.com/users"))
                .build();

        CompletableFuture<HttpResponse<String>> response =
                client.sendAsync(request, HttpResponse.BodyHandlers.ofString());

        response.thenAccept(res -> {
            if (res.statusCode() == 200) {
                saveUsersToDatabase(res.body());
            } else {
                System.err.println("Failed to fetch users: " + res.statusCode());
            }
        });
    }

    private void saveUsersToDatabase(String usersJson) {
        try {
            MongoDatabase database = MongoDBConfig.getDatabase();
            MongoCollection<Document> collection = database.getCollection("users");

            ObjectMapper mapper = new ObjectMapper();
            List<Map<String, Object>> users = mapper.readValue(usersJson, new TypeReference<>() {});

            for (Map<String, Object> user : users) {
                Document doc = new Document(user);
                collection.insertOne(doc);
            }

            System.out.println("Inserted " + users.size() + " users into MongoDB.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
