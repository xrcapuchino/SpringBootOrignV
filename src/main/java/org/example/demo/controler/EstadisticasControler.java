package org.example.demo.controler;

import lombok.RequiredArgsConstructor;
import org.example.demo.dto.EstadisticasDto;
import org.example.demo.model.Historial;
import org.example.demo.repository.HistorialRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/estadisticas")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class EstadisticasControler {

    private final HistorialRepository historialRepo;

    @GetMapping("/{usuarioId}")
    public EstadisticasDto obtenerEstadisticas(@PathVariable Integer usuarioId) {
        // Usamos la consulta personalizada que definiremos en el repositorio
        List<Historial> ventas = historialRepo.findVentasByVendedor(usuarioId);

        double ganancias = 0.0;
        int total = ventas.size();
        int cursos = 0;
        int clases = 0;

        for (Historial h : ventas) {
            ganancias += h.getPago();
            if (h.getCurso() != null) {
                cursos++;
            } else if (h.getServicio() != null) {
                clases++;
            }
        }

        return new EstadisticasDto(ganancias, total, cursos, clases);
    }
}