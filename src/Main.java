//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
       Etudiant etudiant = new Etudiant();
       etudiant.setNom("Diabagate");
        etudiant.setPrenom("Hassane Ilias");
        etudiant.setNote(10);
        System.out.println("Nom : "+etudiant.getNom()+" Prenom : "+etudiant.getPrenom()+" note : "+etudiant.getNote()+" Mention : "+etudiant.getMention());

    }
}