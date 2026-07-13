package shopping_offers;

import java.util.ArrayList;
import java.util.List;

public class Client {
    public static void main(String[] args) {
        /**
         * price = [3,4]
         * special = [[1,2,3],[1,2,5]]
         * needs = [2,2]
         */

        List<Integer> price = new ArrayList<>();
        price.add(3);
        price.add(4);

        List<List<Integer>> special = new ArrayList<>();
        special.add(List.of(1,2,3));
        special.add(List.of(1,2,5));

        List<Integer> needs = new ArrayList<>();
        needs.add(2);
        needs.add(2);

        Solution solution = new Solution();
        int minPrice = solution.shoppingOffers(price, special, needs);
        System.out.println(minPrice);
    }
}
