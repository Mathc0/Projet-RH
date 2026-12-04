import java.util.Calendar;
import java.util.Date;

public class main {
    public static void main(String[] args) {
        // Employe
        Calendar cal = Calendar.getInstance();
        cal.set(2024, Calendar.SEPTEMBER, 1);
        Employe employe = new Employe(1, "Dupont", cal.getTime(), "Développeur");

        // Competence
        cal.set(2025, Calendar.MARCH, 15);
        Competence competence = new Competence(1, "Java", 24, cal.getTime());

        // Lien employé -> compétence (par id)
        employe.ajouterCompetence(competence.getIdCompetence());

        System.out.println("Employé : " + employe.getNom()
                + " (matricule " + employe.getMatricule() + ", poste " + employe.getPoste() + ")");
        System.out.println("Compétence : " + competence.getNomCompetence()
                + " - valide : " + competence.estValide());
        System.out.println("Ids des compétences de l'employé : " + employe.getIdCompetences());
        System.out.println("Possède la compétence Java : "
                + employe.possedeCompetence(competence.getIdCompetence()));
    }
}