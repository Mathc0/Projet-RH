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
}
