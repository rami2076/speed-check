package org.example

import jakarta.ws.rs.GET
import jakarta.ws.rs.Path
import jakarta.ws.rs.Produces
import jakarta.ws.rs.core.MediaType
import org.eclipse.microprofile.rest.client.RestClientBuilder
import java.net.URI
import kotlin.jvm.java

@Path("/hello")
class ExampleResource {

    @GET()
    @Produces(MediaType.TEXT_PLAIN)
    fun hello() = "Hello from Quarkus REST"
}

@Path("/speed")
class Speed {
    private val baseUrl = "localhost:18080"
    private val newsService = RestClientBuilder.newBuilder().baseUri(URI.create(baseUrl)).build(ApiClient::class.java)


    @GET()
    @Produces(MediaType.TEXT_PLAIN)
    fun speed(): String {
        return newsService.get()
    }
}


interface ApiClient {
    @GET
    @Path("/speedtest")
    fun get(): String
}
