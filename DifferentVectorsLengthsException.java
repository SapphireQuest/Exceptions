import java.util.List;

public class DifferentVectorsLengthsException extends Exception
{
    private final List<Integer> lengths;

    public DifferentVectorsLengthsException(String message, List<Integer> lengths)
    {
        super(message);
        this.lengths = List.copyOf(lengths);
    }
    
    public int getVectorCount()
    {
        return lengths.size();
    }

    public int getLength(int index)
    {
        return lengths.get(index);
    }

    public List<Integer> getLengths()
    {
        return lengths;
    }
}
