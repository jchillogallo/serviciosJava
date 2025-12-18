package ec.gob.congope.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;


@Data
public class LoginRequestDTO {
    @NotBlank(message = "Cédula/RUC es obligatorio")
    private String cedRuc;

    @NotBlank(message = "Contraseña es obligatoria")
    private String password;
}