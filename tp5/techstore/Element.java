public class Element {
    private Article article;
    private long quantite;
    public Element(Article article, long quantite) {
        this.article = article;
        this.quantite = quantite;
    }
    public Element(String nom, double prix, long quantite) {
        this.article = new Article(nom, prix);
        this.quantite = quantite;
    }
    public Article getArticle() {
        return article;
    }
    public void setArticle(Article article) {
        this.article = article;
    }
    public long getQuantite() {
        return quantite;
    }
    public void setQuantite(long quantite) {
        this.quantite = quantite;
    }
    public String getReferenceArticle() {
        return article.getReference();
    }
    public double getPrixArticle() {
        return article.getPrix();
    }
    public void incrementerQuantite(long q) {
        quantite += q;
    }
    public void decrementerQuantite(long q) {
        quantite -= q;
    }
    public void modifier(String nom, double prix, long quantite) {
        article.modifier(nom, prix);
        this.quantite = quantite;
    }
    @Override
    public String toString() {
        return article.toString()
                + " | Quantite : " + quantite;
    }
}