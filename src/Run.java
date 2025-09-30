public class Run {
    public  void run() {
        Dessert cake = new Cake(new ChocolateTopping());
        Dessert donut = new Donut(new StrawberryTopping());
        Dessert iceCream = new IceCream(new CaramelTopping());

        cake.serve();
        donut.serve();
        iceCream.serve();
    }
}