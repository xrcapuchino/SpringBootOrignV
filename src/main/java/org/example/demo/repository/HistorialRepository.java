package org.example.demo.repository;

import org.example.demo.model.Historial;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface HistorialRepository extends JpaRepository<Historial, Integer> {

    // Para ver mis compras (Alumno)
    List<Historial> findByUsuario_IdUsuario(Integer usuarioId);

    // Para ver mis ventas (Profesor) - NECESARIO PARA ESTADÍSTICAS
    @Query("SELECT h FROM Historial h " +
            "LEFT JOIN h.curso c " +
            "LEFT JOIN h.servicio s " +
            "WHERE c.usuario.idUsuario = :id OR s.usuario.idUsuario = :id")
    List<Historial> findVentasByVendedor(@Param("id") Integer id);
}