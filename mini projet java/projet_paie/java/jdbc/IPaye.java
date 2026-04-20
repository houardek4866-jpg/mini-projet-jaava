
public interface IPaye {


    
    double calculerSalaireBrut();


    double calculerPrimeAnciennete();

    
    default double calculerCharges(double taux) {
        return (calculerSalaireBrut() + calculerPrimeAnciennete()) * taux;
    }

    
    default double calculerCharges() {
        return calculerCharges(0.20);
    }


    double calculerNetAPayer();
}
