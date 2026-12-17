import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Classe qui sait se connecter à la base MySQL.
 * Tout est "static" (cours § 2.7) : on l'appelle par le nom de la classe,
 * sans créer d'objet, comme Chien.getNombreDeChiens().
 */
public class ConnexionBD {

    // Constantes (cours § 5.5 : public static final double TVA = 0.20;)
    // À adapter à ta configuration MySQL
    private static final String URL = "jdbc:mysql://localhost:3306/projet_rh";
    private static final String UTILISATEUR = "root";
    private static final String MOT_DE_PASSE = "root";

    // Renvoie une connexion ouverte vers la base
    public static Connection getConnexion() throws SQLException {
        return DriverManager.getConnection(URL, UTILISATEUR, MOT_DE_PASSE);
    }
}
