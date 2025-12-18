package ec.gob.congope.model;
import lombok.Data;

@Data
public class ApiResponse<T> {
    private boolean success;
    private String message;
    private T result;

    public ApiResponse(boolean success, String message, T result) {
        this.success = success;
        this.message = message;
        this.result = result;
    }

    // Método estático para respuesta OK

    public static <T> ApiResponse<T> ok(T result, String message) {
        return new ApiResponse<>(true, message, result);
    }

    public static <T> ApiResponse<T> ok(T result) {
        return new ApiResponse<>(true, "Operación exitosa!!", result);
    }

    // Método estático para respuesta de error
    public static <T> ApiResponse<T> fail(String message) {
        return new ApiResponse<>(false, message, null);
    }

}

