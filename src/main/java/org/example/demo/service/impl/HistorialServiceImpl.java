package org.example.demo.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.demo.model.Historial;
import org.example.demo.repository.HistorialRepository;
import org.example.demo.service.HistorialService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class HistorialServiceImpl implements HistorialService {

    private final HistorialRepository repo;

    @Override
    @Transactional(readOnly = true)
    public List<Historial> getAll() { // Cambiado de getAllDto a getAll
        return repo.findAll(); // Devolvemos la entidad pura
    }

    @Override
    @Transactional(readOnly = true)
    public Historial getById(Integer id) { // Devolvemos Historial
        return repo.findById(id).orElse(null);
    }

    // Este método lo agregamos nuevo porque lo pide la interfaz para filtrar
    @Override
    @Transactional(readOnly = true)
    public List<Historial> getByUsuario(Integer usuarioId) {
        // Asegúrate de tener este método en tu HistorialRepository o usa un filtro stream aquí
        return repo.findAll().stream()
                .filter(h -> h.getUsuario() != null && h.getUsuario().getIdUsuario().equals(usuarioId))
                .toList();
        // O si tienes el método en repo: return repo.findByUsuario_IdUsuario(usuarioId);
    }

    @Override
    public Historial save(Historial historial) {
        return repo.save(historial);
    }

    @Override
    public Historial update(Integer id, Historial historial) {
        if (repo.existsById(id)) {
            historial.setIdHistorial(id);
            return repo.save(historial);
        }
        return null;
    }

    @Override
    public void delete(Integer id) {
        repo.deleteById(id);
    }
}