import java.util.Scanner;

public class SafeInput
{
    /**
     *
     * @param pipe a Scanner opened to read from System.in
     * @param prompt prompt for the user
     * @return a String response that is not zero length
     */
    public static String getNonZeroLenString(Scanner pipe, String prompt)
    {
        String retString = ""; // Set this to zero length. Loop runs until it isn't
        do
        {
            System.out.print("\n" + prompt + ": "); // show prompt add space
            retString = pipe.nextLine();
        } while (retString.length() == 0);

        return retString;
    }

    public static int getInt(Scanner pipe, String prompt)
    {
        int retVal = 0;
        boolean valid = false;
        do
        {
            System.out.print("\n" + prompt + ": ");
            if (pipe.hasNextInt())
            {
                retVal = pipe.nextInt();
                pipe.nextLine(); // clear the pipe
                valid = true;
            }
            else
            {
                System.out.println("Invalid input. Please enter an integer!");
                pipe.nextLine(); // read the trash
            }
        } while (!valid);
        return retVal;
    }

    public static double getDouble(Scanner pipe, String prompt)
    {
        double retVal = 0;
        boolean valid = false;
        do
        {
            System.out.print("\n" + prompt + ": ");
            if (pipe.hasNextDouble())
            {
                retVal = pipe.nextDouble();
                pipe.nextLine(); // clear the pipe
                valid = true;
            }
            else
            {
                System.out.println("Invalid input. Please enter a double!");
                pipe.nextLine(); // read the trash
            }
        } while (!valid);
        return retVal;
    }

    public static int getRangedInt(Scanner pipe, String prompt, int low, int high)
    {
        int retVal = 0;
        boolean valid = false;
        do
        {
            System.out.print("\n" + prompt + " [" + low + " - " + high + "]: ");
            if (pipe.hasNextInt())
            {
                retVal = pipe.nextInt();
                pipe.nextLine(); // clear the pipe
                if (retVal >= low && retVal <= high)
                {
                    valid = true;
                }
                else
                {
                    System.out.println("Input out of range. Please enter a value between " + low + " and " + high + "!");
                }
            }
            else
            {
                System.out.println("Invalid input. Please enter an integer!");
                pipe.nextLine(); // read the trash
            }
        } while (!valid);
        return retVal;
    }

    public static double getRangedDouble(Scanner pipe, String prompt, double low, double high)
    {
        double retVal = 0;
        boolean valid = false;
        do
        {
            System.out.print("\n" + prompt + " [" + low + " - " + high + "]: ");
            if (pipe.hasNextDouble())
            {
                retVal = pipe.nextDouble();
                pipe.nextLine(); // clear the pipe
                if (retVal >= low && retVal <= high)
                {
                    valid = true;
                }
                else
                {
                    System.out.println("Input out of range. Please enter a value between " + low + " and " + high + "!");
                }
            }
            else
            {
                System.out.println("Invalid input. Please enter a double!");
                pipe.nextLine(); // read the trash
            }
        } while (!valid);
        return retVal;
    }

    public static boolean getYNConfirm(Scanner pipe, String prompt)
    {
        boolean retVal = false;
        boolean valid = false;
        do
        {
            System.out.print("\n" + prompt + " [Y/N]: ");
            String input = pipe.nextLine();
            if (input.equalsIgnoreCase("Y"))
            {
                retVal = true;
                valid = true;
            }
            else if (input.equalsIgnoreCase("N"))
            {
                retVal = false;
                valid = true;
            }
            else
            {
                System.out.println("Invalid input. Please enter Y or N!");
            }
        } while (!valid);
        return retVal;
    }

    public static String getRegExString(Scanner pipe, String prompt, String regEx)
    {
        String retVal = "";
        boolean valid = false;
        do
        {
            System.out.print("\n" + prompt + ": ");
            retVal = pipe.nextLine();
            if (retVal.matches(regEx))
            {
                valid = true;
            }
            else
            {
                System.out.println("Invalid input. Please try again!");
            }
        } while (!valid);
        return retVal;
    }

    public static void prettyHeader(String msg)
    {
        int width = 60;
        int msgLen = msg.length();
        int innerWidth = width - 6;
        int totalPadding = innerWidth - msgLen;
        int leftPadding = totalPadding / 2;
        int rightPadding = totalPadding - leftPadding;

        // Print top row of stars
        for (int i = 0; i < width; i++)
        {
            System.out.print("*");
        }
        System.out.println();

        // Print middle row with message centered
        System.out.print("***");
        for (int i = 0; i < leftPadding; i++)
        {
            System.out.print(" ");
        }
        System.out.print(msg);
        for (int i = 0; i < rightPadding; i++)
        {
            System.out.print(" ");
        }
        System.out.println("***");

        // Print bottom row of stars
        for (int i = 0; i < width; i++)
        {
            System.out.print("*");
        }
        System.out.println();
    }
}