

public class UC3 {
    public static void main(String[] args) {
        System.out.println("OOPS using String.join():\n");
        System.out.println(String.join(" ", "   ***   ", "   ***    " , "*********  " , "   ***** "));
        System.out.println(String.join(" ", " **   ** ", " **   **  " , "**     **  " , " **     " ));
        System.out.println(String.join(" ", "**     **", "**      **" , "**     **  " , "**       "));
        System.out.println(String.join(" ", "**     **", "**      **" , "** ** **   " , "  ***** " ));
        System.out.println(String.join(" ", "**     **", "**      **" , "**         " , "      **" ));
        System.out.println(String.join(" ", " **   ** ", " **   **  " , "**         " , " **   ** "));
        System.out.println(String.join(" ", "   ***   ", "   ***    " , "**         " , "  ***** "));
        System.out.println();
    }
}