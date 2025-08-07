package com.bancoabc.service;

import com.bancoabc.client.TipoCambioClient;
import com.bancoabc.dto.ExchangeResponse;
import com.bancoabc.model.Consulta;
import com.bancoabc.repository.ConsultaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.json.Json;
import jakarta.json.JsonObject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import java.io.StringReader;
import java.time.LocalDate;

@ApplicationScoped
public class ExchangeService {

    @Inject
    ConsultaRepository repository;

    @Inject
    @RestClient
    TipoCambioClient client;

    @Transactional
    public Response consultar(String dni) {
        try {
        if (!dni.matches("\\d{8}")) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("El DNI debe tener exactamente 8 dígitos numéricos").build();
        }
        if(repository.countByDni(dni)>=10){
            return Response.status(Response.Status.TOO_MANY_REQUESTS)
                    .entity("Has excedido el número de 10 consultas permitidas por día")
                    .build();
        }
        String apiResponse = client.getTodayRate();
        // Convertir respuesta externa a JSON
        JsonObject json = Json.createReader(new StringReader(apiResponse)).readObject();
        Consulta consulta=new Consulta();
        consulta.dni = dni;
        consulta.fechaConsulta= LocalDate.now();
        repository.persist(consulta);
        //Dto de respuesta
        ExchangeResponse response = new ExchangeResponse(
                dni,
                json.getString("fecha"),
                json.getJsonNumber("sunat").doubleValue(),
                json.getJsonNumber("compra").doubleValue(),
                json.getJsonNumber("venta").doubleValue(),
                "Consulta exitosa"
        );
        return Response.ok(response).build();
        } catch (Exception e) {
            // Log opcional
            e.printStackTrace();
            return Response.status(Response.Status.BAD_GATEWAY)
                    .entity("Error al consultar el tipo de cambio: " + e.getMessage())
                    .build();
    }
    }
}
