package org.example.demo.service.impl;

import lombok.AllArgsConstructor;
import org.example.demo.model.Curso;
import org.example.demo.model.OpinionesCurso;
import org.example.demo.repository.CursoRepository;
import org.example.demo.repository.OpinionesCursoRepository;
import org.example.demo.service.OpinionesCursoService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@AllArgsConstructor
public class OpinionesCursoServiceImpl implements OpinionesCursoService {

    private final OpinionesCursoRepository repo;
    private final CursoRepository cursoRepo; // <--- Necesario para guardar el promedio en el Curso

    @Override
    public List<OpinionesCurso> getAll() {
        return repo.findAll();
    }

    @Override
    public OpinionesCurso getById(Integer id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    @Transactional // Importante para que todo se guarde junto
    public OpinionesCurso save(OpinionesCurso opinion) {
        // 1. Guardamos la opinión nueva
        OpinionesCurso saved = repo.save(opinion);

        // 2. Recalculamos el promedio y actualizamos el Curso
        if (saved.getCurso() != null) {
            actualizarPromedioCurso(saved.getCurso().getIdCurso());
        }

        return saved;
    }

    @Override
    @Transactional
    public OpinionesCurso update(Integer id, OpinionesCurso opinion) {
        OpinionesCurso db = repo.findById(id).orElse(null);
        if (db == null) return null;

        db.setComentOps(opinion.getComentOps());
        db.setCalOps(opinion.getCalOps());
        OpinionesCurso saved = repo.save(db);

        // Recalcular también al editar
        if (saved.getCurso() != null) {
            actualizarPromedioCurso(saved.getCurso().getIdCurso());
        }

        return saved;
    }

    @Override
    @Transactional
    public void delete(Integer id) {
        OpinionesCurso db = repo.findById(id).orElse(null);
        if (db != null) {
            Integer cursoId = db.getCurso().getIdCurso();
            repo.deleteById(id);
            // Recalcular al borrar (por si borran una calificación mala/buena)
            actualizarPromedioCurso(cursoId);
        }
    }

    @Override
    public List<OpinionesCurso> findByCurso(Integer cursoId) {
        return repo.findByCurso_IdCurso(cursoId);
    }

    // --- LÓGICA MATEMÁTICA ---
    private void actualizarPromedioCurso(Integer cursoId) {
        // 1. Traer todas las opiniones de este curso
        List<OpinionesCurso> opiniones = repo.findByCurso_IdCurso(cursoId);

        if (opiniones == null || opiniones.isEmpty()) {
            return;
        }

        // 2. Sumar calificaciones
        double suma = 0;
        for (OpinionesCurso op : opiniones) {
            suma += op.getCalOps();
        }

        // 3. Calcular promedio
        double promedio = suma / opiniones.size();

        // 4. Redondear a 1 decimal (Ej: 4.6666 -> 4.7)
        double promedioRedondeado = Math.round(promedio * 10.0) / 10.0;

        // 5. Guardar en la tabla Curso
        Curso curso = cursoRepo.findById(cursoId).orElse(null);
        if (curso != null) {
            curso.setCalfCur(String.valueOf(promedioRedondeado)); // Convertimos a String
            cursoRepo.save(curso);
        }
    }
}