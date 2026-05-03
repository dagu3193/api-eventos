package com.diego.eventos.service;

import com.diego.eventos.model.Evento;
import com.diego.eventos.repository.EventoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EventoService {

    private final EventoRepository eventoRepository;

    @Autowired
    public EventoService(EventoRepository eventoRepository) {
        this.eventoRepository = eventoRepository;
    }

    public List<Evento> listarTodos() {
        return eventoRepository.findAll();
    }

    public Optional<Evento> obtenerPorId(Long id) {
        return eventoRepository.findById(id);
    }

    public Evento guardar(Evento evento) {
        return eventoRepository.save(evento);
    }

    public Optional<Evento> actualizar(Long id, Evento eventoDetalles) {
        return eventoRepository.findById(id).map(evento -> {
            evento.setNombre(eventoDetalles.getNombre());
            evento.setFecha(eventoDetalles.getFecha());
            evento.setLugar(eventoDetalles.getLugar());
            return eventoRepository.save(evento);
        });
    }

    public boolean eliminar(Long id) {
        if (eventoRepository.existsById(id)) {
            eventoRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
