public interface Topping {
    String addTopping();
}

class ChocolateTopping implements Topping {
    @Override
    public String addTopping() {
        return "with Chocolate";
    }
}

class StrawberryTopping implements Topping {
    @Override
    public String addTopping() {
        return "with Strawberry";
    }
}

class CaramelTopping implements Topping {
    @Override
    public String addTopping() {
        return "with Caramel";
    }
}
