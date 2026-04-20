import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args) {

        System.out.println("=== Systeme de Gestion de Paie ===\n");

        System.out.println("--- TEST DES CLASSES METIER ---");

        try {
            EmployeFixe emp1 = new EmployeFixe(
                1, "Ali Benmoussa", "ali@test.ma", "IT",
                LocalDate.now().minusYears(3),
                5000.0, 800.0
            );

            System.out.println(emp1);
            System.out.println("  Salaire Brut       : " + emp1.calculerSalaireBrut() + " DH");
            System.out.println("  Anciennete         : " + emp1.getAnciennete() + " ans");
            System.out.println("  Prime Anciennete   : " + emp1.calculerPrimeAnciennete() + " DH");
            System.out.println("  Charges (20%)      : " + String.format("%.2f", emp1.calculerCharges(0.20)) + " DH");
            System.out.println("  Net a Payer        : " + String.format("%.2f", emp1.calculerNetAPayer()) + " DH");

            System.out.println();

            EmployeHoraire emp2 = new EmployeHoraire(
                2, "Fatima Zahra", "fz@test.ma", "RH",
                LocalDate.now().minusYears(7), 50.0, 200.0
            );

            System.out.println(emp2);
            System.out.println("  Salaire Brut       : " + String.format("%.2f", emp2.calculerSalaireBrut()) + " DH");
            System.out.println("  Anciennete         : " + emp2.getAnciennete() + " ans");
            System.out.println("  Prime Anciennete   : " + String.format("%.2f", emp2.calculerPrimeAnciennete()) + " DH");
            System.out.println("  Charges (20%)      : " + String.format("%.2f", emp2.calculerCharges(0.20)) + " DH");
            System.out.println("  Net a Payer        : " + String.format("%.2f", emp2.calculerNetAPayer()) + " DH");

            System.out.println();

            System.out.println("--- TEST POLYMORPHISME ---");
            IPaye[] employes = { emp1, emp2 };
            for (IPaye emp : employes) {
                System.out.println("Net a payer : " + String.format("%.2f", emp.calculerNetAPayer()) + " DH");
            }

            System.out.println();

            System.out.println("--- TEST EXCEPTIONS ---");

            try {
                EmployeFixe empInvalide = new EmployeFixe(
                    3, "Test", "test@test.ma", "IT",
                    LocalDate.now().minusYears(1),
                    1500.0, 0 
                );
            } catch (InvalidWorkDataException e) {
                System.out.println("Exception capturee (Salaire < SMIG) : " + e.getMessage());
            }

            try {
                EmployeHoraire empInvalide2 = new EmployeHoraire(
                    4, "Test2", "t2@test.ma", "RH",
                    LocalDate.now().minusYears(2), 50.0, 250.0
                );
            } catch (InvalidWorkDataException e) {
                System.out.println("Exception capturee (Heures > 240) : " + e.getMessage());
            }

        } catch (InvalidWorkDataException e) {
            System.out.println("Erreur creation employe : " + e.getMessage());
        }

        System.out.println();

        System.out.println("--- TEST JDBC ---");

        try {
            EmployeDAO dao = new EmployeDAO();
            dao.createTable();

            EmployeFixe e1 = new EmployeFixe(0, "Karim Idrissi", "k@test.ma", "IT",
                    LocalDate.of(2019, 3, 15), 6000.0, 1000.0);
            EmployeFixe e2 = new EmployeFixe(0, "Sara Benali", "s@test.ma", "RH",
                    LocalDate.of(2021, 6, 1), 4500.0, 500.0);
            EmployeHoraire e3 = new EmployeHoraire(0, "Youssef El Amrani", "y@test.ma", "Logistique",
                    LocalDate.of(2022, 9, 10), 45.0, 190.0);

            dao.save(e1);
            dao.save(e2);
            dao.save(e3);

            System.out.println("Liste des employes en BD :");
            List<Employe> liste = dao.findAll();
            for (Employe emp : liste) {
                System.out.println("  " + emp);
            }

            System.out.println("Masse salariale par departement :");
            Map<String, Double> rapport = dao.getMasseSalarialeParDept();
            for (Map.Entry<String, Double> entry : rapport.entrySet()) {
                System.out.println("  " + entry.getKey() + " : " +
                                   String.format("%.2f", entry.getValue()) + " DH");
            }

            System.out.println("Augmentation de 10% pour les employes fixes :");
            dao.augmenterSalaireBase(10.0);

        } catch (SQLException e) {
            System.out.println("Erreur BD : " + e.getMessage());
        } catch (InvalidWorkDataException e) {
            System.out.println("Donnees invalides : " + e.getMessage());
        }

        System.out.println("=== Fin du programme ===");
    }
}