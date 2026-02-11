package com.alura.forohub.domain.respuesta;

import com.alura.forohub.domain.topico.Topico;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RespuestaRepository extends JpaRepository<Respuesta, Long> {
}
