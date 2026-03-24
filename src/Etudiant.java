public class Etudiant {
    private String Nom;
    private String Prenom;
    private float note;

    public String getNom(){
        return Nom;
    }
    public String getPrenom(){
        return Prenom;
    }
    public float getNote(){
        return note;
    }
    public String getMention() {
        if (note >= 10 && note < 12) {
            return "Passable";
        } else if (note >= 12 && note < 14) {
            return "Assez Bien";
        } else if (note >= 14 && note < 17) {
            return "Bien";
        } else if (note >= 17 && note <= 20) {
            return "Tres Bien";
        }
        else {
            return "pas de Mention(Note incorrect)";
        }
    }

    public void setNom(String Nom){
        this.Nom = Nom;
    }
    public void setPrenom(String Prenom){
        this.Prenom = Prenom;
    }
    public void setNote(float note){
        if(note<0 || note>20){
            System.out.println("Erreur la note doit etre compris entre 0 et 20");
        }
        else{
            this.note = note;
        }
    }
}
