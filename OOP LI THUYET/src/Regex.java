public class Regex {
    public static void main(String[] args) {
        String[] tokens = "Java,C?C#,C++".split("[.,:;?#]");
        for (int i = 0; i < tokens.length; i++)
            System.out.println(tokens[i]);
        String s = "a+b$#c".replaceAll("[$+#]", "NNN");
        System.out.println(s);
        String[] p = "2/2/2005".split("[/]");

    }
}
