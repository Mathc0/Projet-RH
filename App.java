import java.sql.SQLException;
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
        boolean continuer = true;

        while (continuer) {
            System.out.println();
            System.out.println("1) Lister  2) Ajouter  3) Modifier un poste  4) Supprimer  0) Quitter");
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

                } else {
                    System.out.println("Choix inconnu.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Ce n'est pas un nombre.");
            } catch (IllegalArgumentException e) {
                System.out.println("Saisie invalide (date au format AAAA-MM-JJ).");
            } catch (SQLException e) {
                System.out.println("Erreur base de données : " + e.getMessage());
            }
        }
        System.out.println("Au revoir !");
        sc.close();
    }
}
