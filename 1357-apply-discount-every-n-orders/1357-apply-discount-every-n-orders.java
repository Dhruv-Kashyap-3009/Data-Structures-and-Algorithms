class Cashier {
    int n, discount, customers = 0;
    int[] products, prices;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.products = products;
        this.prices = prices;
    }

    public double getBill(int[] product, int[] amount) {
        customers++;
        long bill = 0;

        for (int i = 0; i < product.length; i++) {
            for (int j = 0; j < products.length; j++) {
                if (products[j] == product[i]) {
                    bill += (long) prices[j] * amount[i];
                    break;
                }
            }
        }

        if (customers % n == 0)
            return bill * (100 - discount) / 100.0;
        return bill;
    }
}