package com.bancoabc.model;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;

import java.time.LocalDate;

@Entity
public class Consulta  extends PanacheEntity {
    public String dni;
    public LocalDate fechaConsulta;
}
