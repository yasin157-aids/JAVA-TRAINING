package day16;

import java.util.ArrayList;

public class ShoppingList {
    public static void main(String[] args) {

        ArrayList<String> shopping = new ArrayList<>();

        // Adding 6 elements
        shopping.add("lays");
        shopping.add("Bread");
        shopping.add("drinks");
        shopping.add("papers");
        shopping.add("Sugar");
        shopping.add("noodles");

        System.out.println("Shopping List: " + shopping);

        shopping.set(1, "Biscuits");
        System.out.println("After updating 2nd item: " + shopping);

        System.out.println("5th element exists: " +shopping.contains(shopping.get(4)));

        shopping.remove(3);

        System.out.println("Final Shopping List: " + shopping);
    }
}