package ma.ensaa.patterns;

public class Warehouse {

    private int stocks;
    private int employees;

    private Warehouse(Builder builder) {
        this.stocks = builder.stocks;
        this.employees = builder.employees;
    }

    public String toString(){
        return stocks + "-" + employees;
    }

    public int getStocks() {
        return stocks;
    }

    public int getEmployees() {
        return employees;
    }

    public void setStocks(int stocks) {
        this.stocks = stocks;
    }

    public void setEmployees(int employees) {
        this.employees = employees;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private int stocks = 0;
        private int employees = 0;

        public Builder stocks(int stocks) {
            this.stocks = stocks;
            return this;
        }

        public Builder employees(int employees) {
            this.employees = employees;
            return this;
        }

        public Warehouse build() {
            return new Warehouse(this);
        }
    }

}
