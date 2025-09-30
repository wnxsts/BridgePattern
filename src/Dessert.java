abstract class Dessert {
    protected final Topping topping; // «мост» — has-a ссылка на реализацию

    protected Dessert(Topping topping) {
        this.topping = topping;
    }

    public abstract void serve();

}
class Cake extends Dessert {
    public Cake(Topping topping) {
        super(topping);
    }

    @Override
    public void serve() {
        System.out.println(" Cake " + topping.addTopping());
    }
}

class IceCream extends Dessert {
    public IceCream(Topping topping) {
        super(topping);
    }

    @Override
    public void serve() {
        System.out.println(" IceCream " + topping.addTopping());
    }
}
class Donut extends Dessert {
    public Donut(Topping topping) {
        super(topping);
    }

    @Override
    public void serve() {
        System.out.println(" Donut " + topping.addTopping());
    }
}