package taskito;

public class Main {
    public static void main(String[] args){
        Tache t1 = new TachePro("Rendre le rapport","Rendre le rapport de stage avant vendredi");
        Tache t2 = new TachePerso("Aller au sport","Aller au sport ce soir à 18h");
        System.out.println(t1.description());
        System.out.println(t2.description());
        t1.terminer(); 
        System.out.println(t1.description());
    }
}
