package org.example.demo.repository;

import org.example.demo.model.Mensaje;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MensajeRepository extends JpaRepository<Mensaje, Integer> {

    // CORRECCIÓN: Cambiamos 'm.fecha' por 'm.fechaEnvio' en el ORDER BY
    @Query("SELECT m FROM Mensaje m WHERE " +
            "(m.remitente.idUsuario = :u1 AND m.destinatario.idUsuario = :u2) OR " +
            "(m.remitente.idUsuario = :u2 AND m.destinatario.idUsuario = :u1) " +
            "ORDER BY m.fechaEnvio ASC")
    List<Mensaje> findChatHistory(@Param("u1") Integer u1, @Param("u2") Integer u2);

    // CORRECCIÓN: Cambiamos 'm.fecha' por 'm.fechaEnvio'
    // Esta consulta trae los mensajes donde participo
    @Query("SELECT m FROM Mensaje m WHERE " +
            "m.remitente.idUsuario = :miId OR m.destinatario.idUsuario = :miId " +
            "ORDER BY m.fechaEnvio DESC")
    List<Mensaje> findRecentChats(@Param("miId") Integer miId);
}