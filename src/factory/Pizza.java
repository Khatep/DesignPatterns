package factory;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Pizza {
    private String name;
    private String size;
    private Integer price;

    @Override
    public String toString() {
        return "{name=" + name + ", size=" + size + ", price=" + price + '}';
    }

    public void preparePizza() {
        System.out.println("Pizza prepared");
    }

    public void bakePizza() {
        System.out.println("Baking " + this + " pizza");
    }

    public void cutPizza() {
        System.out.println("Cutting " + this +  " pizza");
    }

    public void boxPizza() {
        System.out.println("Boxing " + this + " pizza");
    }

    public void giveOutPizza() {
        System.out.println("Giving out " + this + " pizza");
    }
}
