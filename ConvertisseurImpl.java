// ConvertisseurImpl.java
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.HashMap;
import java.util.Map;

/**
 * Implémentation concrète de l'objet distant.
 */
public class ConvertisseurImpl extends UnicastRemoteObject implements Convertisseur {

    // Simulez des taux de conversion (1 unité de devise = X EUR)
    private static final Map<String, Double> TAUX_DE_CHANGE = new HashMap<>();

    static {
        TAUX_DE_CHANGE.put("USD", 0.93); // 1 USD = 0.93 EUR
        TAUX_DE_CHANGE.put("GBP", 1.17); // 1 GBP = 1.17 EUR
        TAUX_DE_CHANGE.put("JPY", 0.0062); // 1 JPY = 0.0062 EUR
    }

    // Le constructeur doit déclarer RemoteException
    public ConvertisseurImpl() throws RemoteException {
        super();
    }

    /**
     * Logique de conversion réelle.
     */
    @Override
    public double convertirEnEuros(double montant, String devise) throws RemoteException {
        System.out.println("-> Appel reçu : Conversion de " + montant + " " + devise);
        
        Double taux = TAUX_DE_CHANGE.get(devise.toUpperCase());
        
        if (taux == null) {
            System.err.println("Devise inconnue : " + devise);
            // Pour simplifier, nous retournons 0 si la devise n'est pas trouvée
            return 0.0; 
        }
        
        double resultat = montant * taux;
        System.out.println("-> Résultat calculé : " + resultat + " EUR");
        return resultat;
    }
}