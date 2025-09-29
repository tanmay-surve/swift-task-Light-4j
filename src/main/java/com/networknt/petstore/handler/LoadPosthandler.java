package com.networknt.petstore.handler;

import com.networknt.handler.LightHttpHandler;
import com.networknt.http.HttpStatus;
import com.networknt.petstore.service.UserService;
import io.undertow.server.HttpServerExchange;

import java.util.List;

import static com.networknt.http.client.JsonMapper.objectMapper;

public class LoadPosthandler implements LightHttpHandler {


    @Override
    public void handleRequest(HttpServerExchange httpServerExchange) throws Exception {
        private final UserService userService=new UserService();

        String userId = httpServerExchange.getQueryParameters().get("user").getFirst();
        Integer userid = Integer.parseInt(userId);

        List<LoadPosthandler> posts = userService.getPosts(userId);

        if (posts.isEmpty()) {
            httpServerExchange.setStatusCode(HttpServerExchange.NOT_FOUND.value());
            httpServerExchange.getResponseSender().send("user not found ");
        } else {
            String json = objectMapper.writeValueAsString(posts);
            httpServerExchange.getStatusCode(HttpStatus.OK.value());
            httpServerExchange.getResponseSender().send(json);
        }
    }

}
