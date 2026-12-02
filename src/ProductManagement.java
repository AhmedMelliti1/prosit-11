import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Stream;


public class ProductManagement implements Management {

    @Override
    public void displayProducts(List<Product> products, Consumer<Product> con) {
        products.forEach(con);
    }

    @Override
    public void displayProductsByFilter(List<Product> products, Predicate<Product> pre, Consumer<Product> con) {
        for (Product p : products) {
            if (pre.test(p)) con.accept(p);
        }
    }

    @Override
    public String returnProductsNames(List<Product> products, Function<Product, String> fun) {
        String result = "";
        for (int i = 0; i < products.size(); i++) {
            if (i > 0) result += ", ";
            result += fun.apply(products.get(i));
        }
        return result;
    }

    @Override
    public Product createProduct(Supplier<Product> sup) {
        return sup.get();
    }

    @Override
    public List<Product> sortProductsById(List<Product> products, Comparator<Product> com) {
        List<Product> sorted = new ArrayList<>(products);
        Collections.sort(sorted, com);
        return sorted;
    }

    @Override
    public Stream<Product> convertToStream(List<Product> products) {
        return products.stream();
    }
}
