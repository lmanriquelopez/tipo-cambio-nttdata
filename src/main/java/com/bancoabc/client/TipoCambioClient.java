package com.bancoabc.client;


import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

@RegisterRestClient(configKey = "tipo-cambio-api")
public interface TipoCambioClient {
    @GET
    @Path("/today.json")
    @Produces(MediaType.APPLICATION_JSON)
    String getTodayRate();

}
