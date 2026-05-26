import model.Apple;
import model.Food;
import model.Meat;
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

        ShoppingCart shoppingCart = new ShoppingCart(foods);

        System.out.println("Общая сумма без скидки: " + shoppingCart.getTotalPriceWithoutDiscount());
        System.out.println("Общая сумма со скидкой: " + shoppingCart.getTotalPriceWithDiscount());
        System.out.println("Сумма вегетарианских продуктов без скидки: " + shoppingCart.getVegetarianTotalPriceWithoutDiscount());
    }
}