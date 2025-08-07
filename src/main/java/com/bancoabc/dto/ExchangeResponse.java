package com.bancoabc.dto;

public class ExchangeResponse {
    public String dni;
    public String fecha;
    public double sunat;
    public double compra;
    public double venta;
    public String mensaje;

    public ExchangeResponse(String dni, String fecha, double sunat, double compra, double venta, String mensaje) {
        this.dni = dni;
        this.fecha = fecha;
        this.sunat = sunat;
        this.compra = compra;
        this.venta = venta;
        this.mensaje = mensaje;
    }
}
