package org.example.demo.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioDto {
    // CAMBIO: De 'id' a 'idUsuario' para que coincida con el Controller
    private Integer idUsuario;

    private String user;
    private String nombre;
    private String apellido;
    private String password;
    private String correo;
    private String telefono;
    private String rol;
}