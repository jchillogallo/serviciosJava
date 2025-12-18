package ec.gob.congope.controller;

import ec.gob.congope.model.ApiResponse;
import ec.gob.congope.model.Usuario;
import ec.gob.congope.service.UsuarioService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class UsuarioControllerTest {

    @Mock
    private UsuarioService usuarioService;

    @InjectMocks
    private UsuarioController usuarioController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testCrearUsuario() {
        Usuario usuario = new Usuario();
        usuario.setCodUsu(1);
        usuario.setNombUsu("Pedro");

        when(usuarioService.crearUsuario(any(Usuario.class))).thenReturn(usuario);

        ResponseEntity<Usuario> response = usuarioController.crearUsuario(usuario);

        assertThat(response.getStatusCodeValue()).isEqualTo(200);
        assertThat(response.getBody().getCodUsu()).isEqualTo(1);
        assertThat(response.getBody().getNombUsu()).isEqualTo("Pedro");
    }

    @Test
    void testListarUsuarios() {
        Usuario u1 = new Usuario();
        u1.setCodUsu(1);
        u1.setNombUsu("Juan");

        ApiResponse<List<Usuario>> apiResponse = ApiResponse.ok(Arrays.asList(u1));
        when(usuarioService.listarUsuarios()).thenReturn(apiResponse);

        ResponseEntity<ApiResponse<List<Usuario>>> response = usuarioController.listarUsuarios();

        assertThat(response.getStatusCodeValue()).isEqualTo(200);
        assertThat(response.getBody().isSuccess()).isTrue();
        assertThat(response.getBody().getMessage()).isEqualTo("Operación exitosa!!");
        assertThat(response.getBody().getResult()).hasSize(1);
        assertThat(response.getBody().getResult().get(0).getNombUsu()).isEqualTo("Juan");
    }

    @Test
    void testBuscarPorId() {
        Usuario usuario = new Usuario();
        usuario.setCodUsu(2);
        usuario.setNombUsu("Luis");

        when(usuarioService.buscarPorId(2)).thenReturn(usuario);

        ResponseEntity<Usuario> response = usuarioController.buscarPorId(2);

        assertThat(response.getStatusCodeValue()).isEqualTo(200);
        assertThat(response.getBody().getNombUsu()).isEqualTo("Luis");
    }

    @Test
    void testBuscarPorNombUsu() {
        Usuario usuario = new Usuario();
        usuario.setCodUsu(3);
        usuario.setNombUsu("Mario");

        when(usuarioService.buscarPorNombUsu("Mario")).thenReturn(Arrays.asList(usuario));

        ResponseEntity<List<Usuario>> response = usuarioController.buscarPorNombUsu("Mario");

        assertThat(response.getStatusCodeValue()).isEqualTo(200);
        assertThat(response.getBody().get(0).getCodUsu()).isEqualTo(3);
    }

    @Test
    void testActualizarUsuarioOK() {
        Usuario usuario = new Usuario();
        usuario.setCodUsu(4);
        usuario.setNombUsu("Ana");

        ApiResponse<Usuario> apiResponse = ApiResponse.ok(usuario);
        when(usuarioService.actualizarUsuario(eq(4), any(Usuario.class))).thenReturn(apiResponse);

        ResponseEntity<ApiResponse<Usuario>> response = usuarioController.actualizarUsuario(4, usuario);

        assertThat(response.getStatusCodeValue()).isEqualTo(200);
        assertThat(response.getBody().isSuccess()).isTrue();
        assertThat(response.getBody().getResult().getNombUsu()).isEqualTo("Ana");
    }

    @Test
    void testActualizarUsuario_IdNoCoincide() {
        Usuario usuario = new Usuario();
        usuario.setCodUsu(5);
        usuario.setNombUsu("Carlos");

        ResponseEntity<ApiResponse<Usuario>> response = usuarioController.actualizarUsuario(99, usuario);

        assertThat(response.getStatusCodeValue()).isEqualTo(400);
        assertThat(response.getBody().isSuccess()).isFalse();
        assertThat(response.getBody().getMessage()).isEqualTo("El Id y el CodUsu no coinciden");
        assertThat(response.getBody().getResult()).isNull();
    }

    @Test
    void testEliminarUsuario() {
        doNothing().when(usuarioService).eliminarUsuario(6);

        ResponseEntity<Void> response = usuarioController.eliminarUsuario(6);

        assertThat(response.getStatusCodeValue()).isEqualTo(204); // No Content
        verify(usuarioService, times(1)).eliminarUsuario(6);
    }

    @Test
    void testListarUsuariosProcedure() {
        ApiResponse<String> expectedResponse = ApiResponse.ok("OK");
        when(usuarioService.listarUsuariosProcedure()).thenReturn(expectedResponse);

        ResponseEntity<ApiResponse<String>> response = usuarioController.listarUsuariosProcedure();

        assertThat(response.getStatusCodeValue()).isEqualTo(200);
        assertThat(response.getBody().isSuccess()).isTrue();
        assertThat(response.getBody().getResult()).isEqualTo("OK");
    }
}
