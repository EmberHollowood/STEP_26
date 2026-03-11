public class OOPSBANNER {
    
    public static String[] getO() {
        return new String[]{"   ***   ", " **   ** ", "**     **", "**     **", "**     **", " **   ** ", "   ***   "};
    }
    
    public static String[] getP() {
        return new String[]{"   ***    ", " **   **  ", "**      **", "**      **", "**      **", " **   **  ", "   ***    "};
    }
    
    public static String[] getS() {
        return new String[]{"*********  ", "**     **  ", "**     **  ", "** ** **   ", "**         ", "**         ", "**         "};
    }
    
    public static void main(String[] args) {
        System.out.println("OOPS using modular helper methods:\n");
        
        String[] part1 = getO();
        String[] part2 = getP();
        String[] part3 = getS();
        String[] part4 = getS();
        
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
