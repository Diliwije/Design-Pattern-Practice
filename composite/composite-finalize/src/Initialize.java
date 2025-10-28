public class Initialize {
    public static void main(String[] args) {
        Services service = new Services();
        service.WrapUpOrder(
                new CompositeBox(
                        new Bottle("Title", 250)
                ),
                new CompositeBox(
                        new CompositeBox(
                                new Bottle("Title 2", 500)
                        )
                ),
                new Bottle("Title 3", 450)
        );

        double v = service.CalculateTotal();
        System.out.println(v);
    }
}