package model;

public abstract class Food implements Discountable  {
    protected int amount;//количество продуктов кг
    protected double price;// цена
    protected boolean isVegetarian;// вегетерианский ли продукт

public double getTotalPrice() { //стоимость продуктов без скидки
    return amount * price;
}

public boolean isVegetarian() {//проверка на вегетиранский ли продукт
    return isVegetarian;
}
}
