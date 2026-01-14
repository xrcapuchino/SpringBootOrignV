package org.example.demo.service;

import org.example.demo.model.Historial;
import java.util.List;

public interface HistorialService {
    List<Historial> getAll();
    Historial getById(Integer id);
    List<Historial> getByUsuario(Integer usuarioId); // Método para filtrar por usuario
    Historial save(Historial historial);
    Historial update(Integer id, Historial historial);
    void delete(Integer id);
}