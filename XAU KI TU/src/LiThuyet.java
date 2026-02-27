public class LiThuyet {
    public static void main(String[] args) {
        String name = "                Ngo Hoang     Minh          ";
        int length = name.length();
        System.out.println(length);
        char letter = name.charAt(0);
        System.out.println(letter);
        int index = name.indexOf("H");
        System.out.println(index);
        int lastIndex = name.lastIndexOf("o");
        System.out.println(lastIndex);
        System.out.println(name.toLowerCase());
        System.out.println(name.toUpperCase());
        System.out.println(name.trim());
        System.out.println(name.replace("o", "a"));
        System.out.println(name.isEmpty());
        System.out.println(name.contains(" "));

        if(name.equals("password"))
            System.out.printf("Hello %s", name);

        else
            System.out.println("Your name can't be password");
        String pass = "Minh";
        System.out.println(pass.equalsIgnoreCase("mINh"));
        char c = 'a';
        System.out.println((int)c);
    }
}
