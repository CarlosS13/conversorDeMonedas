import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import com.google.gson.Gson;

public class ConsultaApi {
   public ValoresDeConversion obtenerTasas(String monedaElegida) {

       String urlApi = "https://v6.exchangerate-api.com/v6/4e3f1c656154da250471b901/latest/" + monedaElegida;

       HttpClient client = HttpClient.newHttpClient();
       HttpRequest request = HttpRequest.newBuilder()
               .uri(URI.create(urlApi))
               .GET()
               .build();

       try {
           HttpResponse<String> response = client
                   .send(request, HttpResponse.BodyHandlers.ofString());

           Gson gson = new Gson();
           ExchangeRateResponse respuestaApi = gson.fromJson(response.body(), ExchangeRateResponse.class);

           if (response.statusCode() == 200 && respuestaApi.result().equals("success")) {
               return respuestaApi.conversion_rates();
           } else {
               throw new RuntimeException("Error de la API: " + respuestaApi.result());
           }
       } catch (Exception e) {
           throw new RuntimeException(e);
       }


   }
}
