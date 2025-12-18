package ec.gob.congope.repository;

import com.fasterxml.jackson.databind.ObjectMapper;
import ec.gob.congope.model.ApiResponse;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementCreator;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.lang.reflect.Field;
import java.sql.*;
import java.util.*;

@Repository
public class ExecSql {

    private final JdbcTemplate jdbcTemplate;
    private final ObjectMapper objectMapper;

    public ExecSql(JdbcTemplate jdbcTemplate, ObjectMapper objectMapper) {
        this.jdbcTemplate = jdbcTemplate;
        this.objectMapper = objectMapper;
    }

   /* public <T> ApiResponse<List<T>> cargarDatosModel(String sql, Class<T> modelClass, Object... params) {
        try {
            List<T> resultList = jdbcTemplate.query(new PreparedStatementCreator() {
                @Override
                public PreparedStatement createPreparedStatement(Connection con) throws SQLException {
                    PreparedStatement ps = con.prepareStatement(sql);
                    for (int i = 0; i < params.length; i++) {
                        ps.setObject(i + 1, params[i]);
                    }
                    return ps;
                }
            }, rs -> {
                if (!rs.isBeforeFirst()) {
                    return new ArrayList<>(); // No hay registros
                }
                return JdbcDataUtils.dataReaderMapToList(rs, modelClass);
            });

            if (resultList.isEmpty()) {
                return new ApiResponse<>(false, "No existen registros", null);
            }

            return new ApiResponse<>(true, "Success", resultList);

        } catch (Exception e) {
            return new ApiResponse<>(false, "Error: " + e.getMessage(), null);
        }
    }
*/
    public ApiResponse<String> cargarDatosJson(String sql, Object[] params) {

        try {
            List<Map<String, Object>> rows = jdbcTemplate.queryForList(sql, params);
            if (rows.isEmpty()) {
                return ApiResponse.fail("No existen registros!!");
            }
            String json = objectMapper.writeValueAsString(rows);
            return ApiResponse.ok(json);

        } catch (Exception e) {
            return ApiResponse.fail( "Error: " + e.getMessage());
        }

    }



    public ApiResponse<Boolean> ejecutarQuery(String sql, Object[] params) {
        try {
            int affected = jdbcTemplate.update(sql, params);
            if (affected > 0) {
                return ApiResponse.ok(null,"Se guardaron correctamente " + affected + " registros.");
            } else {
                return ApiResponse.fail("La actualización no afectó ninguna fila.");
            }
        } catch (Exception e) {
            return ApiResponse.fail( "Error: " + e.getMessage());
        }
    }

    public Map<String, Object> ejecutarDelete(String sql, Object[] params) {
        try {
            Boolean deleted = jdbcTemplate.queryForObject(sql, params, Boolean.class);
            return respuesta(deleted != null && deleted,
                    deleted != null && deleted ? "Registro eliminado exitosamente" : "No se pudo eliminar el registro",
                    null);
        } catch (Exception e) {
            return respuesta(false, "Error: " + e.getMessage(), null);
        }
    }

    public static <T> List<T> dataReaderMapToList(ResultSet rs, Class<T> modelClass) throws SQLException {
        List<T> list = new ArrayList<>();

        // Obtener nombres de columnas
        int columnCount = rs.getMetaData().getColumnCount();
        List<String> columnNames = new ArrayList<>();
        for (int i = 1; i <= columnCount; i++) {
            columnNames.add(rs.getMetaData().getColumnName(i).toLowerCase());
        }

        // Obtener campos de la clase modelo
        Field[] fields = modelClass.getDeclaredFields();

        while (rs.next()) {
            try {
                T obj = modelClass.getDeclaredConstructor().newInstance();

                for (Field field : fields) {
                    field.setAccessible(true);
                    String fieldName = field.getName().toLowerCase();

                    if (columnNames.contains(fieldName)) {
                        Object value = rs.getObject(fieldName);

                        if (value != null) {
                            Class<?> targetType = field.getType();

                            if (targetType == String.class) {
                                field.set(obj, value.toString().trim());
                            } else if (targetType == Integer.class || targetType == int.class) {
                                field.set(obj, rs.getInt(fieldName));
                            } else if (targetType == Float.class || targetType == float.class) {
                                field.set(obj, rs.getFloat(fieldName));
                            } else if (targetType == java.util.Date.class) {
                                field.set(obj, rs.getTimestamp(fieldName));
                            } else {
                                field.set(obj, value);
                            }
                        } else {
                            field.set(obj, null);
                        }
                    }
                }
                list.add(obj);
            } catch (Exception e) {
                throw new SQLException("Error mapping row to " + modelClass.getSimpleName(), e);
            }
        }
        return list;
    }

    private Map<String, Object> respuesta(boolean success, String message, Object result) {
        Map<String, Object> response = new HashMap<>();
        response.put("success", success);
        response.put("message", message);
        response.put("result", result);
        return response;
    }
}