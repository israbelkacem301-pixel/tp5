public class Article {

    private static int compteur = 0;

    private final int id;
    private String nom;
    private final  String reference;
    private double prix;

    public Article(String nom, double prix) {

        this.id = ++compteur;
        this.nom = nom;
        this.prix = prix;
        this.reference = "REF" + id;
    }

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getReference() {
        return reference;
    }

    public double getPrix() {
        return prix;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }

    public void modifier(String nom, double prix) {
        this.nom = nom;
        this.prix = prix;
    }

    @Override
    public String toString() {
        return "ID : " + id
                + " | Reference : " + reference
                + " | Nom : " + nom
                + " | Prix : " + prix + " DT";
    }
}