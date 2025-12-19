// Convertisseur.java
import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 * Interface distante définissant la méthode de conversion.
 * Toutes les méthodes doivent déclarer lever RemoteException.
 */
public interface Convertisseur extends Remote {
    /**
     * Convertit un montant donné de n'importe quelle devise vers l'Euro (€).
     * Pour la démo, on utilise un taux de change fixe (ex: 1 USD = 0.93 EUR).
     * @param montant Le montant à convertir.
     * @param devise La devise d'origine (ex: "USD", "CAD").
     * @return Le montant converti en Euros.
     * @throws RemoteException Si une erreur RMI survient.
     */
    double convertirEnEuros(double montant, String devise) throws RemoteException;
}