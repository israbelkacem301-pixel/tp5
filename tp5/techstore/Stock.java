import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class Stock {

    private ArrayList<Element> articleList;

    public Stock() {
        articleList = new ArrayList<>();
    }

    // Constructeur avec une liste
    public Stock(ArrayList<Element> articleList) {
        this.articleList = articleList;
    }

    public ArrayList<Element> getArticleList() {
        return articleList;
    }

    public void setArticleList(ArrayList<Element> articleList) {
        this.articleList = articleList;
    }

    public int getArticleNb() {
        return articleList.size();
    }

    // Ajouter
    public void ajouterArticle(Element e) {
        articleList.add(e);
    }

    // Rechercher
    public Element trouverArticle(String reference) {

        for (Element e : articleList) {

            if (e.getArticle().getReference().equals(reference)) {
                return e;
            }
        }

        return null;
    }

    // Supprimer
    public void supprimerArticle(String reference) {

        Element e = trouverArticle(reference);

        if (e != null) {
            articleList.remove(e);
        }
    }

    // Modifier
    public void modifierArticle(String reference,
                                String nom,
                                double prix,
                                long quantite) {

        Element e = trouverArticle(reference);

        if (e != null) {
            e.modifier(nom, prix, quantite);
        }
    }

    // Afficher le stock
    @Override
    public String toString() {

        String description = "";

        for (Element e : articleList) {
            description += e.toString() + "\n";
        }

        return description;
    }

    // Convertir la liste en tableau
    public Element[] filtrerPrix() {

        Element[] tableau =
                new Element[getArticleNb()];

        for (int i = 0; i < getArticleNb(); i++) {
            tableau[i] = articleList.get(i);
        }

        Arrays.sort(tableau, new SortbyPrice());

        return tableau;
    }

    public String toString(Element[] articleTable) {

        String description = "";

       for (Element article : articleTable) {
    description += article.toString() + "\n";
}

        return description;
    }

    // Prix croissant
    public void afficherCroissant() {

        Element[] tableau = filtrerPrix();

        System.out.println(toString(tableau));
    }

    // Prix décroissant
    public void afficherDecroissant() {

        Element[] tableau = filtrerPrix();

        Arrays.sort(tableau,
                Collections.reverseOrder(new SortbyPrice()));

        System.out.println(toString(tableau));
    }
}