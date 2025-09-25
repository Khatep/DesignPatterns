package factory;

public class ChicagoStylePizzaStore extends PizzaStore {
    @Override
    public Pizza createPizza(String type, String size) {
        if (type.equalsIgnoreCase("cheese")) {
            return new ChicagoStyleCheesePizza("ChicagoStyleCheesePizza", size, 100);
        }
        return null;
    }
}
