import java.util.ArrayList;
import java.util.Date;

public class Employe {
    private int matricule;
    private String nom;
    private Date date;
    private String poste;
    private ArrayList<Integer> idCompetences; // ids des compétences de l'employé

public Employe(int matricule, String nom, Date date, String poste) {
    this.matricule = matricule;
    this.nom = nom;
    this.date = date;
    this.poste = poste;
    this.idCompetences = new ArrayList<>();
}

// Nouvel employé : pas encore de matricule, c'est MySQL qui le donnera (AUTO_INCREMENT)
public Employe(String nom, Date date, String poste) {
    this(0, nom, date, poste);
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

public void setIdCompetences(ArrayList<Integer> idCompetences) {
    this.idCompetences = idCompetences;
}

public ArrayList<Integer> getIdCompetences() {
    return idCompetences;
}

public void ajouterCompetence(int idCompetence) {
    if (!idCompetences.contains(idCompetence)) {
        idCompetences.add(idCompetence);
    }
}

public void retirerCompetence(int idCompetence) {
    idCompetences.remove(Integer.valueOf(idCompetence));
}

public boolean possedeCompetence(int idCompetence) {
    return idCompetences.contains(idCompetence);
}

@Override
public String toString() {
    return "[" + matricule + "] " + nom + " - " + poste + " (embauché le " + date + ")";
}
}
