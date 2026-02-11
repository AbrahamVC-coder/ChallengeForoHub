package com.alura.forohub.domain.topico;

import java.time.LocalDateTime;

public record DatosListadoTopico(

        Long id,
        String titulo,
        String mensaje,
        LocalDateTime fechaCreacion,
        EstadoTopico status,
        String autor,
        String curso
) {
}
