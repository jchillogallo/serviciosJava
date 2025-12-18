package ec.gob.congope.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;

@Data
public class UsuarioInfoBasicaDTO {
    private int codUsu;
    private String nombreUsuario;;
    private String descripcion;
}