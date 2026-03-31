package com.stark;

import com.stark.config.StarWarsConfig;
import io.netty.handler.codec.http.HttpStatusClass;
import jakarta.inject.Inject;
import jakarta.json.Json;
import jakarta.json.JsonArrayBuilder;
import jakarta.json.JsonObject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.faulttolerance.CircuitBreaker;
import org.eclipse.microprofile.faulttolerance.Fallback;
import org.eclipse.microprofile.faulttolerance.Timeout;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import java.time.temporal.ChronoUnit;

@RegisterRestClient(baseUri = "https://swapi.info/api")
@Produces(MediaType.APPLICATION_JSON)
@Timeout(unit = ChronoUnit.MILLIS, value = 5000)
public interface StarWarsService {

//    @Inject
//    StarWarsConfig swConfig();

    public static final String MSG_ERROR = "getStarWarsFallBack";

    @GET
    @Fallback(fallbackMethod = "getStarWarsFallBack")
    @CircuitBreaker(
            requestVolumeThreshold = 2, // QTDE de requisićões para checagem
            failureRatio = 0.5F, //% De falhas para fechar o circuit break
            delay = 3000, // Tempo para validar se o servićo retornou
            successThreshold = 2 // REQ Necessárias para abrir o circuit breaker
    )
    @Path("/films")
    String getFilms();

    @GET
    @Path("/people")
    String getPeople();

//    @GET
//    @PathParam("/people/{id}")
//    String getPeople();

    @GET
    @Path("/planets")
    String getPlanets();

    @GET
    @Path("/species")
    String getSpecies();

    @GET
    @Path("/vehicles")
    String getVehicles();

    @GET
    @Path("/starships")
    String getStarShips();

    default String getStarWarsFallBack() {

        final JsonObject jsonObject = Json.createObjectBuilder()
                .add("status", HttpStatusClass.SERVER_ERROR.name())
                .add("code", HttpStatusClass.SERVER_ERROR.ordinal())
                .add("erros", Json.createArrayBuilder()
                        .add("Timeout ao integrar-se com a Api Star Wars")
                .build())
                .build();

        return jsonObject.toString();
    }
}
