import java.util.List;

public class DifferentVectorsLengthsException extends Exception
{
    private final List<Integer> lengths;

    public DifferentVectorsLengthsException()
    {
        this("Vectors have different lengths");
    }

    public DifferentVectorsLengthsException(String message)
    {
        this(message, List.of());
    }

    public DifferentVectorsLengthsException(String message, List<Integer> lengths)
    {
        super(message);
        this.lengths = List.copyOf(lengths);
    }
    
    public DifferentVectorsLengthsException(String message, Throwable cause)
    {
        super(message, cause);
        this.lengths = List.of();
    }

    public DifferentVectorsLengthsException(Throwable cause)
    {
        super(cause);
        this.lengths = List.of();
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
