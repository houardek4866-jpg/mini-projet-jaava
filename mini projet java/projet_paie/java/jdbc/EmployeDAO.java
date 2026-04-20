import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class EmployeDAO {

    private Connection  connection;

    public EmployeDAO() throws SQLException {
        // on recupere la connexion via le singleton
        this.connection = DatabaseConnection.getInstance().getConnection();
    
    public void createTable() throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS employes (" +
                     "id INT PRIMARY KEY AUTO_INCREMENT, " +
                     "nom VARCHAR(100) NOT NULL, " +
                     "email VARCHAR(100), " +
                     "departement VARCHAR(50), " +
                     "date_embauche DATE, " +
                     "type VARCHAR(10) NOT NULL, " +   
                     "salaire_base DOUBLE DEFAULT 0, " +
                     "prime_performance DOUBLE DEFAULT 0, " +
                     "taux_horaire DOUBLE DEFAULT 0, " +
                     "heures_travaillees DOUBLE DEFAULT 0" +
                     ")";
        Statement stmt = connection.createStatement();
        stmt.execute(sql);
        System.out.println("Table employes creee (ou deja existante).");
    }

        String sql = "INSERT INTO employes (nom, email, departement, date_embauche, type, " +
                     "salaire_base, prime_performance, taux_horaire, heures_travaillees) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setString(1, e.getNom());
        ps.setString(2, e.getEmail());
        ps.setString(3, e.getDepartement());

        // CONVERSION LocalDate -> java.sql.Date pour JDBC
        // on utilise Date.valueOf() qui prend directement un LocalDate
        ps.setDate(4, java.sql.Date.valueOf(e.getDateEmbauche()));

        // selon le type on remplit les bonnes colonnes
        if (e instanceof EmployeFixe) {
            EmployeFixe ef = (EmployeFixe) e;
            ps.setString(5, "FIXE");
            ps.setDouble(6, ef.getSalaireBase());
            ps.setDouble(7, ef.getPrimePerformance());
            ps.setDouble(8, 0);
            ps.setDouble(9, 0);
        } else if (e instanceof EmployeHoraire) {
            EmployeHoraire eh = (EmployeHoraire) e;
            ps.setString(5, "HORAIRE");
            ps.setDouble(6, 0);
            ps.setDouble(7, 0);
            ps.setDouble(8, eh.getTauxHoraire());
            ps.setDouble(9, eh.getHeuresTravaillees());
        }

        ps.executeUpdate();
        System.out.println("Employe '" + e.getNom() + "' sauvegarde en BD.");
    }


    public List<Employe> findAll() throws SQLException {
        List<Employe> liste = new ArrayList<>();
        String sql = "SELECT * FROM employes";
        Statement stmt = connection.createStatement();
        ResultSet rs = stmt.executeQuery(sql);

        while (rs.next()) {
            int id = rs.getInt("id");
            String nom = rs.getString("nom");
            String email = rs.getString("email");
            String departement = rs.getString("departement");

            
            LocalDate dateEmbauche = rs.getDate("date_embauche").toLocalDate();

            String type = rs.getString("type");

            try {
        
                if ("FIXE".equals(type)) {
                    double salaireBase = rs.getDouble("salaire_base");
                    double primePerf = rs.getDouble("prime_performance");
                    EmployeFixe ef = new EmployeFixe(id, nom, email, departement,
                                                     dateEmbauche, salaireBase, primePerf);
                    liste.add(ef);

                } else if ("HORAIRE".equals(type)) {
                    double tauxHoraire = rs.getDouble("taux_horaire");
                    double heures = rs.getDouble("heures_travaillees");
                    EmployeHoraire eh = new EmployeHoraire(id, nom, email, departement,
                                                           dateEmbauche, tauxHoraire, heures);
                    liste.add(eh);
                }
            } catch (InvalidWorkDataException ex) {
                
                System.out.println("Donnees invalides pour employe id=" + id + " : " + ex.getMessage());
            }
        }
        return liste;
    }

    public Map<String, Double> getMasseSalarialeParDept() throws SQLException {
        Map<String, Double> resultat = new HashMap<>();

      
        List<Employe> tous = findAll();

        for (Employe e : tous) {
            String dept = e.getDepartement();
            double net = e.calculerNetAPayer();
        
            resultat.put(dept, resultat.getOrDefault(dept, 0.0) + net);
        }

        return resultat;
    }

    
    public Map<String, Double> getMasseSalarialeParDeptSQL() throws SQLException {
        Map<String, Double> resultat = new HashMap<>();

    
        String sql = "SELECT departement, " +
                     "SUM(salaire_base + prime_performance + (taux_horaire * heures_travaillees)) " +
                     "AS masse_brute " +
                     "FROM employes " +
                     "GROUP BY departement";

        Statement stmt = connection.createStatement();
        ResultSet rs = stmt.executeQuery(sql);

        while (rs.next()) {
            String dept = rs.getString("departement");
            double masse = rs.getDouble("masse_brute");
            resultat.put(dept, masse);
        }

        return resultat;
    }

    
    public void augmenterSalaireBase(double pourcentage) throws SQLException {
        // mise a jour massive avec UPDATE SQL
        String sql = "UPDATE employes SET salaire_base = salaire_base * (1 + ?) WHERE type = 'FIXE'";
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setDouble(1, pourcentage / 100); 
        int lignesModifiees = ps.executeUpdate();
        System.out.println(lignesModifiees + " employe(s) fixe(s) augmente(s) de " + pourcentage + "%");
    }
}
