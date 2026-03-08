import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import com.google.gson.Gson;

public class ApiService {

    public MonedaRespuesta obtenerDatos() throws IOException, InterruptedException {

        String direccion = "https://v6.exchangerate-api.com/v6/9886689157f4e9bd746f93c4/latest/USD";


        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(direccion))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        Gson gson = new Gson();

        return gson.fromJson(response.body(), MonedaRespuesta.class);
    }
}

