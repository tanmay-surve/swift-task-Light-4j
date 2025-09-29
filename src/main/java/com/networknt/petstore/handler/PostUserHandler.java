package com.networknt.petstore.handler;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.networknt.handler.LightHttpHandler;
import com.networknt.http.HttpStatus;
import com.networknt.petstore.model.User;
import com.networknt.petstore.service.UserService;
import io.undertow.server.HttpServerExchange;
import java.util.LinkedHashMap;
import java.util.Map;

public class PostUserHandler implements LightHttpHandler {
    private final UserService userService = new UserService();
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public void handleRequest(HttpServerExchange exchange) throws Exception {
        // Get the userId from the URL path
        String userIdString = exchange.getPathParameters().get("userId").getFirst();
        Integer userId = Integer.valueOf(userIdString);


        LinkedHashMap<String, Object> body = (LinkedHashMap<String, Object>) exchange.getAttachment(com.networknt.body.BodyHandler.REQUEST_BODY);


        User updatedUser = objectMapper.convertValue(body, User.class);


        if (!userService.userExists(userId)) {
            exchange.setStatusCode(HttpStatus.NOT_FOUND.value());
            exchange.getResponseSender().send("{\"error\":\"User with this ID not found.\"}");
            return;
        }


        if (!userId.equals(updatedUser.getId())) {
            exchange.setStatusCode(HttpStatus.BAD_REQUEST.value());
            exchange.getResponseSender().send("{\"error\":\"User ID in URL does not match ID in request body.\"}");
            return;
        }


        boolean success = userService.updateUser(userId, updatedUser);

        if (success) {
            exchange.setStatusCode(HttpStatus.OK.value());
            exchange.getResponseSender().send("{\"message\":\"User updated successfully.\"}");
        } else {
            exchange.setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR.value());
            exchange.getResponseSender().send("{\"error\":\"Failed to update user.\"}");
        }
    }
}