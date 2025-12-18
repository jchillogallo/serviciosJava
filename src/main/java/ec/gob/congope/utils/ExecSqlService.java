import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;
import ec.gob.congope.model.ApiResponse;

import java.util.List;
import java.util.Map;

@Service
public class ExecSqlService {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public <T> ApiResponse<List<T>> cargarDatosModel(String sql, Class<T> modelClass) {
        try {
            List<T> result = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(modelClass));
            if (result.isEmpty()) {
                return new ApiResponse<>(false, "No existen registros", null);
            }
            return new ApiResponse<>(true, "Success", result);
        } catch (Exception e) {
            return new ApiResponse<>(false, "Error: " + e.getMessage(), null);
        }
    }

    public ApiResponse<List<Map<String, Object>>> cargarDatosJson(String sql) {
        try {
            List<Map<String, Object>> rows = jdbcTemplate.queryForList(sql);
            if (rows.isEmpty()) {
                return new ApiResponse<>(false, "Error: No existen registros", List.of());
            }
            return new ApiResponse<>(true, "Success", rows);
        } catch (Exception e) {
            return new ApiResponse<>(false, "Error: " + e.getMessage(), null);
        }
    }

    public ApiResponse<Void> ejecutarQuery(String sql) {
        try {
            int rowsAffected = jdbcTemplate.update(sql);
            if (rowsAffected > 0) {
                return new ApiResponse<>(true, "Se guardaron correctamente " + rowsAffected + " registros.", null);
            } else {
                return new ApiResponse<>(false, "Error: La actualización no afectó ninguna fila.", null);
            }
        } catch (Exception e) {
            return new ApiResponse<>(false, "Error: " + e.getMessage(), null);
        }
    }
}
