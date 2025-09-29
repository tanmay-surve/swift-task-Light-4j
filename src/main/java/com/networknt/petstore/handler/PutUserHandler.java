package com.networknt.petstore.handler;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.networknt.handler.LightHttpHandler;
import com.networknt.http.HttpStatus;
import com.networknt.petstore.model.User;
import com.networknt.petstore.service.UserService;
import io.undertow.server.HttpServerExchange;

import java.util.LinkedHashMap;

public class PutUserHandler implements LightHttpHandler {
    private final UserService userService = new UserService();
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public void handleRequest(HttpServerExchange exchange) throws Exception {

        LinkedHashMap<String, Object> body = (LinkedHashMap<String, Object>) exchange.getAttachment(com.networknt.body.BodyHandler.REQUEST_BODY);


        User user = objectMapper.convertValue(body, User.class);

        if (user != null) {
            if (userService.userExists(user.getId())) {
                exchange.setStatusCode(HttpStatus.CONFLICT.value());
                exchange.getResponseSender().send("{\"error\":\"User with this ID already exists.\"}");
            } else {
                userService.insertUser(user);
                exchange.setStatusCode(HttpStatus.CREATED.value());
                exchange.getResponseSender().send("{\"message\":\"User created successfully.\"}");
            }
        } else {
            exchange.setStatusCode(HttpStatus.BAD_REQUEST.value());
            exchange.getResponseSender().send("{\"error\":\"Invalid user data.\"}");
        }
    }
}