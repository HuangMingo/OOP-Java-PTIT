public class StringBuilder {
    public static void main(String[] args) {
        String s = "Ngo Hoang Minh";
        java.lang.StringBuilder sb = new java.lang.StringBuilder(s);
        sb.insert(0, "Bac Ninh");
        System.out.println(s);
    }
}
