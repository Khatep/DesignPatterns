package factory;

public abstract class PizzaStore {
    
    public final Pizza orderPizza(String type, String size) {
        Pizza pizza = createPizza(type, size);
        pizza.preparePizza();
        pizza.bakePizza();
        pizza.cutPizza();
        pizza.boxPizza();
        pizza.giveOutPizza();
        return pizza;
    }
    
    public abstract Pizza createPizza(String type, String size);
}
