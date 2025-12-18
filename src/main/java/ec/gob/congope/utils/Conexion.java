package ec.gob.congope.utils;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Data
@Configuration
@ConfigurationProperties(prefix = "app")  // Prefijo recomendado para propiedades personalizadas
public class Conexion {

    private boolean guardaArchivosMongo;
    private String rutaDocumentos;
    private String rutaFotos;
    private String nombreSistema;
    private String variableAmbiente;
    private String errorlogFilePath;
    private String errorImagen;
    private String errorFoto;

    private CorreoConfiguracion correoConfiguracion;
    private JwtConfiguracion jwtConfiguracion;
    private PgSqlConfiguracion pgSqlConfiguracion;
    private MongoDbConfiguracion mongoDbConfiguracion;
    private LdapConfig ldapConfig;
    private boolean validarLdap;
    private boolean validarLoginVb6;
    private FirmaConfig firmaConfig;

    // Métodos para cadenas de conexión (se mantienen igual)
    public String getCadenaPgSql() {
        return String.format("server=%s;port=%d;user id=%s;password=%s;database=%s;",
                pgSqlConfiguracion.getServidor(), pgSqlConfiguracion.getPort(),
                pgSqlConfiguracion.getUserId(), pgSqlConfiguracion.getPassword(),
                pgSqlConfiguracion.getDatabase());
    }

    public String getCadenaMongo() {
        return String.format("mongodb://%s:%s@%s:%d?authSource=admin",
                mongoDbConfiguracion.getUserId(), mongoDbConfiguracion.getPassword(),
                mongoDbConfiguracion.getServidor(), mongoDbConfiguracion.getPort());
    }

    // Clases internas también con Lombok
    @Data
    public static class CorreoConfiguracion {
        private String mailHost;
        private int mailPort;
        private String mailUsername;
        private String mailPassword;
        private String mailFrom;
        private String mailNameFrom;
        private boolean mailEnableSsl;
    }

    @Data
    public static class JwtConfiguracion {
        private String jwtKey;
        private String jwtIssuer;
        private String jwtAudience;
        private String jwtSubject;
        private int jwtDuracionToken;
        private int jwtTiempoMaximoRenovar;
    }

    @Data
    public static class PgSqlConfiguracion {
        private String servidor;
        private int port;
        private String userId;
        private String password;
        private String database;
    }

    @Data
    public static class MongoDbConfiguracion {
        private String userId;
        private String password;
        private String servidor;
        private int port;
        private String database;
    }

    @Data
    public static class LdapConfig {
        private List<String> domainControllers;
        private String accountSuffix;
        private String baseDn;
        private String defaultEmailDomain;
        private boolean saveDatabase;
    }

    @Data
    public static class FirmaConfig {
        private int tamanoDocumento;
        private int tamanoNombreDocumento;
        private String servidorDocumentos;
        private String servidorApi;
        private String xApiKey;
        private String sistema;
        private int llx;
        private int lly;
        private int separacionFirmas;
        private String estampado;
        private String razon;
    }
}