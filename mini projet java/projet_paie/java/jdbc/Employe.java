import java.time.LocalDate;
import java.time.temporal.ChronoUnit;


public abstract class Employe implements IPaye {

   
    private int id;
    private String nom;
    private String email;
    private String departement;
    private LocalDate dateEmbauche;

    
    public Employe(int id, String nom, String email, String departement, LocalDate dateEmbauche) {
        this.id = id;
        this.nom = nom;
        this.email = email;
        this.departement = departement;
        this.dateEmbauche = dateEmbauche;
    }

    
    public int getAnciennete() {
        
        return (int) ChronoUnit.YEARS.between(dateEmbauche, LocalDate.now());
    }

   
    @Override
    public double calculerPrimeAnciennete() {
        int anciennete = getAnciennete();
        double brut = calculerSalaireBrut();

        if (anciennete < 2) {
            return 0.0; 
        } else if (anciennete <= 5) {
            return brut * 0.05; 
        } else {
            return brut * 0.10; 
        }
    }

    
    @Override
    public double calculerNetAPayer() {
        double brut = calculerSalaireBrut();
        double prime = calculerPrimeAnciennete();
        double charges = calculerCharges(); 
        return (brut + prime) - charges;
    }

   
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getDepartement() { return departement; }
    public void setDepartement(String departement) { this.departement = departement; }

    public LocalDate getDateEmbauche() { return dateEmbauche; }
    public void setDateEmbauche(LocalDate dateEmbauche) { this.dateEmbauche = dateEmbauche; }

   
    @Override
    public String toString() {
        return "Employe{id=" + id + ", nom='" + nom + "', dept='" + departement +
               "', anciennete=" + getAnciennete() + " ans" +
               ", netAPayer=" + String.format("%.2f", calculerNetAPayer()) + " DH}";
    }
}
