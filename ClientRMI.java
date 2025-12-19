// ClientRMI.java
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ClientRMI {

    // Le nom et le port doivent correspondre à ceux du serveur
    public static final String RMI_NAME = "ConvertisseurMonnaie";
    public static final int RMI_PORT = 1099;

    public static void main(String[] args) {
        try {
            // 1. Obtenir une référence au registre RMI
            Registry registry = LocateRegistry.getRegistry("localhost", RMI_PORT);

            // 2. Chercher l'objet distant (le stub) dans le registre
            // Le type de retour doit être casté à l'interface distante
            Convertisseur stub = (Convertisseur) registry.lookup(RMI_NAME);

            System.out.println("Client RMI connecté. Stub récupéré pour '" + RMI_NAME + "'.");
            System.out.println("--- Démarrage des Invocations Distantes ---");

            // --- Invocation 1 ---
            double montantUSD = 50.0;
            String deviseUSD = "USD";
            System.out.print("Conversion de " + montantUSD + " " + deviseUSD + "...");
            
            // 3. Appeler la méthode distante via le stub
            double resultatUSD = stub.convertirEnEuros(montantUSD, deviseUSD);
            
            // 4. Afficher le résultat
            System.out.printf(" TERMINÉE. Résultat : %.2f EUR%n", resultatUSD);
            
            System.out.println("\n--- Invocation 2 ---");
            // --- Invocation 2 ---
            double montantGBP = 10.5;
            String deviseGBP = "GBP";
            System.out.print("Conversion de " + montantGBP + " " + deviseGBP + "...");
            double resultatGBP = stub.convertirEnEuros(montantGBP, deviseGBP);
            System.out.printf(" TERMINÉE. Résultat : %.2f EUR%n", resultatGBP);

        } catch (Exception e) {
            System.err.println("Erreur Client RMI : " + e.toString());
            e.printStackTrace();
        }
    }
}