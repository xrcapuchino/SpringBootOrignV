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
    public List<Historial> getAll() {
        return repo.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Historial getById(Integer id) {
        return repo.findById(id).orElse(null);
    }

    // CAMBIO: Usamos el método nativo del repositorio en lugar de filtrar en memoria
    @Override
    @Transactional(readOnly = true)
    public List<Historial> getByUsuario(Integer usuarioId) {
        return repo.findByUsuario_IdUsuario(usuarioId);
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