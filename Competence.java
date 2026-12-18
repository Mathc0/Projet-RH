import java.util.Calendar;
import java.util.Date;

public class Competence {
    private int idCompetence;
    private String nomCompetence;
    private int dureeValidite; // en mois
    private Date dateAcquisition;

public Competence(int idCompetence, String nomCompetence, int dureeValidite, Date dateAcquisition) {
    this.idCompetence = idCompetence;
    this.nomCompetence = nomCompetence;
    this.dureeValidite = dureeValidite;
    this.dateAcquisition = dateAcquisition;
}

// Compétence du catalogue : pas encore acquise par quelqu'un, donc pas de date
public Competence(int idCompetence, String nomCompetence, int dureeValidite) {
    this(idCompetence, nomCompetence, dureeValidite, null);
}

// Nouvelle compétence : pas encore d'id, c'est MySQL qui le donnera (AUTO_INCREMENT)
public Competence(String nomCompetence, int dureeValidite) {
    this(0, nomCompetence, dureeValidite, null);
}

public void setIdCompetence(int idCompetence) {
    this.idCompetence = idCompetence;
}

public int getIdCompetence() {
    return idCompetence;
}

public void setNomCompetence(String nomCompetence) {
    this.nomCompetence = nomCompetence;
}

public String getNomCompetence() {
    return nomCompetence;
}

public void setDureeValidite(int dureeValidite) {
    this.dureeValidite = dureeValidite;
}

public int getDureeValidite() {
    return dureeValidite;
}

public void setDateAcquisition(Date dateAcquisition) {
    this.dateAcquisition = dateAcquisition;
}

public Date getDateAcquisition() {
    return dateAcquisition;
}

public boolean estValide() {
    Calendar dateExpiration = Calendar.getInstance();
    dateExpiration.setTime(dateAcquisition);
    dateExpiration.add(Calendar.MONTH, dureeValidite);
    return new Date().before(dateExpiration.getTime());
}

@Override
public String toString() {
    String texte = "[" + idCompetence + "] " + nomCompetence + " (validité " + dureeValidite + " mois)";
    if (dateAcquisition != null) {
        texte += " - acquise le " + dateAcquisition + (estValide() ? " - valide" : " - EXPIRÉE");
    }
    return texte;
}
}
