package taskito;

abstract class Tache {
    private String nom;
    private boolean faite;

    Tache(String nom){
        this.nom=nom;
        this.faite=false;
    }

    public String getNom() {
        return nom;
    }

    public boolean isFaite() {
        return faite;
    }
    public void terminer(){
        this.faite=true;
    }

   public abstract String description();
    public abstract String getDescription();
}

