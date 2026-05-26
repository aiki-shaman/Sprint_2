package service;

import model.Food;

public class ShoppingCart {

    private Food[] foods;

    public ShoppingCart(Food[] foods) {
        this.foods = foods;
    }

    public double getTotalPriceWithoutDiscount() {
        double totalPrice = 0;

        for (int i = 0; i < foods.length; i++) {
            Food food = foods[i];
            totalPrice = totalPrice + food.getAmount() * food.getPrice();
        }

        return totalPrice;
    }

    public double getTotalPriceWithDiscount() {
        double totalPrice = 0;

        for (int i = 0; i < foods.length; i++) {
            Food food = foods[i];

            double priceWithoutDiscount = food.getAmount() * food.getPrice();
            double discount = food.getDiscount();
            double priceWithDiscount = priceWithoutDiscount * (100 - discount) / 100;

            totalPrice = totalPrice + priceWithDiscount;
        }

        return totalPrice;
    }

    public double getVegetarianTotalPriceWithoutDiscount() {
        double totalPrice = 0;

        for (int i = 0; i < foods.length; i++) {
            Food food = foods[i];

            if (food.isVegetarian()) {
                totalPrice = totalPrice + food.getAmount() * food.getPrice();
            }
        }

        return totalPrice;
    }
}