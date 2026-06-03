import javax.media.Manager;
import javax.media.MediaLocator;
import javax.media.Processor;
import javax.media.protocol.DataSource;

public class MainApp {
    public static void main(String[] args) {


        String cheminReel = "C:/Users/DELL/Downloads/Cristiano-Ronaldo-Siuuu-Sound-Effect.wav";

        try {
            System.out.println("1. Création du MediaLocator...");
            MediaLocator ml = new MediaLocator("file://" + cheminReel);

            System.out.println("2. Création de la DataSource d'entrée...");
            DataSource ds = Manager.createDataSource(ml);


            System.out.println("3. Création du Processor...");
            Processor processor = Manager.createProcessor(ds);

            System.out.println("4. Phase de Configuration...");
            processor.configure();
            while (processor.getState() < Processor.Configured) {
                Thread.sleep(100); // Attente de l'état Configured
            }

            System.out.println("5. Phase de Réalisation...");
            processor.realize();
            while (processor.getState() < Processor.Realized) {
                Thread.sleep(100); // Attente de l'état Realized
            }

            System.out.println("6. Démarrage du Processor...");
            processor.start();

            System.out.println("7. Récupération de la DataSource de sortie...");
            DataSource outputDS = processor.getDataOutput();


            if (outputDS != null) {
                System.out.println("\n✅ [Succès D.1] La DataSource de sortie a été correctement récupérée !");
                System.out.println("Type de contenu de outputDS : " + outputDS.getContentType());
            }

            Thread.sleep(2000);
            processor.close();

        } catch (Exception e) {
            System.err.println("❌ Erreur : " + e.getMessage());
            e.printStackTrace();
        }
    }
}