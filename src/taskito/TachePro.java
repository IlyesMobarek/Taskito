package taskito;

public class TachePro extends Tache{
      private String description;
      public TachePro(String nom, String description ){
        super(nom);
        this.description = description;
      }  
@Override
      public String description(){
        return " Taskito Pro : " + getNom()+ " - " + description +" est "+ (isFaite() ? "Réalisée ":"Non realisée ");
      }

      public String getDescription(){
        return description;
      }
}
