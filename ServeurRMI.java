// ServeurRMI.java
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ServeurRMI {

    // Port standard du registre RMI (1099 est la valeur par défaut)
    public static final int RMI_PORT = 1099;
    public static final String RMI_NAME = "ConvertisseurMonnaie";

    public static void main(String[] args) {
        try {
            // 1. Créer/Obtenir le registre RMI
            // S'il n'existe pas, le crée. Sinon, l'utilise.
            Registry registry = LocateRegistry.createRegistry(RMI_PORT);
            System.out.println("Registry RMI démarré sur le port " + RMI_PORT + ".");
            
            // 2. Créer l'objet distant (l'implémentation)
            ConvertisseurImpl service = new ConvertisseurImpl();
            
            // 3. Enregistrer l'objet distant dans le registre
            registry.rebind(RMI_NAME, service);
            
            System.out.println("Serveur RMI prêt ! L'objet '" + RMI_NAME + "' est en ligne.");
            System.out.println("En attente d'appels clients...");

        } catch (Exception e) {
            System.err.println("Erreur Serveur RMI : " + e.toString());
            e.printStackTrace();
        }
    }
}