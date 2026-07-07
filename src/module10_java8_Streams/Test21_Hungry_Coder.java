package module10_java8_Streams;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Test21_Hungry_Coder {

    // Product Class
    static class Product {

        private String name;
        private String category;
        private int price;

        public Product(String name,
                       String category,
                       int price) {

            this.name = name;
            this.category = category;
            this.price = price;
        }

        public String getName() {
            return name;
        }

        public String getCategory() {
            return category;
        }

        public int getPrice() {
            return price;
        }

        @Override
        public String toString() {

            return "Product{" +
                    "name='" + name + '\'' +
                    ", category='" + category + '\'' +
                    ", price=" + price +
                    '}';
        }
    }

    public static void main(String[] args) {

        // concept-1 Immutable List
        var immutableList =
                Stream.of("red", "green", null)
                        .toList();

        System.out.println(immutableList);

        // concept-2 Modifiable List
        var modifiableList =
                Stream.of("red", "green", null)
                        .collect(Collectors.toList());

        modifiableList.add("Yellow");

        System.out.println(modifiableList);

        modifiableList.set(2, "orange");

        System.out.println(modifiableList);

        // Product List
        List<Product> products = List.of(

                new Product(
                        "iPhone 15",
                        "Mobile",
                        80000),

                new Product(
                        "Samsung TV",
                        "Electronics",
                        55000),

                new Product(
                        "Dell Laptop",
                        "Electronics",
                        70000),

                new Product(
                        "Nike Shoes",
                        "Fashion",
                        5000),

                new Product(
                        "Apple Watch",
                        "Wearable",
                        35000)
        );

        // concept-3 Grouping Products by Category

        Map<String, List<Product>>
                groupedProductByCategory =

                products.stream()

                        .collect(Collectors.groupingBy(
                                Product::getCategory));

        System.out.println(
                groupedProductByCategory);

        // concept-4 Total Price By Category

        Map<String, Integer>
                totalPriceByCategory =

                products.stream()

                        .collect(Collectors.groupingBy(
                                Product::getCategory,

                                Collectors.summingInt(
                                        Product::getPrice)
                        ));

        System.out.println(
                totalPriceByCategory);

        // concept-5 Average Price By Category
        System.out.println("=========================================");
        Map<String, Double>
                averageByCategory =

                products.stream()

                        .collect(Collectors.groupingBy(
                                Product::getCategory,

                                Collectors.averagingDouble(
                                        Product::getPrice)
                        ));

        System.out.println(
                averageByCategory);


        //couting

        System.out.println("=========================================");
        Map<String, Long>
                coutingByCategory =

                products.stream()

                        .collect(Collectors.groupingBy(
                                Product::getCategory,

                                Collectors.counting()
                        ));

        System.out.println(
                coutingByCategory);


        //filtering and mapping

        List<Product> listOfProduct =products.stream().filter(product -> product.price>50000).collect(Collectors.toList());
        System.out.println(listOfProduct);

        System.out.println("=============================");

        List<String> listOfCatgory =products.stream().map(Product::getCategory).collect(Collectors.toList());
        System.out.println(listOfCatgory);

          //partition by

        System.out.println("============Partition==============");

        var partitionBy=products.stream().collect(Collectors.partitioningBy(product -> product.getPrice()>50000));
        System.out.println(partitionBy);
    }

}