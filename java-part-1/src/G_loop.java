public class G_loop {
    public static void exam1()
    {
        for (int i = 0; i < 10; i++)
        {
            System.out.println("count : " + i);
        }
    }

    public static void exam2()
    {
        for (int i = 1; i < 10; i++)
        {
            System.out.printf("2 * %d = %d\n", i, 2 * i);
        }
    }

    public static void exam3()
    {
        for (int i = 1; i <= 3; i++)
        {
            System.out.println("i = " + i);
            for (int j = 3; j > 0; j--)
                System.out.println("j = " + j);
        }
    }

    public static void practice1()
    {
        for (int i = 2; i < 10; i++)
            for (int j = 1; j < 10; j++)
                System.out.printf("%d * %d = %d\n", i, j, i * j);
    }

    static void main(String[] args)
    {
        exam2();
    }
}
