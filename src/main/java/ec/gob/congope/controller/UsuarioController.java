package ec.gob.congope.controller;

import ec.gob.congope.model.ApiResponse;
import ec.gob.congope.model.Usuario;
import ec.gob.congope.service.UsuarioService;
import ec.gob.congope.dto.*;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @PostMapping
    public ResponseEntity<Usuario> crearUsuario(@RequestBody Usuario usuario) {
        return ResponseEntity.ok(usuarioService.crearUsuario(usuario));
    }

    @GetMapping
    public ResponseEntity <ApiResponse<List<Usuario>>> listarUsuarios() {
        return ResponseEntity.ok(usuarioService.listarUsuarios());
    }

    @GetMapping("/{codUsu}")
    public ResponseEntity<Usuario> buscarPorId(@PathVariable Integer codUsu) {
        return ResponseEntity.ok(usuarioService.buscarPorId(codUsu));
    }

    @GetMapping("/nombre/{nombUsu}")
    public ResponseEntity<List<Usuario>> buscarPorNombUsu(@PathVariable String nombUsu) {
        return ResponseEntity.ok(usuarioService.buscarPorNombUsu(nombUsu));
    }

    @PatchMapping("/{codUsu}")
    public ResponseEntity<ApiResponse<Usuario>> actualizarUsuario(
            @PathVariable Integer codUsu,
            @RequestBody Usuario usuario) {

        if (!codUsu.equals(usuario.getCodUsu()))
        {
            return ResponseEntity.badRequest().body(ApiResponse.fail("El Id y el CodUsu no coinciden"));
        }

        return ResponseEntity.ok(usuarioService.actualizarUsuario(codUsu, usuario));
    }

    @DeleteMapping("/{codUsu}")
    public ResponseEntity<Void> eliminarUsuario(@PathVariable Integer codUsu) {
        usuarioService.eliminarUsuario(codUsu);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/SelectProcedure")
    public ResponseEntity<ApiResponse<String>> listarUsuariosProcedure(){
        return ResponseEntity.ok(usuarioService.listarUsuariosProcedure());
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<UsuarioInfoBasicaDTO>> login(
            @Valid @RequestBody LoginRequestDTO request) {

        ApiResponse<UsuarioInfoBasicaDTO> response = usuarioService
                .consultarUsuarioPorCredenciales(request.getCedRuc(), request.getPassword());

        return ResponseEntity
                .status(response.isSuccess() ? 200 : 401)
                .body(response);
    }
}