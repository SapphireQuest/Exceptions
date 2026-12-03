import java.util.List;
import java.util.ArrayList;

public class Vector 
{
    private final List<Double> elements;
    private static final String REGEX_NUMBERS_STRING = "-?\\d+(\\.\\d+)?";

    public Vector(String input)
    {
        this.elements = new ArrayList<>();
        String[] nums = input.split(",");
        for(String num : nums)
        {
            num = num.trim();
            if(num.matches(REGEX_NUMBERS_STRING))
            {
                double value = Double.parseDouble(num);
                elements.add(value);
            }
        }
    }

    public Vector(List<Double> input)
    {
        this.elements = new ArrayList<>(input);
    }

    public List<Double> getElements() 
    {
        return List.copyOf(elements);
    }

    public int length()
    {
        return elements.size();
    }

    public double get(int index)
    {
        return elements.get(index);
    }

    @Override 
    public String toString()
    {
        return elements.toString();
    }
}
