package model;

import model.constants.Colour;
import model.constants.Discount;

public class Apple extends Food {

    private String colour; // Цвет яблок

    public Apple(int amount, double price, String colour) {
        this.amount = amount;
        this.price = price;
        this.colour = colour;
        this.isVegetarian = true; // яблоки вегетарианские
    }

    @Override
    public double getDiscount() {
        if (Colour.RED.equals(colour)) {
            return Discount.RED_APPLE_SALE;
        }
        return 0;
    }
}
