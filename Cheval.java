public class Cheval implements Gestionable, Trackable {

    // Attributs
    private int id;
    private String nom;
    private int age;
    private String race;
    private double poids;
    private String etatSante;

    // 🔹 Constructeur
    public Cheval(int id, String nom, int age, String race, double poids, String etatSante) {
        this.id = id;
        this.nom = nom;
        this.age = age;
        this.race = race;
        this.poids = poids;
        this.etatSante = etatSante;
    }

    // 🔹 Getters
    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public int getAge() {
        return age;
    }

    public String getRace() {
        return race;
    }

    public double getPoids() {
        return poids;
    }

    public String getEtatSante() {
        return etatSante;
    }

    // 🔹 Setters
    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setRace(String race) {
        this.race = race;
    }

    public void setPoids(double poids) {
        this.poids = poids;
    }

    public void setEtatSante(String etatSante) {
        this.etatSante = etatSante;
    }

    // 🔹 Implémentation Interface Gestionable

    @Override
    public void ajouter() {
        System.out.println("Cheval ajouté avec succès : " + nom);
    }

    @Override
    public void modifier() {
        System.out.println("Informations du cheval mises à jour : " + nom);
    }

    @Override
    public void supprimer() {
        System.out.println("Cheval supprimé : " + nom);
    }

    @Override
    public void afficher() {
        System.out.println("===== Informations du Cheval =====");
        System.out.println("ID : " + id);
        System.out.println("Nom : " + nom);
        System.out.println("Age : " + age + " ans");
        System.out.println("Race : " + race);
        System.out.println("Poids : " + poids + " kg");
        System.out.println("Etat de santé : " + etatSante);
    }

    // 🔹 Implémentation Interface Trackable

    @Override
    public double calculIndiceSante() {
        double indice = 100;

        if (age > 15) {
            indice -= 20;
        }

        if (poids < 350 || poids > 600) {
            indice -= 15;
        }

        if (etatSante.equalsIgnoreCase("malade")) {
            indice -= 30;
        }

        return indice;
    }

    @Override
    public boolean verifierAlerte() {
        return calculIndiceSante() < 60;
    }
}
