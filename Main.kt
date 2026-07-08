import java.net.HttpURLConnection
import java.net.URL
import java.io.BufferedReader
import java.io.InputStreamReader

fun main() {
    // 1. Definimos la URL de la API externa
    val apiUrl = "https://jsonkeeper.com/b/MX0A"
    
    try {
        // 2. Establecemos la conexión
        val url = URL(apiUrl)
        val connection = url.openConnection() as HttpURLConnection
        connection.requestMethod = "GET"
        
        // 3. Verificamos que la conexión sea exitosa (HTTP 200 OK)
        if (connection.responseCode == HttpURLConnection.HTTP_OK) {
            val reader = BufferedReader(InputStreamReader(connection.inputStream))
            val response = reader.readText()
            reader.close()
            
            // 4. Imprimimos el JSON obtenido por consola
            println("Conexión exitosa. Listado de productos obtenidos:")
            println("--------------------------------------------------")
            println(response)
            
        } else {
            println("Error al conectar con la API. Código de respuesta: ${connection.responseCode}")
        }
        
        connection.disconnect()
        
    } catch (e: Exception) {
        println("Ocurrió una excepción durante la ejecución: ${e.message}")
    }
}
