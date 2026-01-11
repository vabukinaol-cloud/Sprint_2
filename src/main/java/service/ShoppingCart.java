package service;

import model.Food;

public class ShoppingCart {

    private Food[] foods;// Массив продуктов в корзине
    public ShoppingCart(Food[] foods) {
        this.foods = foods;
        }

    public double getTotalPriceNoSale() {// общая сумма без скидки
        double sum = 0;
        for (int i = 0; i < foods.length; i = i + 1) {
            sum = sum + foods[i].getTotalPrice();
        }
        return sum;
}
    public double getTotalPriceSale() {// общая сумма с учетом скидки
        double sum = 0;
        for (int i = 0; i < foods.length; i = i + 1) {
            double price = foods[i].getTotalPrice();
            double discount = foods[i].getDiscount();
            double discountValue = price * discount / 100; // считаем размер скидки
            double finalPrice = price - discountValue; // считаем итоговую цену
            sum = sum + finalPrice;
        }
        return sum;
    }

    public double getVegetarianTotalPrice() {// сумма вегетарианских продуктов без скидки
        double sum = 0;
        for (int i = 0; i < foods.length; i = i + 1) {
            if (foods[i].isVegetarian()) {
                sum = sum + foods[i].getTotalPrice();
            }
        }
        return sum;
    }
}