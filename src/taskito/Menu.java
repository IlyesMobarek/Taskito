package taskito;
import java.util.*;

public class Menu {
    private Scanner scanner;
    private Utilisateur utilisateur;

    public Menu(){
        scanner = new Scanner(System.in);
        connexion();
    }


    private void connexion() {
        System.out.println("=== Bienvenue sur Taskito ===");
        System.out.print("Entrez votre pseudo : ");
        String pseudo = scanner.nextLine().trim();

        while (pseudo.isEmpty()) {
            System.out.print("Pseudo invalide. Veuillez entrer un pseudo : ");
            pseudo = scanner.nextLine().trim();
        }

        // Créer l'utilisateur (chargera automatiquement ses tâches si elles existent)
        this.utilisateur = new Utilisateur(pseudo);
        System.out.println("Bonjour " + pseudo + " ! Vos tâches ont été chargées.\n");
    }

    private void creerTache(){
        System.out.println("Entrez le nom de la tache:");
        String nom = scanner.nextLine();
        System.out.println("Entrez la description de la tache:");
        String description = scanner.nextLine();
        System.out.println("Type de tache (1. Professionnelle, 2. Personnelle):");
        int type = scanner.nextInt();
        scanner.nextLine(); // Consommer la nouvelle ligne
        Tache tache;
        do{
            switch(type){
                case 1 :
                    tache = new TachePro(nom, description);
                    utilisateur.ajouteTache(tache);
                    System.out.println("Tache professionnelle créée.");
                    break;
                case 2 :
                    tache = new TachePerso(nom, description);
                    utilisateur.ajouteTache(tache);
                    System.out.println("Tache personnelle créée.");
                    break;
                default :
                    System.out.println("Type invalide. Veuillez réessayer.");
                    System.out.println("Type de tache (1. Professionnelle, 2. Personnelle):");
                    type = scanner.nextInt();
                    scanner.nextLine(); // Consommer la nouvelle ligne
            }
        }while(type!=1 && type!=2);
    }

    private void listerTaches(){
        List<Tache> taches = utilisateur.getTaches();
        if(taches.isEmpty()){
            System.out.println("Aucune tache disponible.");
        } else {
            System.out.println("Liste des taches:");
            for(int i=0; i<taches.size(); i++){
                System.out.println((i+1) + ". " + taches.get(i).description());
            }
        }
    }

    private void tacheFini(){
        List<Tache> taches = utilisateur.getTaches();
        if(taches.isEmpty()){
            System.out.println("Aucune tache disponible.");
        }else{
            System.out.println("Sélectionnez le numéro de la tache à marquer comme faite:");
            for(int i=0; i<taches.size(); i++){
                System.out.println((i+1) + ". " + taches.get(i).description());
            }
            int choix = scanner.nextInt();
            scanner.nextLine(); // Consommer la nouvelle ligne
            if(choix < 1 || choix > taches.size()){
                System.out.println("Numéro invalide.");
            }else{
                Tache tache = taches.get(choix - 1);
                tache.terminer();
                System.out.println("Tache marquée comme faite.");
            }
        }
    }

    public void afficherEcran(){
        int choix;
        do{
            System.out.println("===Taskito===");
            System.out.println("1.Créer  une tache");
            System.out.println("2.Afficher les taches");
            System.out.println("3.Marquer une tache comme faite");
            System.out.println("4.Quitter");
            System.out.println("Choisissez une option:");
            choix = scanner.nextInt();
            scanner.nextLine(); // Consommer la nouvelle ligne
            switch(choix){
                case 1 :
                    creerTache();
                    break;
                case 2 :
                    listerTaches();
                    break;
                case 3 :
                    tacheFini();
                    break;
                case 4 :
                    System.out.println("Au revoir!");   
                    break;
                default :
                    System.out.println("Option invalide. Veuillez réessayer.");
        }
    }while(choix!=4);
    }
}
