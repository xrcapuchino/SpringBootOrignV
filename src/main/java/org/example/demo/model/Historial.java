package org.example.demo.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder // <--- ¡ESTA ES LA CLAVE! Habilita .builder()
@NoArgsConstructor // Necesario para JPA (Base de datos)
@AllArgsConstructor // Necesario para que @Builder funcione
@Entity
@Table(name = "Historial")
public class Historial {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idHistorial;

    @Column(name = "fechapago")
    private LocalDate fechapago;

    @Column(name = "pago")
    private Double pago;

    // Relaciones
    @ManyToOne
    @JoinColumn(name = "Usuario_idUsuario")
    private Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "Servicio_idServicios")
    private Servicio servicio;

    @ManyToOne
    @JoinColumn(name = "Curso_idCurso")
    private Curso curso;
}