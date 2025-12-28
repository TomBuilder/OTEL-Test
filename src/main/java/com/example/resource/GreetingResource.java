package com.example.resource;

import com.example.model.GreetingRequest;
import com.example.model.GreetingResponse;
import com.example.service.GreetingService;
import org.jboss.logging.Logger;

import jakarta.inject.Inject;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.core.MediaType;

@Path("/api/greet")
public class GreetingResource {

    private static final Logger LOG = Logger.getLogger(GreetingResource.class);

    @Inject
    GreetingService greetingService;

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public GreetingResponse greet(GreetingRequest request) {
        LOG.infof("Greeting API aufgerufen mit Name: %s", request.getName());

        if (request.getName() == null || request.getName().trim().isEmpty()) {
            LOG.warn("Leerer Name übermittelt");
            return new GreetingResponse("Bitte gib einen Namen ein!", "");
        }

        GreetingResponse response = greetingService.greet(request.getName());
        LOG.infof("Sende Antwort: %s", response.getMessage());

        return response;
    }
}
