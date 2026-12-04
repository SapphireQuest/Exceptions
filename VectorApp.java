import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class VectorApp 
{
    public static void main(String[] args) 
    {
        if(args.length != 1)
        {
            System.out.println("Provide number of vectors (exactly one)!");
            return;
        }

        int count;
        try
        {
            count = Integer.parseInt(args[0]);
        }
        catch(NumberFormatException e)
        {
            System.out.println("Provided number is not integer!");
            return;
        }

        if(count < 1)
        {
            System.out.println("Provided number must be greater than 0.");
            return;
        }

        Scanner scanner = new Scanner(System.in);

        while(true)
        {
            List<Vector> vectors = readVectors(scanner, count);
            try
            {
                Vector sum = VectorCalculator.add(vectors);
                System.out.println("Sum: " + sum);
                break;
            }
            catch(DifferentVectorsLengthsException e)
            {
                int n = e.getVectorCount();

                for(int i = 0; i < n; i++)
                {
                    System.out.println("The length of the " + numeral(i, n) + " vector is " + e.getLength(i) + ".");
                }

                for(int i = 0; i < n - 1; i++)
                {
                    int current = e.getLength(i);
                    int next = e.getLength(i + 1);
                    if(current != next)
                    {
                        String relation;
                        if(current < next)
                        {
                            relation = "shorter";
                        }
                        else
                        {
                            relation = "longer";
                        }
                        System.out.println("The " + numeral(i, n) + " vector is " + relation + " than the " + numeral(i + 1, n) + " vector.");
                    }
                }
                System.out.println("Vectors muyst have same length. Please enter them again.");
            }
        }
    }

    private static List<Vector> readVectors(Scanner scanner, int count)
    {
        System.out.println("Enter " + count + " vectors, elements separated by commas (a, b, c):");
        List<Vector> vectors = new ArrayList<>();
        for(int i = 0; i < count; i++)
        {
            System.out.print("Vector " + (i + 1) + ": ");
            String line = scanner.nextLine();
            vectors.add(new Vector(line));
        }
        return vectors;
    }

    private static String numeral(int index, int count)
    {
        String[] words = {"first", "second", "third", "fourth", "fifth", "sixth", "seventh", "eighth", "ninth", "tenth"};
        if(index == count - 1 && count > 1)
        {
            return "last";
        }
        if(index < words.length)
        {
            return words[index];
        }
        return (index + 1) + "th";
    }
}
