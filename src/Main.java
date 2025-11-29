import java.util.*;

public class Main {
    public static void main(String[] args) {

        ProductManagement pm = new ProductManagement();

        List<Product> list = new ArrayList<>();
        list.add(new Product(3, "Phone", 1799.99));
        list.add(new Product(1, "Laptop", 2499.49));
        list.add(new Product(2, "Mouse", 19.99));

        System.out.println("Affichage simple ");
        pm.displayProducts(list, p -> System.out.println(p));

        System.out.println("\n Produits > 100€ ");
        pm.displayProductsByFilter(list, p -> p.getPrix() > 100, p -> System.out.println(p));

        System.out.println("\n Noms des produits ");
        System.out.println(pm.returnProductsNames(list, p -> p.getNom()));

        System.out.println("\n Création d'un produit via Supplier ");
        Product nouveau = pm.createProduct(() -> new Product(10, "Tablet", 300));
        System.out.println(nouveau);

        System.out.println("\n Tri par ID ");
        List<Product> sorted = pm.sortProductsById(list, Comparator.comparingInt(Product::getId));
        sorted.forEach(System.out::println);

        System.out.println("\n Conversion en Stream ");
        pm.convertToStream(list).forEach(System.out::println);
    }
}
