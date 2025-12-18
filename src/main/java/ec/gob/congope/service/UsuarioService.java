package ec.gob.congope.service;

import java.util.Optional;
import ec.gob.congope.model.Usuario;
import ec.gob.congope.model.ApiResponse;
import ec.gob.congope.repository.*;
import ec.gob.congope.dto.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.beans.BeanUtils;
import org.modelmapper.ModelMapper;

import java.util.List;

@Service
public class UsuarioService {

    private final ExecSql execSql;
    private final JdbcTemplate jdbcTemplate;
    private final ModelMapper modelMapper;

    @Autowired
    private UsuarioRepository usuarioRepository;
    public UsuarioService(ExecSql execSql, JdbcTemplate jdbcTemplate, ModelMapper modelMapper) {
        this.execSql = execSql;
        this.jdbcTemplate = jdbcTemplate;
        this.modelMapper = modelMapper;
    }
    // CREATE
    public Usuario crearUsuario(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }

    // READ
    public ApiResponse<List<Usuario>> listarUsuarios() {
        return ApiResponse.ok(usuarioRepository.findAll());
    }

    public Usuario buscarPorId(Integer codUsu) {
        return usuarioRepository.findById(codUsu)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
    }

    public List<Usuario> buscarPorNombUsu(String Nombre) {
        return usuarioRepository.findByNombreUsuarioContainingIgnoreCase(Nombre);
    }

    // UPDATE
    public ApiResponse<Usuario> actualizarUsuario(Integer codUsu, Usuario usuarioActualizado) {
        try {
            Usuario usuario = usuarioRepository.findById(codUsu)
                    .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
            BeanUtils.copyProperties(usuarioActualizado, usuario, "codUsu");
            Usuario actualizado = usuarioRepository.save(usuario);
            return ApiResponse.ok(actualizado, "La actualización se realizó exitosamente.");

        } catch (Exception e) {
            return ApiResponse.fail("Error: " + e.getMessage());
        }
    }

    // DELETE
    public void eliminarUsuario(Integer codUsu) {
        usuarioRepository.deleteById(codUsu);
    }

    public ApiResponse<String> listarUsuariosProcedure() {
        // Para consulta simple
        String sql = "SELECT * FROM sps_listarUsuarios();";

        // O si necesitas parámetros:
        // String sql = "SELECT * FROM sps_listarUsuarios(?, ?)";
        // Object[] params = new Object[]{param1, param2};

        return execSql.cargarDatosJson(sql, new Object[]{});
    }


    public ApiResponse<UsuarioInfoBasicaDTO> consultarUsuarioPorCredenciales(String cedRuc, String rawPassword) {
        // 1. Cambia el repositorio para usar Optional
        Optional<Usuario> usuarioOpt = usuarioRepository.findBycedrucAndPassword(cedRuc, rawPassword);

        // 2. Si no se encuentra, devolver respuesta de fallo
        if (usuarioOpt.isEmpty()) {
            return ApiResponse.fail("Credenciales incorrectas");
        }

        // 3. Mapear el usuario encontrado al DTO
        UsuarioInfoBasicaDTO usuarioDTO = modelMapper.map(usuarioOpt.get(), UsuarioInfoBasicaDTO.class);

        return ApiResponse.ok(usuarioDTO);
    }

}