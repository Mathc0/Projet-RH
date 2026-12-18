import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.Date;
import java.util.Scanner;

/**
 * Classe d'exécution : un menu dans la console,
 * sur le même modèle que l'App de l'exercice Calculatrice.
 */
public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EmployeBD bd = new EmployeBD();
        CompetenceBD bdCompetences = new CompetenceBD();
        boolean continuer = true;

        while (continuer) {
            System.out.println();
            System.out.println("Employés    : 1) Lister  2) Ajouter  3) Modifier un poste  4) Supprimer");
            System.out.println("Compétences : 5) Lister le catalogue  6) Ajouter au catalogue");
            System.out.println("              7) Attribuer à un employé  8) Voir celles d'un employé  9) Retirer à un employé");
            System.out.println("0) Quitter");
            String choix = sc.nextLine();

            try {
                if (choix.equals("0")) {
                    continuer = false;

                } else if (choix.equals("1")) {
                    Employe[] employes = bd.listerTous();
                    for (Employe e : employes) {
                        System.out.println(e);
                    }

                } else if (choix.equals("2")) {
                    System.out.print("Nom : ");
                    String nom = sc.nextLine();
                    System.out.print("Date d'embauche (AAAA-MM-JJ) : ");
                    // java.sql.Date.valueOf lit une date écrite "2024-09-01"
                    Date date = java.sql.Date.valueOf(sc.nextLine());
                    System.out.print("Poste : ");
                    String poste = sc.nextLine();
                    bd.ajouter(new Employe(nom, date, poste));
                    System.out.println("Employé ajouté.");

                } else if (choix.equals("3")) {
                    System.out.print("Matricule de l'employé : ");
                    int matricule = Integer.parseInt(sc.nextLine());
                    System.out.print("Nouveau poste : ");
                    String poste = sc.nextLine();
                    bd.modifierPoste(matricule, poste);
                    System.out.println("Poste modifié.");

                } else if (choix.equals("4")) {
                    System.out.print("Matricule de l'employé : ");
                    int matricule = Integer.parseInt(sc.nextLine());
                    bd.supprimer(matricule);
                    System.out.println("Employé supprimé.");

                } else if (choix.equals("5")) {
                    Competence[] competences = bdCompetences.listerToutes();
                    for (Competence c : competences) {
                        System.out.println(c);
                    }

                } else if (choix.equals("6")) {
                    System.out.print("Nom de la compétence : ");
                    String nom = sc.nextLine();
                    System.out.print("Durée de validité (en mois) : ");
                    int duree = Integer.parseInt(sc.nextLine());
                    bdCompetences.ajouter(new Competence(nom, duree));
                    System.out.println("Compétence ajoutée au catalogue.");

                } else if (choix.equals("7")) {
                    System.out.print("Matricule de l'employé : ");
                    int matricule = Integer.parseInt(sc.nextLine());
                    System.out.print("Id de la compétence : ");
                    int idCompetence = Integer.parseInt(sc.nextLine());
                    System.out.print("Date d'acquisition (AAAA-MM-JJ) : ");
                    Date date = java.sql.Date.valueOf(sc.nextLine());
                    bdCompetences.attribuer(matricule, idCompetence, date);
                    System.out.println("Compétence attribuée.");

                } else if (choix.equals("8")) {
                    System.out.print("Matricule de l'employé : ");
                    int matricule = Integer.parseInt(sc.nextLine());
                    Competence[] competences = bdCompetences.listerParEmploye(matricule);
                    if (competences.length == 0) {
                        System.out.println("Aucune compétence pour cet employé.");
                    }
                    for (Competence c : competences) {
                        System.out.println(c);
                    }

                } else if (choix.equals("9")) {
                    System.out.print("Matricule de l'employé : ");
                    int matricule = Integer.parseInt(sc.nextLine());
                    System.out.print("Id de la compétence : ");
                    int idCompetence = Integer.parseInt(sc.nextLine());
                    bdCompetences.retirer(matricule, idCompetence);
                    System.out.println("Compétence retirée.");

                } else {
                    System.out.println("Choix inconnu.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Ce n'est pas un nombre.");
            } catch (IllegalArgumentException e) {
                System.out.println("Saisie invalide (date au format AAAA-MM-JJ).");
            } catch (SQLIntegrityConstraintViolationException e) {
                // Levée par MySQL si l'employé ou la compétence n'existe pas,
                // ou si la ligne existe déjà (même compétence deux fois, même nom...)
                System.out.println("Impossible : matricule ou id inconnu, ou déjà enregistré.");
            } catch (SQLException e) {
                System.out.println("Erreur base de données : " + e.getMessage());
            }
        }
        System.out.println("Au revoir !");
        sc.close();
    }
}
