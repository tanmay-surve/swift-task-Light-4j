package com.networknt.petstore.handler;

import com.networknt.handler.LightHttpHandler;
import com.networknt.http.HttpStatus;
import com.networknt.petstore.service.UserService;
import io.undertow.server.HttpServerExchange;

public class DeleteUserHandler implements LightHttpHandler {
    private final UserService userService = new UserService();

    @Override
    public void handleRequest(HttpServerExchange exchange) throws Exception {
        String userIdStr = exchange.getQueryParameters().get("userId").getFirst();

        try {
            Integer userId = Integer.parseInt(userIdStr);
            boolean deleted = userService.deleteUser(userId);

            if (deleted) {
                exchange.setStatusCode(HttpStatus.NO_CONTENT.value());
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