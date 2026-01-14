package org.example.demo.repository;

import org.example.demo.model.Mensaje;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface MensajeRepository extends JpaRepository<Mensaje, Integer> {

    // Obtener conversación entre dos usuarios ordenados por fecha
    @Query("SELECT m FROM Mensaje m WHERE (m.remitente.idUsuario = :u1 AND m.destinatario.idUsuario = :u2) OR (m.remitente.idUsuario = :u2 AND m.destinatario.idUsuario = :u1) ORDER BY m.fecha ASC")
    List<Mensaje> findChatHistory(@Param("u1") Integer usuario1, @Param("u2") Integer usuario2);

    // Obtener lista de usuarios con los que he hablado (Bandeja de entrada)
    @Query("SELECT DISTINCT m FROM Mensaje m WHERE m.remitente.idUsuario = :miId OR m.destinatario.idUsuario = :miId ORDER BY m.fecha DESC")
    List<Mensaje> findRecentChats(@Param("miId") Integer miId);
}