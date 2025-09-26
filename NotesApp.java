import java.io.*;
import java.util.Scanner;
public class NotesApp {
    private static final String FILE_NAME ="notes.txt";
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int choice;
        while(true){
            System.out.println("\n--- Notes App ---");
            System.out.println("1. Add Note");
            System.out.println("2. View Notes");
            System.out.println("3. Exit");
            System.out.print("Enter your option: ");
            choice=sc.nextInt();
            sc.nextLine();
            switch(choice){
                case 1:
                    addNote(sc);
                    break;
                case 2:
                    viewNotes();
                    break;
                case 3:
                    System.out.println("Exiting the application");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice, Plz try again");

            }
        }
    }
    private static void addNote(Scanner sc){
        try(FileWriter fw=new FileWriter(FILE_NAME,true)){
            System.out.print("enter your notes:");
            String notes=sc.nextLine();
            fw.write(notes+"\n");
            System.out.println("Note added successfully");
        }
        catch(IOException e){
            System.out.println("An error written to file: "+e.getMessage());
        }
    }
    private static void viewNotes(){
        try(BufferedReader br=new BufferedReader(new FileReader(FILE_NAME))){
            String line;
            System.out.println("\n---> Your Notes <---");
            while((line=br.readLine())!=null){
                System.out.println("- "+line);
            }
        }
        catch(FileNotFoundException e){
            System.out.println("No notes found");
        }
        catch(IOException e){
            System.out.println("An error occurred while reading: "+e.getMessage());
        }
    }
}