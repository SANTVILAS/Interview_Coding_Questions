package module10_java8_Streams;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class Transaction {

    private String category;
    private double amount;

    public Transaction(String category, double amount) {
        this.category = category;
        this.amount = amount;
    }

    public String getCategory() {
        return category;
    }

    public double getAmount() {
        return amount;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "category='" + category + '\'' +
                ", amount=" + amount +
                '}';
    }
}

public class Test19_Transaction_Good {



    public static void main(String[] args) {


        //calculate bthe total amount spend omn food



        List<Transaction> transactions = Arrays.asList(

                new Transaction("Food", 250.50),

                new Transaction("Shopping", 1200.00),

                new Transaction("Travel", 800.75),

                new Transaction("Food", 150.25),

                new Transaction("Bills", 3000.00)
        );

       // transactions.forEach(System.out::println);


        double sum=transactions.stream()
                .filter(transaction->transaction.getCategory().equals("Food"))
                .mapToDouble(Transaction::getAmount)
                .sum();

        System.out.println(sum);

        //calculate avg expense among all category

        double avgSum=transactions.stream()
                .mapToDouble(Transaction::getAmount)
                .average().orElse(0.0);

        System.out.println(avgSum);


        System.out.println("=================");

        Map<String, Double> result =
                transactions.stream()
                        .collect(Collectors.groupingBy(
                                Transaction::getCategory,
                                Collectors.summingDouble(
                                        Transaction::getAmount)));
        System.out.println(result);



    }
}