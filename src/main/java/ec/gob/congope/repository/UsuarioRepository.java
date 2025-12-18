package ec.gob.congope.repository;

import ec.gob.congope.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
    // Consultas personalizadas (ej: buscar por nombre o cédula)
    List<Usuario> findByNombreUsuarioContainingIgnoreCase(String nombreUsuario);
    Usuario findByCedruc(String cedruc);
    Optional<Usuario> findBycedrucAndPassword(String cedruc, String password);
}