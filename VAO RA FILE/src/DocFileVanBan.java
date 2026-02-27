import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class DocFileVanBan {
    public static void main(String[] args) {
        try{
            Scanner sc = new Scanner(new File("DATA.in"));
            while(sc.hasNext()){
                String s = sc.nextLine();
                System.out.println(s);
            }
        }
        catch (FileNotFoundException fnfe){

        }
    }
}
