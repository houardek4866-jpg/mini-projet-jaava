import java.time.LocalDate;


public class EmployeFixe extends Employe {

    private double salaireBase;
    private double primePerformance;

    
    
    public EmployeFixe(int id, String nom, String email, String departement,
                       LocalDate dateEmbauche, double salaireBase, double primePerformance)
                       throws InvalidWorkDataException {

        super(id, nom, email, departement, dateEmbauche);

        
        if (salaireBase < 3000) {
            throw new InvalidWorkDataException(
                "Erreur : salaire de base " + salaireBase + " DH est inferieur au SMIG (3000 DH)");
        }

        this.salaireBase = salaireBase;
        this.primePerformance = primePerformance;
    }

    
    @Override
    public double calculerSalaireBrut() {
        return salaireBase + primePerformance;
    }


    public double getSalaireBase() { return salaireBase; }

    public void setSalaireBase(double salaireBase) throws InvalidWorkDataException {
        if (salaireBase < 3000) {
            throw new InvalidWorkDataException("Salaire inferieur au SMIG !");
        }
        this.salaireBase = salaireBase;
    }

    public double getPrimePerformance() { return primePerformance; }
    public void setPrimePerformance(double primePerformance) {
        this.primePerformance = primePerformance;
    }

    @Override
    public String toString() {
        return "EmployeFixe{nom='" + getNom() + "', salaireBase=" + salaireBase +
               ", primePerf=" + primePerformance +
               ", brut=" + calculerSalaireBrut() +
               ", net=" + String.format("%.2f", calculerNetAPayer()) + " DH}";
    }
}
