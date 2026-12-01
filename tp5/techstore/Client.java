import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
public class Client extends Personne {
    private ArrayList<Element> panier;
    private static int idFacture = 0;
    public Client(String cin, String nom, String prenom,
                  Adresse adresse, ArrayList<Element> panier) {

        super(cin, nom, prenom, adresse);
        this.panier = panier;
    }
    public Client(String cin, String nom,
                  String prenom, Adresse adresse) {

        super(cin, nom, prenom, adresse);
        panier = new ArrayList<>();
    }
    public ArrayList<Element> getPanier() {
        return panier;
    }
    public void setPanier(ArrayList<Element> panier) {
        this.panier = panier;
    }
    public Element trouverArticle(String reference) {

        for (Element e : panier) {

            if (e.getArticle().getReference().equals(reference)) {
                return e;
            }
        }

        return null;
    }
    public void ajouterAuPanier(Stock stock,
                                String reference,
                                long quantite) {

        Element disponible = stock.trouverArticle(reference);

        if (disponible == null) {
            System.out.println("Article introuvable !");
            return;
        }

        if (quantite <= 0) {
            System.out.println("Quantite invalide !");
            return;
        }

        Element existe = trouverArticle(reference);

        long quantiteActuelle = (existe == null)
                ? 0 : existe.getQuantite();

        if (quantiteActuelle + quantite >
                disponible.getQuantite()) {

            System.out.println("Stock insuffisant !");
            return;
        }

        if (existe != null) {

            existe.incrementerQuantite(quantite);

        } else {

            panier.add(new Element(
                    disponible.getArticle(), quantite));
        }

        System.out.println("Article ajoute au panier !");
    }
    public void mettreAjourQuantite(String reference,
                                    long nouvelleQuantite) {

        Element e = trouverArticle(reference);

        if (e == null) {
            System.out.println("Article introuvable !");
            return;
        }

        if (nouvelleQuantite <= 0) {
            System.out.println("Quantite invalide !");
            return;
        }

        e.setQuantite(nouvelleQuantite);
        System.out.println("Quantite modifiee !");
    }
    public void supprimerArticle(String reference) {

        Element e = trouverArticle(reference);

        if (e != null) {
            panier.remove(e);
            System.out.println("Article supprime !");
        } else {
            System.out.println("Article introuvable !");
        }
    }
    public void annulerCommande() {
        panier.clear();
        System.out.println("Panier vide !");
    }
    @Override
    public String toString() {

        return super.toString()
                + "\n===== MON PANIER =====\n"
                + panier.toString();
    }

    public void afficherMonPanier() {
        System.out.println(toString());
    }

    public void afficherStockCroissant(Stock stock) {
        stock.afficherCroissant();
    }
    public void afficherStockDecroissant(Stock stock) {
        stock.afficherDecroissant();
    }

    // Générer facture
    public double genererFacture() {

        double total = 0;

        String facture =
                "Article\tQuantite\tPrix unitaire\n";

        String path = "factures/";

        File dossier = new File(path);
        dossier.mkdirs();

        String file = path + "Facture_"
                + idFacture + ".txt";

        for (Element e : panier) {

            total += e.getPrixArticle() * e.getQuantite();

            facture += e.getReferenceArticle()
                    + "\t" + e.getQuantite()
                    + "\t" + e.getPrixArticle()
                    + "\n";
        }

        facture += "\n-------------------------\n";
        facture += "Total : " + total + " DT";
        try (BufferedWriter br =
        new BufferedWriter(new FileWriter(file))) {

    br.write(facture);

} catch (IOException e) {

    System.out.println("Erreur : " + e.getMessage());
}



        idFacture++;

        return total;
    }
    public void finaliserCommande(Stock stock) {

        if (panier.isEmpty()) {
            System.out.println("Votre panier est vide !");
            return;
        }
        for (Element e : panier) {

            Element disponible =
                    stock.trouverArticle(e.getReferenceArticle());

            if (disponible == null ||
                    e.getQuantite() > disponible.getQuantite()) {

                System.out.println("Stock insuffisant !");
                return;
            }
        }
        double total = genererFacture();
        System.out.println("Total de votre achat : "
                + total + " DT");
        for (Element e : panier) {
            Element disponible =
                    stock.trouverArticle(e.getReferenceArticle());
            disponible.decrementerQuantite(e.getQuantite());
            if (disponible.getQuantite() == 0) {
                stock.supprimerArticle(
                        e.getReferenceArticle());
            }
        }
        panier.clear();
        System.out.println("Commande finalisee avec succes !");
    }
}