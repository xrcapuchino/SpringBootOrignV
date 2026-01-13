package org.example.demo.service.impl;

import lombok.AllArgsConstructor;
import org.example.demo.model.Agenda;
import org.example.demo.repository.AgendaRepository;
import org.example.demo.service.AgendaService;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class AgendaServiceImpl implements AgendaService {
    private final AgendaRepository repo;
    @Override
    public List<Agenda> getAll(){
        return repo.findAll();
    }
    @Override
    public Agenda getById(Integer id){
        return repo.findById(id).orElse(null);
    }
    @Override
    public Agenda save(Agenda a){
        return repo.save(a);
    }
    @Override
    public void delete(Integer id){
        repo.deleteById(id);
    }
    @Override
    public Agenda update(Integer id, Agenda a){
        Agenda x = repo.findById(id).orElse(null);
        if (x != null) {
            x.setFecha(a.getFecha());
            x.setHora(a.getHora());
            x.setEstado(a.getEstado());
            if(a.getAlumno() != null) {
                x.setAlumno(a.getAlumno());
            }
            if(a.getProfesor() != null) {
                x.setProfesor(a.getProfesor());
            }
            return repo.save(x);
        }
        return null;
    }
}