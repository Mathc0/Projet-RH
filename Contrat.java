import java.util.Date;

public class Contrat {
    private int idContrat;
    private String typeContrat;
    private Date dateDebut;
    private Date dateFin;
    private Employe employe;
    private Competence competence;


public Contrat(int idContrat, String typeContrat, Date dateDebut, Date dateFin, Employe employe, Competence competence) {
    this.idContrat = idContrat;
    this.typeContrat = typeContrat;
    this.dateDebut = dateDebut;
    this.dateFin = dateFin;
    this.employe = employe;
    this.competence = competence;
}
public void setIdContrat(int idContrat) {
    this.idContrat = idContrat;
}

public int getIdContrat() {
    return idContrat;
}

public void setTypeContrat(String typeContrat) {
    this.typeContrat = typeContrat;
}

public String getTypeContrat() {
    return typeContrat;
}

public void setDateDebut(Date dateDebut) {
    this.dateDebut = dateDebut;
}

public Date getDateDebut() {
    return dateDebut;
}

public void setDateFin(Date dateFin) {
    this.dateFin = dateFin;
}

public Date getDateFin() {
    return dateFin;
}

public void setEmploye(Employe employe) {
    this.employe = employe;
}

public Employe getEmploye() {
    return employe;
}


public void setCompetence(Competence competence) {
    this.competence = competence;
}

public Competence getCompetence() {
    return competence;
}
}