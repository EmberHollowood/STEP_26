public class OOPSBANNER {
    public static void main(String[] args) {
        System.out.println("OOPS using optimized array initialization with String.join():\n");
        
        String[] part1 = {"   ***   ", " **   ** ", "**     **", "**     **", "**     **", " **   ** ", "   ***   "};
        String[] part2 = {"   ***    ", " **   **  ", "**      **", "**      **", "**      **", " **   **  ", "   ***    "};
        String[] part3 = {"*********  ", "**     **  ", "**     **  ", "** ** **   ", "**         ", "**         ", "**         "};
        String[] part4 = {"   ***** ", " **     ", "**       ", "  ***** ", "      **", " **   ** ", "  ***** "};
        
        String[] bannerLines = new String[7];
        for (int i = 0; i < 7; i++) {
            bannerLines[i] = String.join(" ", part1[i], part2[i], part3[i], part4[i]);
        }
        
        for (String line : bannerLines) {
            System.out.println(line);
        }
        
        System.out.println();
    }
}
