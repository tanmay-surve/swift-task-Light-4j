package com.networknt.petstore;

import com.networknt.server.Server;
import com.networknt.petstore.config.MongoDBConfig;

public class Main {
    public static void main(String[] args) {

        MongoDBConfig.initialize();


        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            MongoDBConfig.close();
            System.out.println("MongoDB connection closed");
        }));


        Server.main(args);
    }
}