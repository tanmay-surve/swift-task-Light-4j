package com.networknt.petstore.handler;

import com.networknt.handler.LightHttpHandler;
import com.networknt.http.HttpStatus;
import com.networknt.petstore.service.UserService;
import io.undertow.server.HttpServerExchange;

public class DeleteAllUsersHandler implements LightHttpHandler {
    private final UserService userService = new UserService();

    @Override
    public void handleRequest(HttpServerExchange exchange) throws Exception {
        boolean deleted = userService.deleteAllUsers();

        if (deleted) {
            exchange.setStatusCode(HttpStatus.NO_CONTENT.value());
        } else {
            exchange.setStatusCode(HttpStatus.OK.value());
            exchange.getResponseSender().send("{\"message\":\"No users to delete\"}");
        }
    }
}