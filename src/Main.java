import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        ProductManagement manager = new ProductManagement();

        List<Product> products = new ArrayList<>();
        products.add(new Product(3, "Clavier", 149.99));
        products.add(new Product(1, "Souris", 89.50));
        products.add(new Product(4, "Ecran", 599.00));
        products.add(new Product(2, "Casque", 199.99));

        System.out.println("--- Tous les produits ---");
        manager.displayProducts(products, System.out::println);

        System.out.println("\n--- Produits avec prix > 100 ---");
        manager.displayProductsByFilter(products, p -> p.getPrix() > 100, System.out::println);

        System.out.println("\n--- Noms des produits ---");
        String names = manager.returnProductsNames(products, Product::getNom);
        System.out.println(names);

        System.out.println("\n--- Créer un nouveau produit ---");
        Product newProduct = manager.createProduct(() -> new Product(5, "Webcam", 79.90));
        System.out.println(newProduct);

        System.out.println("\n--- Produits triés par ID ---");
        List<Product> sorted = manager.sortProductsById(products, Comparator.comparingInt(Product::getId));
        sorted.forEach(System.out::println);

        System.out.println("\n--- Conversion en Stream et affichage ---");
        manager.convertToStream(products).forEach(System.out::println);
    }
}
