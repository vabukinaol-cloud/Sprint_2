import model.Apple;
import model.Meat;
import model.Food;
import model.constants.Colour;
import service.ShoppingCart;

public class Main {

    public static void main(String[] args) {

        Meat meat = new Meat(5, 100);
        Apple redApples = new Apple(10, 50, Colour.RED);
        Apple greenApples = new Apple(8, 60, Colour.GREEN);

        Food[] foods = new Food[3];
        foods[0] = meat;
        foods[1] = redApples;
        foods[2] = greenApples;

        ShoppingCart cart = new ShoppingCart(foods);

        System.out.println(cart.getTotalPriceNoSale());
        System.out.println(cart.getTotalPriceSale());
        System.out.println(cart.getVegetarianTotalPrice());
    }
}
