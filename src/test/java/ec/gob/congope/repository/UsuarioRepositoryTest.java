package ec.gob.congope.repository;

import ec.gob.congope.model.Usuario;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
public class UsuarioRepositoryTest {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Test
    public void testFindByCedruc() {
        // Arrange
        Usuario usuario = new Usuario();
        usuario.setCodUsu(1);
        usuario.setCedruc("1234567890");
        usuarioRepository.save(usuario);

        // Act
        Usuario encontrado = usuarioRepository.findByCedruc("1234567890");

        // Assert
        assertNotNull(encontrado);
        assertEquals("1234567890", encontrado.getCedruc());
    }
}