import javax.sound.sampled.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        //How to play Audio with java(.wav,.au,.aiff)

        String filePath="src\\jerseyy.wav";
        File file= new File(filePath);


        try(Scanner sc=new Scanner(System.in);
            AudioInputStream audio= AudioSystem.getAudioInputStream(file)){

            Clip clip =AudioSystem.getClip();
            clip.open(audio);


            String response="";
            while(!response.equals("Q")){
                System.out.println("P = Play");
                System.out.println("S = Stop");
                System.out.println("R = Reset");
                System.out.println("Q = Quit");
                System.out.print("enter your choice: ");
                response=sc.nextLine().toUpperCase();

                switch(response){
                    case "P"->clip.start();
                    case "S"->clip.stop();
                    case "R"->clip.setMicrosecondPosition(0);
                    case "Q"->clip.close();
                    default-> System.out.println("invalid choice..!");

                }

            }

        }
        catch(FileNotFoundException e){
            System.out.println("Could not locate file");
        }
        catch(UnsupportedAudioFileException e){
            System.out.println("file not supported");
        }
        catch(LineUnavailableException e){
            System.out.println("unable to access resource");
        }
        catch(IOException e){
            System.out.println("something went wrong");
        }
        finally{
            System.out.println("bye");
        }

    }
}
