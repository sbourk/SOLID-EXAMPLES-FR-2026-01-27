package superMarket;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Calculator implements ICalculator {
    private static final Map<Character, Integer> PRICES = new HashMap<>();

    static {
        PRICES.put('A', 50);
        PRICES.put('B', 30);
        PRICES.put('C', 20);
        PRICES.put('D', 15);
    }

    private final ArrayList<IRebate> rebateList;

    public Calculator(ArrayList<IRebate> rebateList) {
        this.rebateList = rebateList;
    }

    public int totalFor(List<Character> items) {
        int total = 0;
        for (char item : items) {
            Integer price = PRICES.get(item);

            if (price == null) {
                throw new IllegalArgumentException("Unknown item: " + item);
            }

            total += price;
        }
        return total;
    }

    public int rebatesFor(List<Character> items) {

        //// DEBUT DE L'EXEMPLE OPEN/CLOSE PRINCIPLE.
        // EN UTILISANT LA LISTE DE iREBATE - POUR AJOTUER UN RABAIS, NOUS N'AVONS QU'A CRÉER UNE NOUVELLE CLASS QUI IMPLÉMENTE iREBATE ET L'INSÉRER DANS LA LISTE DANS LE BUILDER DE L'APPLICATION (MAIN CLASS)
        int totalRebates = rebateList.stream().mapToInt(rebate -> rebate.calculateRebate(items)).sum();
        return totalRebates;

    }
}
