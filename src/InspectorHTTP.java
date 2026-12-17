import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpTimeoutException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.Scanner;

public class InspectorHTTP {
    public static void main(String[] args) {

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Introduce la URL: ");
            String url = scanner.nextLine().trim();


            HttpClient cliente = HttpClient.newBuilder()
                    .connectTimeout(Duration.ofSeconds(3))
                    .followRedirects(HttpClient.Redirect.NEVER)
                    .build();

            HttpRequest peticion = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .timeout(Duration.ofSeconds(4))
                    .GET()
                    .build();

            HttpResponse<String> r = cliente.send(peticion,
                    HttpResponse.BodyHandlers.ofString());

           int codigo = r.statusCode();
            String significado = clasificarCodigo(codigo);


            int numCaracteres = r.body() != null ? r.body().length() : 0;


            System.out.println("\n--- RESULTADO DE LA INSPECCIÓN ---");
            System.out.println("Código de estado : " + codigo + " (" + significado + ")");
            System.out.println("Caracteres cuerpo: " + numCaracteres);

            if (codigo == 200) {
                Files.writeString(Path.of("pagina.html"), r.body());
                System.out.println("HTML guardado en pagina.html");
            }

        } catch (IllegalArgumentException e) {
            System.err.println("La URL introducida no tiene un formato válido." + e);
        } catch (HttpTimeoutException e) {
            System.err.println("El servidor tarda demasiado.");
        } catch (IOException e) {
            System.err.println("Error de red: " + e.getMessage());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Interrumpido.");
        }
    }

    private static String clasificarCodigo(int codigo) {
        if (codigo >= 200 && codigo < 300) {
            return "Éxito";
        } else if (codigo >= 300 && codigo < 400) {
            return "Redirección";
        } else if (codigo >= 400 && codigo < 500) {
            return "Error del cliente";
        } else if (codigo >= 500 && codigo < 600) {
            return "Error del servidor";
        } else {
            return "Respuesta informativa u otro estado";
        }
    }
}