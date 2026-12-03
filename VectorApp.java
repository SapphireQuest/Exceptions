public class VectorApp 
{
    public static void main(String[] args) 
    {
        if(args.length != 1)
        {
            System.out.println("Provide exactly one number!");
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
            System.out.println("Provided number must be greater than 0!");
            return;
        }



    }
}
