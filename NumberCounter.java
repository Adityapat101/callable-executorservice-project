import java.util.concurrent.*;

public class NumberCounter 
{
    public static void main(String[] args) throws Exception 
    {

        ExecutorService executor = Executors.newFixedThreadPool(4);

        Callable<Long> task = () -> {
            long count = 0;
            for (long i = 1; i <= 1_000_000_000L; i++) 
            {
                count++;
            }
            return count;
        };

        Future<Long> result = executor.submit(task);

        long value = result.get();
        System.out.println("Result: " + value);

        executor.shutdown();
    }
}
