# Inspector HTTP

Programa en Java que realiza peticiones HTTP GET utilizando la API nativa `java.net.http.HttpClient`, analiza la respuesta del servidor y gestiona errores de red, formato y tiempo de espera sin generar trazas de error (*stack trace*).

## Características

* Solicita una URL al usuario por consola.
* Realiza una petición `GET` con un tiempo límite de conexión de 3 segundos y de respuesta de 4 segundos.
* No sigue redirecciones automáticamente (`Redirect.NEVER`) para poder inspeccionar los códigos `3xx`.
* Muestra por consola:
  * El código de estado HTTP.
  * El significado del código (`Éxito`, `Redirección`, `Error del cliente` o `Error del servidor`).
  * El número de caracteres del cuerpo de la respuesta.
* Si el código de estado es `200`, guarda el HTML recibido en el fichero `pagina.html` en la raíz del proyecto.
* Controla y muestra mensajes claros ante:
  * URLs mal escritas o sin protocolo (`IllegalArgumentException`).
  * Tiempo de espera agotado (`HttpTimeoutException`).
  * Errores de red o conexión (`IOException`).
  * Interrupciones del hilo (`InterruptedException`).

## Requisitos

* **Java 11** o superior (necesario para `java.net.http.HttpClient` y `Files.writeString`).

## Pruebas 

### Codigo 200

![img.png](imagenes/img.png)

### Codigo 404 

![img_5.png](imagenes/img_5.png)

### Mal escrito

![img_3.png](imagenes/img_3.png)

### Mucho tiempo de espera

![img_4.png](imagenes/img_4.png)

## Declaración de uso de IA

Herramienta: Gemini.

Para qué se usó: Revisión de sintaxis, búsqueda de URLs de prueba (httpbin.org).

