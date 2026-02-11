package org.acme;

import io.quarkus.runtime.StartupEvent;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;
import org.eclipse.microprofile.rest.client.inject.RestClient;

public class Startup {

    @Inject
    @RestClient
    HelloClient client;

    void onStart(@Observes StartupEvent ev) {
        System.out.println(client.hello());
    }
}
