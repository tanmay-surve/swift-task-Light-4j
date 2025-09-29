package com.networknt.petstore.service;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.mongodb.client.result.DeleteResult;
import com.networknt.petstore.config.MongoDBConfig;
import com.networknt.petstore.model.User;
import org.bson.conversions.Bson;

import java.util.ArrayList;
import java.util.List;

public class UserService {
    private final MongoCollection<User> userCollection;

    public UserService() {
        this.userCollection = MongoDBConfig.getDatabase().getCollection("users", User.class);
    }

    public void insertUser(User user) {
        userCollection.insertOne(user);
    }

    public void insertUsers(List<User> users) {
        userCollection.insertMany(users);
    }

    public User getUserById(Integer userId) {
        return userCollection.find(Filters.eq("id", userId)).first();
    }

    public List<User> getAllUsers() {
        return userCollection.find().into(new ArrayList<>());
    }

    public boolean deleteUser(Integer userId) {
        DeleteResult result = userCollection.deleteOne(Filters.eq("id", userId));
        return result.getDeletedCount() > 0;
    }

    public boolean getPosts(Integer userid){
         userCollection.find.(Filters.eq("id",userid);
         return Post;
    }

    public boolean deleteAllUsers() {
        DeleteResult result = userCollection.deleteMany(Filters.exists("_id"));
        return result.getDeletedCount() > 0;
    }

    public boolean updateUser(Integer userId, User updatedUser) {
        Bson filter = Filters.eq("id", userId);
        User existingUser = userCollection.find(filter).first();
        if (existingUser == null) {
            return false;
        }

        userCollection.replaceOne(filter, updatedUser);
        return true;
    }

    public boolean userExists(Integer userId) {
        return userCollection.find(Filters.eq("id", userId)).first() != null;
    }
}