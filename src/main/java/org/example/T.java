package org.example;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

class Fruit {
    private String name;
    private Double weight;
    private Double price;
    private Double discount;

    public Fruit(String name, Double weight, Double price, Double discount) {
        this.name = name;
        this.weight = weight;
        this.price = price;
        this.discount = discount;
    }
    public Fruit(String name, Double weight, Double price) {
        this.name = name;
        this.weight = weight;
        this.price = price;
        this.discount = 1.0;
    }
    public Fruit() {
    }
    public String getName() {
        return name;
    }
    public Double getWeight() {
        if (weight == null) {
            return 0.0;
        }
        return weight;
    }
    public Double getPrice() {
        if (price == null) {
            return 0.0;
        }
        return price;
    }
    public Double getDiscount() {
        if(discount == null){
            return 1.0;
        }
        return discount;
    }

    public void setName(String name) {
        this.name = name;
    }
    public void setWeight(Double weight) {
        this.weight = weight;
    }
    public void setPrice(Double price) {
        this.price = price;
    }
    public void setDiscount(Double discount) {
        this.discount = discount;
    }
}

public class T {

    public static void main(String[] args) {

        Fruit apple = new Fruit("苹果", 100.0, 8.0);
        Fruit strawberry = new Fruit("草莓", 200.0, 13.0);
        Fruit mango = new Fruit("芒果", 3.0, 20.0);

        List<Fruit> arrayList = new ArrayList<>();
        arrayList.add(apple);
        arrayList.add(strawberry);

        System.out.println("苹果+草莓： " + sumAll(arrayList, false));

        arrayList.add(mango);
        System.out.println("苹果+草莓+芒果： " + sumAll(arrayList, false));

        strawberry.setDiscount(0.8);
        System.out.println("苹果+草莓*0.8+芒果： " + sumAll(arrayList, false));

        System.out.println("苹果+草莓*0.8+芒果 满减之后： " + sumAll(arrayList, true));
    }

    private static BigDecimal sumAll(List<Fruit> arrayList, boolean b) {
        if (arrayList == null || arrayList.isEmpty()) {
            return BigDecimal.ZERO;
        }
        BigDecimal sum = BigDecimal.ZERO;
        for (Fruit fruit : arrayList) {
            sum = sum.add(BigDecimal.valueOf(fruit.getWeight())
                            .multiply(BigDecimal.valueOf(fruit.getPrice())
                            .multiply(BigDecimal.valueOf(fruit.getDiscount()))));
        }
        if (b) {
            BigDecimal reduction = sum.divideToIntegralValue(new BigDecimal("100"))
                    .multiply(new BigDecimal("10"));
            sum = sum.subtract(reduction);
        }
        return sum.setScale(2, BigDecimal.ROUND_HALF_UP);
    }

}
