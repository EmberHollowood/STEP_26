import java.util.HashMap;
import java.util.Map;

public class UC7 {

    static class CharacterPattern {
        private final char character;
        private final String[] pattern;

        public CharacterPattern(char character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }

        public char getCharacter() {
            return character;
        }

        public String[] getPattern() {
            return pattern;
        }
    }

    static class CharacterPatternMap {
        private final Map<Character, CharacterPattern> map = new HashMap<>();

        public void add(CharacterPattern entry) {
            if (entry != null) {
                map.put(Character.toUpperCase(entry.getCharacter()), entry);
            }
        }

        public CharacterPattern get(char character) {
            return map.get(Character.toUpperCase(character));
        }
    }

    public static void main(String[] args) {
        CharacterPatternMap patternMap = new CharacterPatternMap();

        patternMap.add(new CharacterPattern('O', new String[]{
                "   ***   ",
                " **   ** ",
                "**     **",
                "**     **",
                "**     **",
                " **   ** ",
                "   ***   "
        }));

        patternMap.add(new CharacterPattern('P', new String[]{
                "   ***    ",
                " **   **  ",
                "**      **",
                "**      **",
                "**      **",
                " **   **  ",
                "   ***    "
        }));

        patternMap.add(new CharacterPattern('S', new String[]{
                "*********  ",
                "**     **  ",
                "**     **  ",
                "** ** **   ",
                "**         ",
                "**         ",
                "**         "
        }));

        String word = "OOPS";
        System.out.println("UC7: Object-oriented CharacterPattern storage\n");
        System.out.println("Rendering: " + word + "\n");

        String[] rendered = buildBanner(word, patternMap);
        for (String line : rendered) {
            System.out.println(line);
        }
    }

    public static String[] buildBanner(String word, CharacterPatternMap patternMap) {
        if (word == null || word.isEmpty() || patternMap == null) {
            return new String[0];
        }

        final int height = 7;
        String[] output = new String[height];

        for (int row = 0; row < height; row++) {
            StringBuilder lineBuilder = new StringBuilder();
            for (char ch : word.toCharArray()) {
                CharacterPattern cp = patternMap.get(ch);
                String[] pattern = cp != null ? cp.getPattern() : new String[]{
                        "         ", "         ", "         ",
                        "         ", "         ", "         ", "         "
                };
                lineBuilder.append(pattern[row]).append(" ");
            }
            output[row] = lineBuilder.toString();
        }

        return output;
    }
}
