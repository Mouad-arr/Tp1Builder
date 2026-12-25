package ma.ensaa.patterns;

import java.util.ArrayList;
import java.util.List;

public class Factory {
    private final String pays;
    private final List<Warehouse> warehouses;

    private Factory(Builder builder) {
        this.pays = builder.pays;
        this.warehouses = builder.warehouses;
    }

    public String report(){
        StringBuilder sb = new StringBuilder();
        sb.append(this.pays.charAt(0)).append(":<");
        for(int i=0;i<warehouses.size();i++){
            sb.append(this.pays.charAt(0))
                    .append("e").
                    append(i + 1).
                    append(":").
                    append(warehouses.get(i).toString()).
                    append(",");
        }
        sb.replace(sb.length()-1,sb.length(),">");
        return sb.toString();
    }

    public int getCapacity() {
        int totalCapacity = 0;
        for (Warehouse warehouse : warehouses) {
            totalCapacity += warehouse.getStocks();
        }
        return totalCapacity;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private  String pays = "";
        private final List<Warehouse> warehouses = new ArrayList<>();

        public Builder pays(String pays) {
            this.pays = pays;
            return this;
        }

        public Builder factories(String ...warehouses) {
            if(warehouses == null || warehouses.length %2 != 0) {
                throw new IllegalArgumentException("Incorrect number of arguments for warehouses. Each warehouse should have stocks and employees.");
            }
            for (int i=0;i<warehouses.length;i+=2) {
               this.warehouses.add(
                       Warehouse.builder()
                               .stocks(Integer.parseInt(warehouses[i]))
                               .employees(Integer.parseInt(warehouses[i+1]))
                               .build()
               );
            }
            return this;
        }

        public Factory build() {
            return new Factory(this);
        }
    }

}
