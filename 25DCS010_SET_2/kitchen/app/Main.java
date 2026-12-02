package kitchen.app;

import kitchen.model.Counter;
import kitchen.model.DaySales;
import kitchen.model.DineInCounter;
import kitchen.model.OnlineCounter;

public class Main {
    public static void main(String[] args) throws InterruptedException {

        DaySales sales = new DaySales();

        Counter[] counters = {
                new DineInCounter(
                        new String[] { "Pizza", "Soup", "Sushi", "Pasta" }, sales),

                new OnlineCounter(
                        new String[] { "Soup", "Pasta", "Burger", "Pizza" }, sales)
        };

        Thread[] threads = new Thread[2];

        for (int i = 0; i < 2; i++) {
            threads[i] = new Thread(counters[i], counters[i].getName());
            threads[i].start();
        }

        for (int i = 0; i < 2; i++) {
            threads[i].join();
        }

        int rejected = 0;

        System.out.println("---- Day summary ----");

        for (Counter c : counters) {
            System.out.println(c.getName() + ": " + c.getBills()
                    + " bill(s), " + c.getRejected()
                    + " rejected, Rs. " + c.getAmount());

            rejected += c.getRejected();
        }

        System.out.println("Total bills: " + sales.getBillCount());
        System.out.println("Rejected: " + rejected);
        System.out.println("Day total: Rs. " + sales.getTotal());
    }
}
