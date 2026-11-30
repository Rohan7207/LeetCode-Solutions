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

        for(int i = 0; i < len; i++) {
            map.put(products[i], prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        double res = 0;

        int len = product.length;
        for(int i = 0; i < len; i++) {
            res += (map.get(product[i]) * amount[i]);
        }

        if(nthCustomer == n) {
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