package taskito;

public class TachePerso extends Tache{
      private String description;

      TachePerso(String nom, String description ){
        super(nom);
        this.description = description;
      }  
@Override
      public String description(){
        return " Taskito Perso : " + getNom()+ " - " + description +" est "+ (isFaite() ? " Réalisée ":"Non realisée ");
      }

      public String getDescription(){
        return description;
      }
}
