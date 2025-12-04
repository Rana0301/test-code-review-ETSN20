import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class SearchPattern {
      

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter command with syntax: search <pattern> <file>, for searching strings in a file  ");
        String commandLine = scanner.nextLine().trim();
        scanner.close();
        String[] parts = commandLine.split("\\s+", 3);
        

        String command = parts[0];
        if(parts.length != 3 || (!command.equals("search")&& !command.equals("Search")) ){
            System.out.println("Invalid command! The command should have this syntax: search <pattern> <file>");
            return;
        }else{
            String pattern = parts[1];
            File file = new File(parts[2]);
            searchInFile(pattern, file);
        }
    }

    private static void searchInFile(String pattern, File file) {
        try {
            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;
            int lineNumber = 1;
            while ((line = br.readLine() ) != null) {
                if (line.contains(pattern) || line.contains(pattern.toLowerCase())) {
                    System.out.println("Line " + lineNumber + ": " + line);
                }
                lineNumber++;
            }
            
        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found or path is incorrect.");
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}
