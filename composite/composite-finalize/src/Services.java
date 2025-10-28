public class Services {

    private Box box;
    public Services() {

    }

    public  void WrapUpOrder(Box... boxes){
        this.box = new CompositeBox(boxes);
    }

    public double CalculateTotal(){
        return box.Calculate();
    }

}
