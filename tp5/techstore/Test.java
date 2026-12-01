import java.util.Scanner;

public class Test {

    // Menu administrateur
    public static void menuGerant(Administrateur admin,
                                  Scanner sc) {

        int choix;

        do {

            System.out.println("\n===== MENU GERANT =====");
            System.out.println("1. Ajouter un article");
            System.out.println("2. Modifier un article");
            System.out.println("3. Supprimer un article");
            System.out.println("4. Afficher le stock");
            System.out.println("5. Afficher stock croissant");
            System.out.println("6. Afficher stock decroissant");
            System.out.println("0. Retour");

            System.out.print("Votre choix : ");
            choix = sc.nextInt();
            sc.nextLine();

            switch (choix) {

                case 1:

                    System.out.print("Nom : ");
                    String nom = sc.nextLine();

                    System.out.print("Prix : ");
                    double prix = sc.nextDouble();

                    System.out.print("Quantite : ");
                    long q = sc.nextLong();
                    sc.nextLine();

                    admin.ajouterArticle(nom, prix, q);
                    break;

                case 2:

                    System.out.print("Reference : ");
                    String ref = sc.nextLine();

                    System.out.print("Nouveau nom : ");
                    nom = sc.nextLine();

                    System.out.print("Nouveau prix : ");
                    prix = sc.nextDouble();

                    System.out.print("Nouvelle quantite : ");
                    q = sc.nextLong();
                    sc.nextLine();

                    admin.modifierArticle(ref, nom, prix, q);
                    break;

                case 3:

                    System.out.print("Reference : ");
                    ref = sc.nextLine();

                    admin.supprimerArticle(ref);
                    break;

                case 4:

                    admin.afficherStock();
                    break;

                case 5:

                    admin.getStock().afficherCroissant();
                    break;

                case 6:

                    admin.getStock().afficherDecroissant();
                    break;

                case 0:

                    System.out.println("Retour au menu principal");
                    break;

                default:

                    System.out.println("Choix invalide !");
            }

        } while (choix != 0);
    }


    public static void menuClient(Client client,
                                  Stock stock,
                                  Scanner sc) {

        int choix;

        do {

            System.out.println("\n===== BONJOUR CHER/CHERE CLIENT(E) =====");

            System.out.println("0 : Ajouter un article au panier");
            System.out.println("1 : Consulter mon panier");
            System.out.println("2 : Consulter les articles en stock");
            System.out.println("3 : Mettre a jour la quantite");
            System.out.println("4 : Supprimer un article");
            System.out.println("5 : Finaliser la commande");
            System.out.println("6 : Annuler la commande");
            System.out.println("7 : Quitter");

            System.out.print("Votre choix : ");
            choix = sc.nextInt();
            sc.nextLine();

            switch (choix) {

                case 0:

                    System.out.print("Reference : ");
                    String ref = sc.nextLine();

                    System.out.print("Quantite souhaitee : ");
                    long q = sc.nextLong();
                    sc.nextLine();

                    client.ajouterAuPanier(stock, ref, q);
                    break;

                case 1:

                    client.afficherMonPanier();
                    break;

                case 2:

                    System.out.println("===== STOCK =====");
                    System.out.println(stock);

                    System.out.println("1. Croissant");
                    System.out.println("2. Decroissant");

                    int tri = sc.nextInt();
                    sc.nextLine();

                    if (tri == 1) {
                        client.afficherStockCroissant(stock);
                    } else if (tri == 2) {
                        client.afficherStockDecroissant(stock);
                    }

                    break;

                case 3:

                    System.out.print("Reference : ");
                    ref = sc.nextLine();

                    System.out.print("Nouvelle quantite : ");
                    q = sc.nextLong();
                    sc.nextLine();

                    client.mettreAjourQuantite(ref, q);
                    break;

                case 4:

                    System.out.print("Reference : ");
                    ref = sc.nextLine();

                    client.supprimerArticle(ref);
                    break;

                case 5:

                    client.finaliserCommande(stock);
                    break;

                case 6:

                    client.annulerCommande();
                    break;

                case 7:

                    System.out.println("Retour au menu principal");
                    break;

                default:

                    System.out.println("Choix invalide !");
            }

        } while (choix != 7);
    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Adresse adresse =
                new Adresse("Monastir", 5000);

        Stock stock = new Stock();
        Administrateur admin =
                new Administrateur(
                        "12345678",
                        "Admin",
                        "TechStore",
                        adresse,
                        stock
                );
        Client client =
                new Client(
                        "87654321",
                        "Client",
                        "Ahmed",
                        adresse
                );

        int choix;

        do {

            System.out.println("\n==========================");
            System.out.println("       TECHSTORE");
            System.out.println("==========================");

            System.out.println("0 : Gerant");
            System.out.println("1 : Client");
            System.out.println("2 : Quitter");

            System.out.print("Votre choix : ");
            choix = sc.nextInt();
            sc.nextLine();

            switch (choix) {

                case 0:

                    menuGerant(admin, sc);
                    break;

                case 1:

                    menuClient(client, stock, sc);
                    break;

                case 2:

                    System.out.println("Merci de votre visite !");
                    break;

                default:

                    System.out.println("Choix invalide !");
            }

        } while (choix != 2);

        sc.close();
    }
}