import java.util.ArrayList;
import java.util.List;

public class VectorCalculator 
{
    public static Vector add(List<Vector> vectors) throws DifferentVectorsLengthsException
    {
        List<Integer> lengths = new ArrayList<>();
        for(Vector v : vectors)
        {
            lengths.add(v.length());
        }


        for(int length : lengths)
        {
            if(length != lengths.get(0))
            {
                throw new DifferentVectorsLengthsException("Vectors have different lengths: " + lengths, lengths);
            }
        }

        List<Double> result = new ArrayList<>();
        for(int position = 0; position < lengths.get(0); position++)
        {
            double sum = 0;
            for(Vector v : vectors)
            {
                sum += v.get(position);
            }
            result.add(sum);
        }
        return new Vector(result);
    }
}
