import java.util.ArrayList;

public class CentreEquestre implements Statistique {

    private ArrayList<Cheval> listeChevaux;

    // Constructeur
    public CentreEquestre() {
        listeChevaux = new ArrayList<>();
    }

    // Ajouter cheval
    public void ajouterCheval(Cheval c) {
        listeChevaux.add(c);
    }

    // Afficher tous les chevaux
    public void afficherChevaux() {
        for (Cheval c : listeChevaux) {
            c.afficher();
            System.out.println("---------------------");
        }
    }

    // 🔹 GETTER pour la liste des chevaux
    public ArrayList<Cheval> getListeChevaux() {
        return listeChevaux;
    }

    // Implémentation Statistique
    @Override
    public double calculMoyenneAge() {
        if (listeChevaux.isEmpty()) {
            return 0;
        }
        int somme = 0;
        for (Cheval c : listeChevaux) {
            somme += c.getAge();
        }
        return (double) somme / listeChevaux.size();
    }

    @Override
    public int nombreChevauxMalades() {
        int compteur = 0;
        for (Cheval c : listeChevaux) {
            if (c.getEtatSante().equalsIgnoreCase("malade")) {
                compteur++;
            }
        }
        return compteur;
    }
}
