package superMarket;

import java.util.List;

public interface ICalculator {
    int totalFor(List<Character> items);

    int rebatesFor(List<Character> items);
}
