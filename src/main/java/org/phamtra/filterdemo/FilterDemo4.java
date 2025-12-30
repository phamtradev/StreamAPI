package org.phamtra.filterdemo;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

class Product {

    int id;
    String name;
    double price;

    public Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

}

public class FilterDemo4 {
    public static void main(String[] args) {

        List<Product> productLists = new ArrayList<Product>();

        productLists.add(new Product(1, "abc", 10000));
        productLists.add(new Product(2, "abcd", 12000));
        productLists.add(new Product(3, "abcde", 21000));
        productLists.add(new Product(4, "abcdef", 35000));
        productLists.add(new Product(5, "abcdefg", 5000));

        productLists.stream()
                .filter(p -> p.price > 10000 && p.price < 20000)
                .forEach(pr -> System.out.println(pr.price));
    }
}
