package com.stark.config;

import com.stark.StarWarsService;
import org.eclipse.microprofile.health.HealthCheck;
import org.eclipse.microprofile.health.HealthCheckResponse;
import org.eclipse.microprofile.health.Readiness;
import org.eclipse.microprofile.rest.client.inject.RestClient;

@Readiness
public class ReadinessConfig implements HealthCheck {

    @RestClient
    StarWarsService starWarsService;

    @Override
    public HealthCheckResponse call() {

        if (starWarsService.getFilms().contains("erros"))
           return HealthCheckResponse.down("Readiness");
        else return HealthCheckResponse.up("Readiness");
    }
}
