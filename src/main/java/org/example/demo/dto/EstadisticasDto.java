package org.example.demo.dto;

import lombok.Data;

@Data
public class EstadisticasDto {
    private Double totalGanancias;
    private Integer cantidadVentas;
    private Integer cursosVendidos;
    private Integer clasesVendidas;

    // Constructor simple
    public EstadisticasDto(Double totalGanancias, Integer cantidadVentas, Integer cursosVendidos, Integer clasesVendidas) {
        this.totalGanancias = totalGanancias;
        this.cantidadVentas = cantidadVentas;
        this.cursosVendidos = cursosVendidos;
        this.clasesVendidas = clasesVendidas;
    }
}