package com.stark.resource;

import jakarta.json.Json;
import jakarta.json.JsonArrayBuilder;
import jakarta.json.JsonObject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/unipds")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class StarkResource {

    @GET
    public String getResource() {
        //return " Hello from Quarkus REST ";
        return getJson();
    }

    private static String getJson () {

        JsonArrayBuilder telefonesArray = Json.createArrayBuilder()
                .add(Json.createObjectBuilder().add("tipo", "celular").add("numero", "9648-72055"))
                .add(Json.createObjectBuilder().add("tipo", "fixo").add("numero", "2462-1312"));


        JsonObject jsonObject = Json.createObjectBuilder()
                .add("cliente", "Kadu Stark")
                .add("endereco", Json.createObjectBuilder() // Objeto aninhado
                        .add("logradouro", "Avenida Paranapua")
                        .add("numero", 837))
                .add("telefones", telefonesArray) // Array aninhado
                .build();

        return jsonObject.toString();
    }
}
