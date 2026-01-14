package org.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MensajeDto {
    private Integer idMensaje;
    private String contenido;
    private String fechaEnvio;
    private UsuarioDto remitente;
    private UsuarioDto destinatario;
}