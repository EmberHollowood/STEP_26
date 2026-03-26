import java.util.HashMap;
import java.util.Map;

public class UC8 {
    private static final Map<Character, String[]> CHARACTER_PATTERN_MAP = new HashMap<>();

    static {
        CHARACTER_PATTERN_MAP.put('O', new String[]{
            "   ***   ",
            " **   ** ",
            "**     **",
            "**     **",
            "**     **",
            " **   ** ",
            "   ***   "
        });

        CHARACTER_PATTERN_MAP.put('P', new String[]{
            "   ***    ",
            " **   **  ",
            "**      **",
            "**      **",
            "**      **",
            " **   **  ",
            "   ***    "
        });

        CHARACTER_PATTERN_MAP.put('S', new String[]{
            "*********  ",
            "**     **  ",
            "**     **  ",
            "** ** **   ",
            "**         ",
            "**         ",
            "**         "
        });

        // Add more character patterns here as needed for scalability.
    }

    public static void main(String[] args) {
        String word = "OOPS";
        System.out.println("UC8: HashMap-based character patterns\n");
        System.out.println("Rendering: " + word + "\n");

        String[] rendered = renderBanner(word);
        for (String line : rendered) {
            System.out.println(line);
        }
    }

    public static String[] renderBanner(String text) {
        if (text == null || text.isEmpty()) {
            return new String[0];
        }

        int height = 7;
        String[] result = new String[height];

        for (int row = 0; row < height; row++) {
            StringBuilder line = new StringBuilder();
            for (char c : text.toCharArray()) {
                char upper = Character.toUpperCase(c);
                String[] pattern = CHARACTER_PATTERN_MAP.get(upper);
                if (pattern == null) {
                    pattern = new String[]{"         ", "         ", "         ", "         ", "         ", "         ", "         "};
                }
                line.append(pattern[row]).append(" ");
            }
            result[row] = line.toString();
        }

        return result;
    }
}
