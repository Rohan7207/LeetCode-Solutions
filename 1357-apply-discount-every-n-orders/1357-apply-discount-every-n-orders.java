// Problem: Apply Discount Every N Orders
// Link: https://leetcode.com/problems/apply-discount-every-n-orders/?envType=daily-question&envId=2026-11-30
// Difficulty: Medium

// Approach:
// 1. Use a HashMap to store the price of each product.
//    Key   -> Product ID
//    Value -> Product price
//
// 2. Maintain a counter nthCustomer to track the current customer.
//    Initially, it is 1.
//
// 3. For every getBill() call:
//    - Iterate through the purchased products.
//    - Get each product's price from the HashMap.
//    - Multiply the price by its quantity.
//    - Add it to the total bill.
//
// 4. Check whether the current customer is the nth customer.
//    - If yes, apply the discount and reset the counter to 1.
//    - Otherwise, increment the counter.
//
// 5. Return the final bill.

// Time Complexity: Constructor - O(P), getBill() - O(k)
// Space Complexity: O(P)


class Cashier {

    private int n;
    private int discount;
    private Map<Integer, Integer> map;
    private int nthCustomer = 1;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        map = new HashMap<>();

        int len = products.length;

        for (int i = 0; i < len; i++) {
            map.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {
        double res = 0;

        int len = product.length;
        for (int i = 0; i < len; i++) {
            res += (map.get(product[i]) * amount[i]);
        }

        if (nthCustomer == n) {
            res = res * ((100.0 - discount) / 100);
            nthCustomer = 1;
        } else {
            nthCustomer++;
        }


        return res;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */
