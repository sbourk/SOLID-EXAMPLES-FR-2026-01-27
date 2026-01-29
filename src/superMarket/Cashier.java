package superMarket;

import java.util.*;

public class Cashier implements ICashier {
    private final Set<Character> validItems = new HashSet<>(List.of('A', 'B', 'C', 'D'));
    private ICalculator calculate;

    public Cashier(ICalculator calculate) {
        this.calculate = calculate;
    }


    @Override
    public void scanGrocery(String list) {
        List<Character> items = new ArrayList<>();
        items = scan(list);

        int subtotal = calculate.totalFor(items);
        int totalRebate = calculate.rebatesFor(items);

        System.out.println("Grocery List: " + list);  //ICI - ON BRISE LE PRINCIPE SRP (SINGLE RESPONSIBILITY)
        System.out.println("Subtotal: " + subtotal);
        System.out.println("Total Rebates: " + totalRebate);

        System.out.println("Total Due: " + (subtotal- totalRebate));
    }


    private List<Character> scan(String list) {
        if (list == null) throw new IllegalArgumentException("list cannot be null");

        List<Character> result = new ArrayList<>();

        String trimmed = list.trim();
        for (int i = 0; i < trimmed.length(); i++) {
            char c = Character.toUpperCase(trimmed.charAt(i));

            if (Character.isWhitespace(c)) {
                continue; // allow spaces like "A A B"
            }

            if (!validItems.contains(c)) {
                throw new IllegalArgumentException("Invalid item '" + c + "'. Valid items are: " + validItems);
            }

            result.add(c);
        }

        return result;
    }
}
