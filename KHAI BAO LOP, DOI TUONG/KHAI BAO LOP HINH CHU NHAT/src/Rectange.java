public class Rectange {
    private int width, height;
    private String color;
    public Rectange(){
        this.width = 1;
        this.height = 1;
    }
    public Rectange(int width, int height, String color){
        this.width = width;
        this.height = height;
        this.color = color;
    }
    public void setColor(){
        String s1 = String.valueOf(color.charAt(0));
        s1 = s1.toUpperCase();
        String s2 = color.substring(1);
        s2 = s2.toLowerCase();
        color =  s1 + s2;
    }
    public int getWidth() {
        return width;
    }
    public int getHeight(){
        return height;
    }
    public String getColor(){
        return color;
    }
    public int findArea(){
        int c = width * height;
        return c;
    }
    public int findPerimeter(){
        return (width + height) * 2;
    }

}
