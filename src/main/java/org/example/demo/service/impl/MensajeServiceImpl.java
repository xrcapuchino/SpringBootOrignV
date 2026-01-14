package org.example.demo.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.demo.model.Mensaje;
import org.example.demo.repository.MensajeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime; // <--- USAR ESTE IMPORT
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class MensajeServiceImpl {

    private final MensajeRepository repo;

    public Mensaje enviar(Mensaje m) {
        // CORRECCIÓN: Usamos setFechaEnvio y LocalDateTime
        if (m.getFechaEnvio() == null) {
            m.setFechaEnvio(LocalDateTime.now());
        }
        return repo.save(m);
    }

    @Transactional(readOnly = true)
    public List<Mensaje> obtenerConversacion(Integer user1, Integer user2) {
        return repo.findChatHistory(user1, user2);
    }

    @Transactional(readOnly = true)
    public List<Mensaje> obtenerBandeja(Integer miId) {
        return repo.findRecentChats(miId);
    }
}