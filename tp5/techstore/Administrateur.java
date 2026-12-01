public class Administrateur extends Personne {
    private Stock stock;
    public Administrateur(String cin, String nom,
                          String prenom, Adresse adresse) {

        super(cin, nom, prenom, adresse);
        stock = new Stock();
    }
    public Administrateur(String cin, String nom,
                          String prenom, Adresse adresse,
                          Stock stock) {

        super(cin, nom, prenom, adresse);
        this.stock = stock;
    }
    public Stock getStock() {
        return stock;
    }
    public void setStock(Stock stock) {
        this.stock = stock;
    }
    public void ajouterArticle(String nom,
                              double prix,
                              long quantite) {

        Element e = new Element(nom, prix, quantite);
        stock.ajouterArticle(e);

        System.out.println("Article ajoute avec succes !");
        System.out.println(e);
    }
    public void modifierArticle(String reference,
                                String nom,
                                double prix,
                                long quantite) {

        Element e = stock.trouverArticle(reference);

        if (e != null) {
            e.modifier(nom, prix, quantite);
            System.out.println("Article modifie !");
        } else {
            System.out.println("Article introuvable !");
        }
    }
    public void supprimerArticle(String reference) {

        if (stock.trouverArticle(reference) != null) {
            stock.supprimerArticle(reference);
            System.out.println("Article supprime !");
        } else {
            System.out.println("Article introuvable !");
        }
    }
    public void afficherStock() {
        System.out.println(stock);
    }

    @Override
    public String toString() {
        return super.toString()
                + "\n===== STOCK =====\n"
                + stock.toString();
    }
}