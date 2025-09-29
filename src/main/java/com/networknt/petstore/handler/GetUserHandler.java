package com.networknt.petstore.handler;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.networknt.handler.LightHttpHandler;
import com.networknt.http.HttpStatus;
import com.networknt.petstore.service.UserService;
import io.undertow.server.HttpServerExchange;
import io.undertow.util.Headers;
import io.undertow.util.PathTemplateMatch;

public class GetUserHandler implements LightHttpHandler {
    private final UserService userService = new UserService();
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public void handleRequest(HttpServerExchange exchange) throws Exception {
        PathTemplateMatch pathMatch = exchange.getAttachment(PathTemplateMatch.ATTACHMENT_KEY);
        String userIdStr = pathMatch.getParameters().get("userId");

        try {
            Integer userId = Integer.parseInt(userIdStr);
            var user = userService.getUserById(userId);

            if (user != null) {
                try {
                    String userJson = objectMapper.writeValueAsString(user);
                    exchange.getResponseHeaders().put(Headers.CONTENT_TYPE, "application/json");
                    exchange.setStatusCode(HttpStatus.OK.value());
                    exchange.getResponseSender().send(userJson);
                } catch (JsonProcessingException e) {
                    // Log the exception details to your console to see the exact error
                    e.printStackTrace();
                    exchange.setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR.value());
                    exchange.getResponseSender().send("{\"error\":\"Internal Server Error during JSON serialization.\"}");
                }
            } else {
                exchange.setStatusCode(HttpStatus.NOT_FOUND.value());
                exchange.getResponseSender().send("{\"error\":\"User not found\"}");
            }
        } catch (NumberFormatException e) {
            exchange.setStatusCode(HttpStatus.BAD_REQUEST.value());
            exchange.getResponseSender().send("{\"error\":\"Invalid user ID format\"}");
        }
    }
}