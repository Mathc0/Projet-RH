import java.util.Date;

public class Employe {
    private int matricule;
    private String nom;
    private Date date;
    private String poste;

public Employe(int matricule, String nom, Date date, String poste) {
    this.matricule = matricule;
    this.nom = nom;
    this.date = date;
    this.poste = poste;
}

public void setMatricule(int matricule) {
    this.matricule = matricule;
}

public int getMatricule() {
    return matricule;
}

public void setNom(String nom) {
    this.nom = nom;
}

public String getNom() {
    return nom;
}

public void setDate(Date date) {
    this.date = date;
}

public Date getDate() {
    return date;
}

public void setPoste(String poste) {
    this.poste = poste;
}

public String getPoste() {
    return poste;
}
}

