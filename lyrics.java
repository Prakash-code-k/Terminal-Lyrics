import java.io.BufferedReader;
import java.io.FileReader;

public class lyrics {
    public static void main(String[] args) throws InterruptedException
    {
        System.out.println("\033[H\033[2J");
        try
        {
            FileReader fin=new FileReader("song.txt");
            BufferedReader br=new BufferedReader(fin);

            String data;
            String color[] = { "\u001B[31m", "\u001B[32m", "\u001B[36m", "\u001B[0m" };
            
            int charDelay = 100;
            int len=0;            
            while ((data=br.readLine())!=null)
            {
                printingEffect(data, charDelay, color[(len++)% color.length]);
                Thread.sleep(500);
            }
            br.close();
            fin.close();
        }
        catch (Exception e)
        {
            System.out.println(e.getMessage());
        }
    }

    public static void printingEffect(String lyrics, int charDelay, String color) throws InterruptedException {
        for (int i = 0; i < lyrics.length(); i++) {
            System.out.print(color + lyrics.charAt(i));
            System.out.flush();
            Thread.sleep(charDelay);
        }
        System.out.println();
    }
}
