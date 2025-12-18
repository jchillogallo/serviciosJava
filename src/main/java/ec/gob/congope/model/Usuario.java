package ec.gob.congope.model;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import org.hibernate.annotations.DynamicUpdate;

@Data
@Entity
@DynamicUpdate // Solo genera SQL para campos cambiados
@Table(name = "usuarios",
        schema = "public"
        /*,uniqueConstraints = {
                @UniqueConstraint(name = "uk_usuarios_cedruc", columnNames = {"cedruc"} )
        }*/ // ESTA OPCION SE PUEDE APLICAR PARA MULTIPLES CAMPOS
) // puedes quitar schema si lo manejas por configuración
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Propiedad que lo hace autoincrement
    @Column(name = "cod_usu")
    private Integer codUsu;

    @Column(name = "nomb_usu", length = 50)
    private String nombreUsuario;

    @Column(name = "descrip", length = 60) // nombre igual al atributo = no es necesario poner name
    private String descripcion;

    @Column(length = 64)
    private String password;

    @Column(length = 100)
    private String llave;

    private Integer sistema;
    private Integer estado;

    @Column(precision = 1, scale = 0) // reemplazo de numeric(1)
    private BigDecimal factura;

    @Column(precision = 10, scale = 0) // reemplazo de numeric(10)
    private BigDecimal pventa;

    @Column(precision = 1, scale = 0)
    private BigDecimal peringcosto;

    @Column(precision = 1, scale = 0)
    private BigDecimal digitainv;

    @Column(length = 100)
    private String clave;

    @Column(name = "ip_maquina", length = 15)
    private String ipMaquina;

    @Column(length = 13, unique = true)
    private String cedruc;

    // Resto de campos...
}
