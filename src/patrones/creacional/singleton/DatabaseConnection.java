package patrones.creacional.singleton;

/**
 * Patrón Singleton - Conexión única a la base de datos
 * Garantiza que solo exista una instancia de la conexión a BD
 */
public class DatabaseConnection {
    private static DatabaseConnection instance;
    private String connectionString;

    // Constructor privado para evitar instanciación externa
    private DatabaseConnection() {
        this.connectionString = "mysql://localhost:3306/midb";
        System.out.println("Conexión a BD creada: " + this.connectionString);
    }

    // Método sincronizado para thread-safety
    public static synchronized DatabaseConnection getInstance() {
        if (instance == null) {
            instance = new DatabaseConnection();
        }
        return instance;
    }

    public void query(String sql) {
        System.out.println("Ejecutando query: " + sql);
    }

    public String getConnectionString() {
        return connectionString;
    }
}
