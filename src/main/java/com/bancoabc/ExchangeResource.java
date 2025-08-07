package com.bancoabc;

import com.bancoabc.repository.ConsultaRepository;
import com.bancoabc.service.ExchangeService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/exchange")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ExchangeResource {


     @Inject
     ExchangeService exchangeService;

    @Inject
    ConsultaRepository repository;

    @GET
    public Response getTipoCambio(@QueryParam("dni") String dni) {
        if(dni == null || dni.isBlank()) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("El parámetro 'dni' es obligatorio")
                    .build();
    }
       return exchangeService.consultar(dni);


    }
    @GET
    @Path("/consultas")
    public Response listarConsultas() {
        return Response.ok(repository.listAll()).build();
    }
}
