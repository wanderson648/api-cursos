package br.com.wo.api_cursos.exceptions;

import java.io.Serial;
import java.io.Serializable;
import java.sql.Timestamp;
import java.util.List;

public record ErrorResponseDTO(
        int status,
        String message,
        Timestamp timestamp,
        String path,
        List<String> errors
) implements Serializable {
    @Serial
    private final static long serialVersionUID = 1L;
}
