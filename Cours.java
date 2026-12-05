
import java.util.ArrayList;

public class Cours {

    private String intitule;
    private Enseignant enseignantResponsable;
    private ArrayList<Etudiant> etudiantsInscrits;

    public Cours(String intitule, Enseignant enseignantResponsable) {

        this.intitule = intitule;
        this.enseignantResponsable = enseignantResponsable;

        etudiantsInscrits = new ArrayList<Etudiant>();
    }

    public void ajouterEtudiant(Etudiant e) {
        etudiantsInscrits.add(e);
    }

    public void afficherMeilleurEtudiant() {

        if (etudiantsInscrits.isEmpty()) {
            System.out.println("Aucun etudiant inscrit");
            return;
        }

        Etudiant meilleur = etudiantsInscrits.get(0);

        for (int i = 1; i < etudiantsInscrits.size(); i++) {

            Etudiant e = etudiantsInscrits.get(i);

            if (e.calculerMoyenne() > meilleur.calculerMoyenne()) {
                meilleur = e;
            }
        }

        System.out.println("Cours : " + intitule);

        System.out.println("Meilleur etudiant : "
                + meilleur.getPrenom() + " " + meilleur.getNom());

        System.out.println("Moyenne : "
                + meilleur.calculerMoyenne());
    }
}