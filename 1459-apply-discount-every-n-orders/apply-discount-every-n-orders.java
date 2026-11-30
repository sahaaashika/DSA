class Cashier {
    int x = 0, n, dis;
    int[] price, pro;

    public Cashier(int n, int dis, int[] pro, int[] price) {
        this.n = n;
        this.dis = dis;
        this.price = price;
        this.pro = pro;
    }

    public double getBill(int[] product, int[] quan) {
        double total=0;
        x++;
        for (int i = 0; i < product.length; i++) {
            for (int j = 0; j < pro.length; j++) {
                if(product[i]==pro[j]){
                    total+=quan[i]*price[j];
                }
            }
        }
        if(x%n==0){
            return total-(total*dis/100);
        }
        return total;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */