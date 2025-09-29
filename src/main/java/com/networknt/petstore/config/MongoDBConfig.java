package com.networknt.petstore.config;

import com.mongodb.MongoClientSettings;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
import org.bson.codecs.configuration.CodecRegistries;
import org.bson.codecs.configuration.CodecRegistry;
import org.bson.codecs.pojo.PojoCodecProvider;

public class MongoDBConfig {
    private static MongoClient mongoClient;
    private static MongoDatabase database;

    public static void initialize() {
        String connectionString = System.getenv().getOrDefault("MONGODB_URI", "mongodb://localhost:27017/user_db");

        CodecRegistry pojoCodecRegistry = CodecRegistries.fromRegistries(
                MongoClientSettings.getDefaultCodecRegistry(),
                CodecRegistries.fromProviders(PojoCodecProvider.builder().automatic(true).build())
        );

        mongoClient = MongoClients.create(connectionString);
        database = mongoClient.getDatabase("user_db").withCodecRegistry(pojoCodecRegistry);

        if (!collectionExists("users")) {
            database.createCollection("users");
        }

        System.out.println("MongoDB connected: database=user_db, collection=users");
    }

    public static MongoDatabase getDatabase() {
        return database;
    }

    public static void close() {
        if (mongoClient != null) {
            mongoClient.close();
        }
    }

    private static boolean collectionExists(String collectionName) {
        for (String name : database.listCollectionNames()) {
            if (name.equals(collectionName)) {
                return true;
            }
        }
        return false;
    }
}
