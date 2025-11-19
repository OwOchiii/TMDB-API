package Orochi.api;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class MenuChoice {
    public String nowPlaying() throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://api.themoviedb.org/3/movie/now_playing?language=en-US&page=1"))
                .header("accept", "application/json")
                .header("Authorization", "Bearer eyJhbGciOiJIUzI1NiJ9.eyJhdWQiOiJlNWIzMmE4MmY2OGI4OWE2NjI4ZGY5NDE1ZDc0MWE1ZSIsIm5iZiI6MTc2MzM2NzU4Ni40MjU5OTk5LCJzdWIiOiI2OTFhZGFhMjBkZjQxZDU3ZDQ2MDk3MzUiLCJzY29wZXMiOlsiYXBpX3JlYWQiXSwidmVyc2lvbiI6MX0.XzaLbeIP0I1rAFAo5eYpUHzBZDa7GmRCUcmZV6W0fEI")
                .method("GET", HttpRequest.BodyPublishers.noBody())
                .build();
        HttpResponse<String> response = HttpClient.newHttpClient().send(request, HttpResponse.BodyHandlers.ofString());

        ObjectMapper mapper = new ObjectMapper();
        mapper.enable(SerializationFeature.INDENT_OUTPUT);
        Object json = mapper.readValue(response.body(), Object.class);
        String prettyJson = mapper.writeValueAsString(json);

        return prettyJson;
    }

    public String popular() throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://api.themoviedb.org/3/movie/popular?language=en-US&page=1"))
                .header("accept", "application/json")
                .header("Authorization", "Bearer eyJhbGciOiJIUzI1NiJ9.eyJhdWQiOiJlNWIzMmE4MmY2OGI4OWE2NjI4ZGY5NDE1ZDc0MWE1ZSIsIm5iZiI6MTc2MzM2NzU4Ni40MjU5OTk5LCJzdWIiOiI2OTFhZGFhMjBkZjQxZDU3ZDQ2MDk3MzUiLCJzY29wZXMiOlsiYXBpX3JlYWQiXSwidmVyc2lvbiI6MX0.XzaLbeIP0I1rAFAo5eYpUHzBZDa7GmRCUcmZV6W0fEI")
                .method("GET", HttpRequest.BodyPublishers.noBody())
                .build();
        HttpResponse<String> response = HttpClient.newHttpClient().send(request, HttpResponse.BodyHandlers.ofString());

        ObjectMapper mapper = new ObjectMapper();
        mapper.enable(SerializationFeature.INDENT_OUTPUT);
        Object json = mapper.readValue(response.body(), Object.class);
        String prettyJson = mapper.writeValueAsString(json);

        return prettyJson;
    }

    public String topRated() throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://api.themoviedb.org/3/movie/top_rated?language=en-US&page=1"))
                .header("accept", "application/json")
                .header("Authorization", "Bearer eyJhbGciOiJIUzI1NiJ9.eyJhdWQiOiJlNWIzMmE4MmY2OGI4OWE2NjI4ZGY5NDE1ZDc0MWE1ZSIsIm5iZiI6MTc2MzM2NzU4Ni40MjU5OTk5LCJzdWIiOiI2OTFhZGFhMjBkZjQxZDU3ZDQ2MDk3MzUiLCJzY29wZXMiOlsiYXBpX3JlYWQiXSwidmVyc2lvbiI6MX0.XzaLbeIP0I1rAFAo5eYpUHzBZDa7GmRCUcmZV6W0fEI")
                .method("GET", HttpRequest.BodyPublishers.noBody())
                .build();
        HttpResponse<String> response = HttpClient.newHttpClient().send(request, HttpResponse.BodyHandlers.ofString());

        ObjectMapper mapper = new ObjectMapper();
        mapper.enable(SerializationFeature.INDENT_OUTPUT);
        Object json = mapper.readValue(response.body(), Object.class);
        String prettyJson = mapper.writeValueAsString(json);

        return prettyJson;
    }

    public String upcoming() throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://api.themoviedb.org/3/movie/upcoming?language=en-US&page=1"))
                .header("accept", "application/json")
                .header("Authorization", "Bearer eyJhbGciOiJIUzI1NiJ9.eyJhdWQiOiJlNWIzMmE4MmY2OGI4OWE2NjI4ZGY5NDE1ZDc0MWE1ZSIsIm5iZiI6MTc2MzM2NzU4Ni40MjU5OTk5LCJzdWIiOiI2OTFhZGFhMjBkZjQxZDU3ZDQ2MDk3MzUiLCJzY29wZXMiOlsiYXBpX3JlYWQiXSwidmVyc2lvbiI6MX0.XzaLbeIP0I1rAFAo5eYpUHzBZDa7GmRCUcmZV6W0fEI")
                .method("GET", HttpRequest.BodyPublishers.noBody())
                .build();
        HttpResponse<String> response = HttpClient.newHttpClient().send(request, HttpResponse.BodyHandlers.ofString());

        ObjectMapper mapper = new ObjectMapper();
        mapper.enable(SerializationFeature.INDENT_OUTPUT);
        Object json = mapper.readValue(response.body(), Object.class);
        String prettyJson = mapper.writeValueAsString(json);

        return prettyJson;
    }
}
