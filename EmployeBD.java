import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Toutes les requêtes SQL sur la table "employe".
 *
 * Chaque méthode suit toujours les mêmes étapes :
 *   1. ouvrir la connexion
 *   2. préparer la requête (les ? seront remplacés par des valeurs)
 *   3. remplir les ? puis exécuter
 *   4. fermer la connexion
 *
 * SQLException est une exception vérifiée (cours § 6.1) :
 * on la déclare avec "throws" et c'est App qui la rattrape avec try / catch.
 *
 * Remarque sur les dates : la classe Employe utilise java.util.Date,
 * mais JDBC attend un java.sql.Date. On convertit avec getTime().
 */
public class EmployeBD {

    // Ajoute un employé dans la base
    public void ajouter(Employe e) throws SQLException {
        Connection connexion = ConnexionBD.getConnexion();
        PreparedStatement requete = connexion.prepareStatement(
                "INSERT INTO employe (nom, date_embauche, poste) VALUES (?, ?, ?)");
        requete.setString(1, e.getNom());
        requete.setDate(2, new java.sql.Date(e.getDate().getTime()));
        requete.setString(3, e.getPoste());
        requete.executeUpdate();
        connexion.close();
    }

    // Renvoie tous les employés dans un tableau (comme Etudiant[] promo dans le cours)
    public Employe[] listerTous() throws SQLException {
        Connection connexion = ConnexionBD.getConnexion();

        // a) On compte d'abord les employés pour connaître la taille du tableau
        PreparedStatement requeteNombre = connexion.prepareStatement("SELECT COUNT(*) FROM employe");
        ResultSet resultatNombre = requeteNombre.executeQuery();
        resultatNombre.next();
        int n = resultatNombre.getInt(1);
        Employe[] employes = new Employe[n];

        // b) Puis on lit les lignes une par une pour remplir le tableau
        PreparedStatement requete = connexion.prepareStatement("SELECT * FROM employe");
        ResultSet resultat = requete.executeQuery();
        int i = 0;
        while (resultat.next() && i < n) {
            employes[i] = new Employe(
                    resultat.getInt("matricule"),
                    resultat.getString("nom"),
                    resultat.getDate("date_embauche"),   // un java.sql.Date est aussi un java.util.Date
                    resultat.getString("poste"));
            i++;
        }

        connexion.close();
        return employes;
    }

    // Change le poste de l'employé qui a ce matricule
    public void modifierPoste(int matricule, String nouveauPoste) throws SQLException {
        Connection connexion = ConnexionBD.getConnexion();
        PreparedStatement requete = connexion.prepareStatement(
                "UPDATE employe SET poste = ? WHERE matricule = ?");
        requete.setString(1, nouveauPoste);
        requete.setInt(2, matricule);
        requete.executeUpdate();
        connexion.close();
    }

    // Supprime l'employé qui a ce matricule
    public void supprimer(int matricule) throws SQLException {
        Connection connexion = ConnexionBD.getConnexion();
        PreparedStatement requete = connexion.prepareStatement(
                "DELETE FROM employe WHERE matricule = ?");
        requete.setInt(1, matricule);
        requete.executeUpdate();
        connexion.close();
    }
}
