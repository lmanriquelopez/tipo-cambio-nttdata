package com.bancoabc.repository;

import com.bancoabc.model.Consulta;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import java.time.LocalDate;

@ApplicationScoped
public class ConsultaRepository implements PanacheRepository<Consulta> {
    public long countByDni(String dni) {
        return count("dni =?1 and fechaConsulta = ?2", dni, LocalDate.now());
    }
}
