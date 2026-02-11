package org.acme;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import org.eclipse.microprofile.rest.client.inject.RestClient;

@Path("/client")
public class HelloResource {
    @RestClient HelloClient client;

    @GET
    public String client(){
        return client.hello();
    }
}
