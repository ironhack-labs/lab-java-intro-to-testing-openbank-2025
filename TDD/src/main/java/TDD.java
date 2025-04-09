public class TDD {

    public static int[] getOddNumbers(int number) {
       int[] oddNumbers = new int[(number+1)/2];
       int counter = 0;
       for (int i = 0; i <= number; i++) {
           if (i % 2 != 0) {
               oddNumbers[counter] = i;
               counter++;
              }
       }
        return oddNumbers;
    }

    public static boolean checkJavaKeywords(String string) {
        String[] javaKeywords = {
                "abstract", "assert", "boolean", "break", "byte", "case", "catch", "char", "class", "const", "continue",
                "default", "do", "double", "else", "enum", "extends", "final", "finally", "float", "for", "goto", "if",
                "implements", "import", "instanceof", "int", "interface", "long", "native", "new", "null", "package",
                "private", "protected", "public", "return", "short", "static", "strictfp", "super", "switch", "synchronized",
                "this", "throw", "throws", "transient", "try", "void", "volatile", "while", "true", "false"
        };

        String[] stringToCheck = string.toLowerCase().split(" ");

        for (String s : stringToCheck) {
            for (String keyword : javaKeywords) {
                if (keyword.equals(s)) {
                    return true;
                }
            }
        }


        return false;
    }

    public static void main(String[] args) {

        String string = "Hello World I break the short circuit";

        System.out.println(checkJavaKeywords(string));

        int[] oddNumbers = getOddNumbers(10);
        for (int oddNumber : oddNumbers) {
            System.out.println(oddNumber);
        }
    }

}
