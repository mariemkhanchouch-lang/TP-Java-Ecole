
public class main {

    public static void main(String[] args) {

        // Creation de deux etudiants

        Etudiant e1 = new Etudiant(
                "Khanchouch", "Mariem",
                "mariem@gmail.com", "E001");

        e1.ajouterNote(19);
        e1.ajouterNote(17);
        e1.ajouterNote(12);

        Etudiant e2 = new Etudiant(
                "dridi", "salma",
                "salma@gmail.com", "E002");

        e2.ajouterNote(14);
        e2.ajouterNote(17);
        e2.ajouterNote(1);

        // Creation de deux enseignants

        Enseignant p1 = new Enseignant(
                "Mastoura", "olfa",
                "olfa02@gmail.com", "Informatique", 18);

        Enseignant p2 = new Enseignant(
                "galai", "adem",
                "adem@gmail.com", "Mathematiques", 16);

        // Tableau Personne

        Personne[] personnes = {e1, e2, p1, p2};

        // Parcours du tableau

        for (int i = 0; i < personnes.length; i++) {

            System.out.println("******************");

            personnes[i].afficherInfos();
        }
        System.out.println("****** BONUS ******");

        Cours cours = new Cours("Java", p1);

        cours.ajouterEtudiant(e1);
        cours.ajouterEtudiant(e2);

        cours.afficherMeilleurEtudiant();
    }
}
