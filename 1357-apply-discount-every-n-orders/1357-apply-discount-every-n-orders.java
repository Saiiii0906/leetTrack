class Cashier {

    private int count;
    private final int n;
    private final int discount;
    private final int[] price;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.count = 0;
        this.price = new int[201];
        for(int i=0; i<products.length; i++){
            price[products[i]] = prices[i];
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        count++;
        double total = 0;
        for(int i=0; i< product.length; i++){
            total += (double) price[product[i]] * amount[i];
        }
        if(count % n==0){
            total = total * (100-discount)/100.0;
        }

        return total;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */