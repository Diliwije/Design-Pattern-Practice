import java.util.ArrayList;
import java.util.Arrays;

public class CompositeBox implements Box
{

    private  final ArrayList<Box> elements = new ArrayList<>();

    public CompositeBox(Box... boxes){
        elements.addAll(Arrays.asList(boxes));
    }
    @Override
    public double Calculate() {
        return elements.stream()
                .mapToDouble(Box::Calculate)
                .sum();
    }
}
