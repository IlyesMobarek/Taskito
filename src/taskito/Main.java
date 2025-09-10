package taskito;

public class Main {
    public static void main(String[] args){
        Utilisateur user = new Utilisateur("Ilyes");
        Tache t1 = new TachePro("Rendre le rapport","Rendre le rapport de stage avant vendredi");
        Tache t2 = new TachePerso("Aller au sport","Aller au sport ce soir à 18h");
        Menu menu = new Menu();
        menu.afficherEcran();



    }
}
