package superMarket;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RebateBundle implements IRebate {

    private final Map<Character, RebateBundleRule> REBATES = Map.of(
            'A', new RebateBundleRule(3, 20),
            'B', new RebateBundleRule(2, 15)
    );

    public int calculateRebate(List<Character> items) {
        {
            Map<Character, Integer> counts = new HashMap<>();

            // count items
            for (char item : items) {
                counts.merge(item, 1, Integer::sum);
            }

            int totalRebate = 0;

            for (Map.Entry<Character, RebateBundleRule> entry : REBATES.entrySet()) {
                char item = entry.getKey();
                RebateBundleRule rule = entry.getValue();

                int quantity = counts.getOrDefault(item, 0);
                int applicableTimes = quantity / rule.threshold;

                totalRebate += applicableTimes * rule.amount;
            }

            return totalRebate;
        }
    }
}
