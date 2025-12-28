package com.example.service;

import com.example.client.TimeOfDayClient;
import com.example.model.GreetingResponse;
import io.opentelemetry.api.trace.Span;
import io.opentelemetry.api.trace.StatusCode;
import io.opentelemetry.instrumentation.annotations.WithSpan;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import org.jboss.logging.Logger;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class GreetingService {

    private static final Logger LOG = Logger.getLogger(GreetingService.class);

    @Inject
    @RestClient
    TimeOfDayClient timeOfDayClient;

    @WithSpan
    public GreetingResponse greet(String name) {
        LOG.infof("Erstelle Gruß für: %s", name);

        Span currentSpan = Span.current();
        currentSpan.setAttribute("user.name", name);
        currentSpan.setAttribute("service", "greeting");

        String timeOfDay;
        try {
            LOG.debug("Rufe TimeOfDay API auf");
            timeOfDay = timeOfDayClient.getTimeOfDay();
            LOG.debugf("TimeOfDay API Antwort: %s", timeOfDay);

            currentSpan.setAttribute("timeofday.result", timeOfDay);
        } catch (Exception e) {
            LOG.error("Fehler beim Abrufen der Tageszeit", e);
            currentSpan.setStatus(StatusCode.ERROR, "Fehler beim TimeOfDay API-Aufruf");
            currentSpan.recordException(e);
            timeOfDay = "Tag";
        }

        String greeting = String.format("Guten %s, %s!", timeOfDay, name);
        LOG.infof("Gruß erstellt: %s", greeting);

        return new GreetingResponse(greeting, timeOfDay);
    }
}
