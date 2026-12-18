import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;

/**
 * Toutes les requêtes SQL sur les compétences :
 *   - la table "competence"          : le catalogue des compétences
 *   - la table "employe_competence"  : quel employé possède quelle compétence, et depuis quand
 *
 * Même fonctionnement que EmployeBD :
 *   ouvrir la connexion, préparer la requête, remplir les ?, exécuter, fermer.
 */
public class CompetenceBD {

    // Ajoute une nouvelle compétence au catalogue
    public void ajouter(Competence c) throws SQLException {
        Connection connexion = ConnexionBD.getConnexion();
        PreparedStatement requete = connexion.prepareStatement(
                "INSERT INTO competence (nom, duree_validite) VALUES (?, ?)");
        requete.setString(1, c.getNomCompetence());
        requete.setInt(2, c.getDureeValidite());
        requete.executeUpdate();
        connexion.close();
    }

    // Renvoie toutes les compétences du catalogue dans un tableau
    public Competence[] listerToutes() throws SQLException {
        Connection connexion = ConnexionBD.getConnexion();

        // a) On compte d'abord pour connaître la taille du tableau
        PreparedStatement requeteNombre = connexion.prepareStatement("SELECT COUNT(*) FROM competence");
        ResultSet resultatNombre = requeteNombre.executeQuery();
        resultatNombre.next();
        int n = resultatNombre.getInt(1);
        Competence[] competences = new Competence[n];

        // b) Puis on remplit le tableau ligne par ligne
        PreparedStatement requete = connexion.prepareStatement(
                "SELECT * FROM competence ORDER BY id_competence");
        ResultSet resultat = requete.executeQuery();
        int i = 0;
        while (resultat.next() && i < n) {
            competences[i] = new Competence(
                    resultat.getInt("id_competence"),
                    resultat.getString("nom"),
                    resultat.getInt("duree_validite"));
            i++;
        }

        connexion.close();
        return competences;
    }

    // Donne une compétence à un employé, acquise à la date indiquée
    public void attribuer(int matricule, int idCompetence, Date dateAcquisition) throws SQLException {
        Connection connexion = ConnexionBD.getConnexion();
        PreparedStatement requete = connexion.prepareStatement(
                "INSERT INTO employe_competence (matricule, id_competence, date_acquisition) VALUES (?, ?, ?)");
        requete.setInt(1, matricule);
        requete.setInt(2, idCompetence);
        requete.setDate(3, new java.sql.Date(dateAcquisition.getTime()));
        requete.executeUpdate();
        connexion.close();
    }

    // Retire une compétence à un employé
    public void retirer(int matricule, int idCompetence) throws SQLException {
        Connection connexion = ConnexionBD.getConnexion();
        PreparedStatement requete = connexion.prepareStatement(
                "DELETE FROM employe_competence WHERE matricule = ? AND id_competence = ?");
        requete.setInt(1, matricule);
        requete.setInt(2, idCompetence);
        requete.executeUpdate();
        connexion.close();
    }

    // Renvoie les compétences d'un employé, avec leur date d'acquisition.
    // La jointure (JOIN) va chercher le nom et la durée dans la table competence.
    public Competence[] listerParEmploye(int matricule) throws SQLException {
        Connection connexion = ConnexionBD.getConnexion();

        PreparedStatement requeteNombre = connexion.prepareStatement(
                "SELECT COUNT(*) FROM employe_competence WHERE matricule = ?");
        requeteNombre.setInt(1, matricule);
        ResultSet resultatNombre = requeteNombre.executeQuery();
        resultatNombre.next();
        int n = resultatNombre.getInt(1);
        Competence[] competences = new Competence[n];

        PreparedStatement requete = connexion.prepareStatement(
                "SELECT c.id_competence, c.nom, c.duree_validite, ec.date_acquisition "
                + "FROM employe_competence ec "
                + "JOIN competence c ON c.id_competence = ec.id_competence "
                + "WHERE ec.matricule = ? ORDER BY c.id_competence");
        requete.setInt(1, matricule);
        ResultSet resultat = requete.executeQuery();
        int i = 0;
        while (resultat.next() && i < n) {
            competences[i] = new Competence(
                    resultat.getInt("id_competence"),
                    resultat.getString("nom"),
                    resultat.getInt("duree_validite"),
                    resultat.getDate("date_acquisition"));
            i++;
        }

        connexion.close();
        return competences;
    }
}
