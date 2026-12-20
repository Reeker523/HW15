package org.skypro.skyshop.basket;

import org.skypro.skyshop.product.Product;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class ProductBasket {

    private final Map<String, List<Product>> products =
            new TreeMap<>(String.CASE_INSENSITIVE_ORDER);

    public void addProduct(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Товар не может быть null");
        }

        products.computeIfAbsent(
                product.getName(),
                key -> new ArrayList<>()
        ).add(product);
    }

    public int getTotalPrice() {
        int total = 0;

        for (List<Product> productList : products.values()) {
            for (Product product : productList) {
                total += product.getPrice();
            }
        }

        return total;
    }

    public void printBasket() {
        if (products.isEmpty()) {
            System.out.println("Корзина пуста");
            return;
        }

        for (List<Product> productList : products.values()) {
            for (Product product : productList) {
                System.out.println(product);
            }
        }

        System.out.println("Итого: " + getTotalPrice() + " руб.");
    }

    public boolean containsProduct(String name) {
        return products.containsKey(name);
    }

    public List<Product> removeProduct(String name) {
        List<Product> removedProducts = products.remove(name);

        if (removedProducts == null) {
            return new ArrayList<>();
        }

        return new ArrayList<>(removedProducts);
    }

    public void clearBasket() {
        products.clear();
    }
}
