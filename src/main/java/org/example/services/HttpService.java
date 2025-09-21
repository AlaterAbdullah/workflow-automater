package services;

import netscape.javascript.JSObject;
import org.example.models.UsersResponse;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class HttpService {

    public void loadUsers() {
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://dummyjson.com/users"))
                .GET()
                .build();

        try {
            System.out.println("Loading ...");
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            UsersResponse users = UsersResponse.getUserFromJson(response.body());
            System.out.println("Response body: " + response.body());
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }

}
