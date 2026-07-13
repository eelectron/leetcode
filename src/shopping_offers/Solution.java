package shopping_offers;

import java.util.ArrayList;
import java.util.List;

class Solution {
    private final int MAX_PRICE = (int) 1e6;

    public int shoppingOffers(List<Integer> price, List<List<Integer>> special, List<Integer> needs) {
        int n = price.size();
        int sn = special.size();
        int minPrice = shoppingOffers(0, price, special, needs);
        return minPrice;
    }

    private int shoppingOffers(int start, List<Integer> price, List<List<Integer>> special, List<Integer> needs) {
        int n = special.size();

        // price of each item
        if (start == n) {
            int total = 0;
            for (int i = 0; i < needs.size(); i++) {
                total += needs.get(i) * price.get(i);
            }
            return total;
        }

        int minPrice = MAX_PRICE;

        // don't take offer
        int excludeOffer = shoppingOffers(start + 1, price, special, needs);

        // include offer if every item is atmost in needed
        List<Integer> offer = special.get(start);
        boolean canBeIncluded = true;
        int offerSize = offer.size();
        for (int i = 0; i < offer.size() - 1; i++) {
            if (offer.get(i) > needs.get(i)) {
                canBeIncluded = false;
                break;
            }
        }

        int includeOffer = MAX_PRICE;
        if (canBeIncluded) {
            includeOffer = offer.get(offer.size() - 1);

            // copy needs
            List<Integer> copyNeeds = new ArrayList<>(needs);

            // reduce needs
            for (int i = 0; i < needs.size(); i++) {
                copyNeeds.set(i, copyNeeds.get(i) - offer.get(i));
            }

            includeOffer += shoppingOffers(start, price, special, copyNeeds);
        }

        minPrice = Math.min(includeOffer, excludeOffer);
        return minPrice;
    }
}
