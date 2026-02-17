import java.util.Scanner;

public class TestDate {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Date d = null;

        try {
            System.out.print("Entrez le jour : ");
            int j = sc.nextInt();

            System.out.print("Entrez le mois : ");
            int m = sc.nextInt();

            System.out.print("Entrez l'année : ");
            int a = sc.nextInt();

            d = new Date(j, m, a);
        }
        catch (NombreJourException e) {
            System.out.println("Erreur jour : " + e.getMessage());
        }
        catch (NumeroMoisException e) {
            System.out.println("Erreur mois : " + e.getMessage());
        }
        catch (Exception e) {
            System.out.println("Erreur de saisie !");
        }
        finally {
            if (d == null) {
                System.out.println("Création d'une date par défaut...");
                try {
                    d = new Date(1, 1, 2000);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        System.out.println("Date finale : " + d.affichage());
        sc.close();
    }
}
