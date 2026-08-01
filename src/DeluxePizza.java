public class DeluxePizza extends Pizza {

    public DeluxePizza(boolean veg) {
        super(veg);
        // Deluxe pizzas automatically include extra cheese and extra toppings
        super.addExtraCheese();
        super.addExtraToppings();
    }

    @Override
    public void addExtraCheese() {
        // Prevent adding cheese twice in Deluxe pizza
    }

    @Override
    public void addExtraToppings() {
        // Prevent adding toppings twice in Deluxe pizza
    }
}
