package com.alura.forohub.domain.topico;

import com.alura.forohub.domain.curso.Curso;
import com.alura.forohub.domain.curso.CursoRepository;
import com.alura.forohub.domain.usuario.Usuario;
import com.alura.forohub.domain.usuario.UsuarioRepository;
import com.alura.forohub.infra.exception.RecursoNoEncontradoException;
import com.alura.forohub.infra.exception.ReglaDeNegocioException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import org.springframework.data.domain.Pageable;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class TopicoService {

    @Autowired
    private final TopicoRepository topicoRepository;
    @Autowired
    private final UsuarioRepository usuarioRepository;
    @Autowired
    private final CursoRepository cursoRepository;

    private TopicoRepository repository;


    public TopicoService(TopicoRepository topicoRepository,
                         UsuarioRepository usuarioRepository,
                         CursoRepository cursoRepository){

        this.topicoRepository = topicoRepository;
        this.usuarioRepository = usuarioRepository;
        this.cursoRepository = cursoRepository;
    }

    // =======================================
    // CREAR TOPICO
    // =======================================

    @Transactional
    public DatosDetalleTopico crearTopico(DatosRegistroTopico datos){

        if (topicoRepository.existsByTituloAndMensaje(datos.titulo(), datos.mensaje())){
            throw new ReglaDeNegocioException("Ya existe un topico con el mismo titulo y mensaje");
        }

        Usuario autor = usuarioRepository.findById(datos.cursoId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Autor no encontrado"));

        Curso curso = cursoRepository.findById(datos.cursoId())
                .orElseThrow(() -> new RuntimeException("Curso no encontrado"));

        Topico topico = new Topico(
                datos.titulo(),
                datos.mensaje(),
                LocalDateTime.now(),
                EstadoTopico.ABIERTO,
                autor,
                curso
        );

        topicoRepository.save(topico);

        return convertirADetalle(topico);
    }

    // ============================================
    // LISTAR
    // ============================================

    @Transactional
    public List<DatosListadoTopico> listar() {
        return topicoRepository.findAll()
                .stream()
                .map(this::convertirAListado)
                .collect(Collectors.toList());
    }

    // ===============================
    // DETALLAR
    // ===============================

    @Transactional
    public DatosDetalleTopico detallar(Long id) {
        Topico topico = topicoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tópico no encontrado"));

        return convertirADetalle(topico);
    }

    // =============================================
    // ACTUALIZAR
    // =============================================

    @Transactional
    public DatosDetalleTopico actualizar(Long id, DatosActualizacionTopico datos){

        Topico topico = topicoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Topico no encontrado"));

        if(topicoRepository.existsByTituloAndMensaje(datos.titulo(), datos.mensaje())){
            throw new RuntimeException("Ya existe un topico con el mismo titulo y mensaje");
        }

        topico.setTitulo(datos.titulo());
        topico.setMensaje(datos.mensaje());

        return convertirADetalle(topico);
    }

    // ===============================
    // ELIMINAR
    // ===============================

    @Transactional
    public void eliminar(Long id) {
        if (!topicoRepository.existsById(id)) {
            throw new RuntimeException("Tópico no encontrado");
        }

        topicoRepository.deleteById(id);
    }

    // ===============================
    // MAPPERS PRIVADOS
    // ===============================

    private DatosListadoTopico convertirAListado(Topico topico) {
        return new DatosListadoTopico(
                topico.getId(),
                topico.getTitulo(),
                topico.getMensaje(),
                topico.getFechaCreacion(),
                topico.getStatus(),
                topico.getAutor().getNombre(),
                topico.getCurso().getNombre()
        );
    }

    private DatosDetalleTopico convertirADetalle(Topico topico) {
        return new DatosDetalleTopico(
                topico.getId(),
                topico.getTitulo(),
                topico.getMensaje(),
                topico.getFechaCreacion(),
                topico.getStatus(),
                topico.getAutor().getNombre(),
                topico.getCurso().getNombre()
        );
    }
}





