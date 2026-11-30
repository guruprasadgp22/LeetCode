class Cashier {
    int k;
    int n;
    int discount;
    HashMap<Integer, Integer> map;


    public Cashier(int n, int discount, int[] products, int[] prices) {
        k = 0;
        this.n = n;
        this.discount = discount;
        map = new HashMap<>();
        for(int i=0;i<products.length;i++) {
            map.put(products[i], prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        double total = 0;
        k++;

        for(int i=0;i<product.length;i++) {
            int qnt = amount[i];
            int id = product[i];

            total += qnt * map.get(id);
        }

        if(k % n == 0) {
            total = (total * (100 - discount)/100);
        }

        return total;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */
