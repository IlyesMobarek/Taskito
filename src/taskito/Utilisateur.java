package taskito;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.*;
public class Utilisateur {
    private String nom;
    private List<Tache> taches;

    public Utilisateur(String nom) {
        this.nom = nom;
        this.taches = new ArrayList<>();
        chargerTaches();
    }

    public void ajouteTache(Tache t){
        taches.add(t);
        sauvegarderTaches();
    }

    public List<Tache> getTaches(){
        return taches;
    }
    public String getNom() {
        return nom;
    }
    
    private void chargerTaches() {
        File fichier = new File("data/taches.csv");
        if (!fichier.exists()) return;

        try (Scanner sc = new Scanner(fichier)) {
            if (sc.hasNextLine()) sc.nextLine(); // ignorer l'en-tête
            while (sc.hasNextLine()) {
                String ligne = sc.nextLine();
                String[] parts = ligne.split(",", -1); // -1 pour garder les champs vides
                if (parts.length != 5) continue;

                String lignePseudo = parts[0];
                String type = parts[1];
                String nom = parts[2];
                String description = parts[3];
                boolean faite = Boolean.parseBoolean(parts[4]);

                if (lignePseudo.equals(this.nom)) {
                    Tache tache;
                    if (type.equalsIgnoreCase("Pro")) {
                        tache = new TachePro(nom, description);
                    } else {
                        tache = new TachePerso(nom, description);
                    }
                    if (faite) tache.terminer();
                    taches.add(tache);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Fichier CSV non trouvé.");
        }
    }



        private void sauvegarderTaches() {
        File fichier = new File("data/taches.csv");
        Map<String, List<Tache>> map = new HashMap<>();

        // Charger toutes les tâches existantes pour ne pas écraser celles des autres utilisateurs
        if (fichier.exists()) {
            try (Scanner sc = new Scanner(fichier)) {
                if (sc.hasNextLine()) sc.nextLine(); // ignorer l'en-tête
                while (sc.hasNextLine()) {
                    String ligne = sc.nextLine();
                    String[] parts = ligne.split(",", -1);
                    if (parts.length != 5) continue;

                    String lignePseudo = parts[0];
                    String type = parts[1];
                    String nom = parts[2];
                    String description = parts[3];
                    boolean faite = Boolean.parseBoolean(parts[4]);

                    Tache tache;
                    if (type.equalsIgnoreCase("Pro")) tache = new TachePro(nom, description);
                    else tache = new TachePerso(nom, description);
                    if (faite) tache.terminer();

                    map.putIfAbsent(lignePseudo, new ArrayList<>());
                    map.get(lignePseudo).add(tache);
                }
            } catch (FileNotFoundException e) { }
        }

        // Ajouter/mettre à jour les tâches de cet utilisateur
        map.put(this.nom, taches);

        // Écrire tout dans le CSV
        try (PrintWriter pw = new PrintWriter(fichier)) {
            pw.println("pseudo,type,nom,description,faite"); // en-tête
            for (Map.Entry<String, List<Tache>> entry : map.entrySet()) {
                String user = entry.getKey();
                for (Tache t : entry.getValue()) {
                    String type = (t instanceof TachePro) ? "Pro" : "Perso";
                    pw.println(user + "," + type + "," + t.getNom() + "," + ((t instanceof TachePro) ? ((TachePro)t).getDescription() : ((TachePerso)t).getDescription()) + "," + t.isFaite());
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Impossible d'écrire dans le fichier CSV.");
        }



    }
}
