package ec.gob.congope.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import ec.gob.congope.model.Usuario;
import ec.gob.congope.model.ApiResponse;
import ec.gob.congope.repository.UsuarioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.junit.jupiter.api.extension.ExtendWith;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
class UsuarioServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private UsuarioService usuarioService;

    private Usuario usuario;

    @BeforeEach
    void setUp() {
        usuario = new Usuario();
        usuario.setCodUsu(1);
        usuario.setNombUsu("Juan Pérez");
        // set otros campos...
    }

    @Test
    void crearUsuario() {
        when(usuarioRepository.save(any(Usuario.class))).thenReturn(usuario);

        Usuario resultado = usuarioService.crearUsuario(usuario);

        assertNotNull(resultado);
        assertEquals(1, resultado.getCodUsu());
        verify(usuarioRepository, times(1)).save(any(Usuario.class));
    }

    @Test
    void buscarPorId() {
        when(usuarioRepository.findById(1)).thenReturn(Optional.of(usuario));

        Usuario resultado = usuarioService.buscarPorId(1);

        assertNotNull(resultado);
        assertEquals("Juan Pérez", resultado.getNombUsu());
    }

    @Test
    void buscarPorId_NotFound() {
        when(usuarioRepository.findById(99)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> {
            usuarioService.buscarPorId(99);
        });
    }

    @Test
    void buscarPorNombUsu() {
        List<Usuario> usuarios = Arrays.asList(usuario);
        when(usuarioRepository.findByNombUsuContainingIgnoreCase("Juan")).thenReturn(usuarios);

        List<Usuario> resultado = usuarioService.buscarPorNombUsu("Juan");

        assertFalse(resultado.isEmpty());
        assertEquals(1, resultado.size());
    }

    @Test
    void actualizarUsuario() {
        Usuario usuarioActualizado = new Usuario();
        usuarioActualizado.setNombUsu("Juan Pérez Modificado");

        when(usuarioRepository.findById(1)).thenReturn(Optional.of(usuario));
        when(usuarioRepository.save(any(Usuario.class))).thenReturn(usuario);

        ApiResponse<Usuario> response = usuarioService.actualizarUsuario(1, usuarioActualizado);

        assertTrue(response.isSuccess());
        assertEquals("La actualización se realizó exitosamente.", response.getMessage());
    }

    @Test
    void eliminarUsuario() {
        doNothing().when(usuarioRepository).deleteById(1);

        usuarioService.eliminarUsuario(1);

        verify(usuarioRepository, times(1)).deleteById(1);
    }
}