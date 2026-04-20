import java.time.LocalDate;


public class EmployeHoraire extends Employe {

    private double tauxHoraire;
    private double heuresTravaillees;

    
    public EmployeHoraire(int id, String nom, String email, String departement,
                          LocalDate dateEmbauche, double tauxHoraire, double heuresTravaillees)
                          throws InvalidWorkDataException {

        super(id, nom, email, departement, dateEmbauche);

        
        if (heuresTravaillees > 240) {
            throw new InvalidWorkDataException(
                "Erreur : " + heuresTravaillees + "h depasse le plafond legal de 240h");
        }

        this.tauxHoraire = tauxHoraire;
        this.heuresTravaillees = heuresTravaillees;
    }

    
    @Override
    public double calculerSalaireBrut() {
        double salaire = 0;

        if (heuresTravaillees <= 180) {
            
            salaire = tauxHoraire * heuresTravaillees;
        } else {
    
            double heuresNormales = 180 * tauxHoraire;
        
            double heuresSup = (heuresTravaillees - 180) * tauxHoraire * 1.25;
            salaire = heuresNormales + heuresSup;
        }

        return salaire;
    }

    
    public double getTauxHoraire() { return tauxHoraire; }
    public void setTauxHoraire(double tauxHoraire) { this.tauxHoraire = tauxHoraire; }

    public double getHeuresTravaillees() { return heuresTravaillees; }

    public void setHeuresTravaillees(double heuresTravaillees) throws InvalidWorkDataException {
        if (heuresTravaillees > 240) {
            throw new InvalidWorkDataException("Heures depassent 240h !");
        }
        this.heuresTravaillees = heuresTravaillees;
    }

    @Override
    public String toString() {
        return "EmployeHoraire{nom='" + getNom() + "', taux=" + tauxHoraire +
               ", heures=" + heuresTravaillees +
               ", brut=" + String.format("%.2f", calculerSalaireBrut()) +
               ", net=" + String.format("%.2f", calculerNetAPayer()) + " DH}";
    }
}
