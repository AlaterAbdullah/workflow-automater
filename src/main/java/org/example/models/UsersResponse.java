package org.example.models;

import com.google.gson.Gson;

import java.util.List;

public class UsersResponse {
    List<models.User> users;
    int total;
    int skip;
    int limit;
    public static UsersResponse getUserFromJson(String jsonString) {
        return new Gson().fromJson(jsonString, UsersResponse.class);
    }

}
