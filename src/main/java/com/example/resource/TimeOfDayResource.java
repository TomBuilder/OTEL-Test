package com.example.resource;

import io.opentelemetry.api.trace.Span;
import io.opentelemetry.api.trace.Tracer;
import io.opentelemetry.instrumentation.annotations.WithSpan;
import org.jboss.logging.Logger;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import java.time.LocalTime;

@Path("/api/timeofday")
public class TimeOfDayResource {

    private static final Logger LOG = Logger.getLogger(TimeOfDayResource.class);

    @Inject
    Tracer tracer;

    @GET
    @Produces(MediaType.TEXT_PLAIN)
    @WithSpan
    public String getTimeOfDay() {
        LOG.info("TimeOfDay API aufgerufen");

        Span.current().setAttribute("service", "timeofday");

        LocalTime now = LocalTime.now();
        int hour = now.getHour();

        String timeOfDay;
        if (hour >= 5 && hour < 12) {
            timeOfDay = "Morgen";
        } else if (hour >= 12 && hour < 18) {
            timeOfDay = "Nachmittag";
        } else if (hour >= 18 && hour < 22) {
            timeOfDay = "Abend";
        } else {
            timeOfDay = "Nacht";
        }

        LOG.debugf("Tageszeit ermittelt: %s (Stunde: %d)", timeOfDay, hour);

        return timeOfDay;
    }
}
