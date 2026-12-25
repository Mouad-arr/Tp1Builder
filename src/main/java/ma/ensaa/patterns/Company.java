package ma.ensaa.patterns;

import java.util.ArrayList;
import java.util.List;

public class Company {
    private final String ceo;
    private final List<Factory> factories;

    private Company(Builder builder) {
        this.ceo = builder.ceo;
        this.factories = builder.factories;
    }

    public String report(){
        StringBuilder sb = new StringBuilder();
        sb.append(ceo.replace(" ","")).append(":|");
        for(Factory factory : factories){
            sb.append(factory.report()).append(", ");
        }
        sb.replace(sb.length()-2,sb.length(),"|");
        return sb.toString();
    }

    public int currentProductionCapacity() {
        int totalCapacity = 0;
        for (Factory factory : factories) {
            totalCapacity+= factory.getCapacity();
        }
        return totalCapacity;
    }

    public static Builder builder(){
        return new Builder();
    }

    public static class Builder {

        private String ceo = "";
        private final List<Factory> factories = new ArrayList<>();

        public Builder ceo(String ceo) {
            this.ceo = ceo;
            return this;
        }

        public Builder factory(String pays , String ...factories) {
            this.factories.add(
                    Factory.builder()
                            .pays(pays)
                            .factories(factories)
                            .build()
            );
            return this;
        }

        public Company build() {
            return new Company(this);
        }

    }
}
