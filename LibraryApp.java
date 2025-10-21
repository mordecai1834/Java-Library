import java.io.IOException;
import java.util.Scanner;
import java.util.Comparator;
import java.util.Arrays;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import javax.swing.*;


public class LibraryApp {
    public static void main(String[] args) {
        JFrame frame = new JFrame();
        boolean running = true;
        String printAll = "Print All";
        String printAvailable = "Print Available";
        String exit = "Exit";
        String DisplayAuthor = "Display Author";
        String search = "Search";
        String returnBook = "Return Book";
        String pages = "Pages";
        String year = "Year";
        String checkout = "Check Out";
        String sort = "Sort";

        while (running) {
            String command1 = JOptionPane.showInputDialog(frame,
                    "\nAvailable commands:" +
                            "\nPrint All - display all books" +
                            "\nPrint Available - display only available books" +
                            "\nDisplay Author - look for books written by specific authors" +
                            "\nPages - Sort by page number by the number given" +
                            "\nReturn Book - if you want to return a book"+
                            "\nYear - look for books written on or after year specified" +
                            "\nCheck Out - checkout all available books" +
                            "\nSort - prints all books out in alphabetical order" +
                            "\nSearch - find a specific book" +
                            "\nExit - quit program" +
                            "\nPlease Enter a command: ");

            if (printAll.equalsIgnoreCase(command1)) {
                DisplayAllBooks();
            } else if (printAvailable.equalsIgnoreCase(command1)) {
                DisplayCheckOut();
            } else if (search.equalsIgnoreCase(command1)) {
                String input1 = JOptionPane.showInputDialog("Enter the book title you're looking for: ");
                displaySpecificBook(input1);
            } else if (sort.equalsIgnoreCase(command1)) {
                organizeAlphabet();

            } else if (pages.equalsIgnoreCase(command1)) {
                pageNum();
            } else if (year.equalsIgnoreCase(command1)) {
                int user_input = Integer.parseInt(JOptionPane.showInputDialog("Enter the year you would like to look for: "));
                displayYear(user_input);

            } else if (DisplayAuthor.equalsIgnoreCase(command1)) {
                String user = JOptionPane.showInputDialog("Enter the author you're looking for: ");
                DisplayAuthor(user);
            } else if (checkout.equalsIgnoreCase(command1)) {
                UserCheckingOut();
            } else if (exit.equalsIgnoreCase(command1)) {
                System.out.print("Thank you for visiting, have a nice day!");
                running = false;
            } else if (returnBook.equalsIgnoreCase(command1)) {
                UserReturn();
            }
            else {
                System.out.println("Invalid input try again: ");
            }
        }
    }

    public static void displaySpecificBook(String title) {
        Scanner sc = new Scanner(System.in);
        JFrame frame = new JFrame();

        String filePath = "bookLibrary.csv";
        LibraryStorage[] books = null;
        try {
            books = BookReader.readBooksFromFile(filePath);
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            return;
        }
        String message = "";
        if (books != null) {
            for (int i = 0; i < books.length; i++) {
                if (books[i].getTitle().equalsIgnoreCase(title)) {
                    message += books[i] + "\n";

                }
            }
            JOptionPane.showMessageDialog(frame, message);

        }
        sc.close();
    }

    public static void UserCheckingOut() {
        JFrame frame = new JFrame();

        Scanner sc = new Scanner(System.in);
        String filePath = "bookLibrary.csv";

        LibraryStorage[] books;
        try {
            books = BookReader.readBooksFromFile(filePath);
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            return;
        }
        if (books != null) {
            String message = "Available Books:\n";
            int count = 0;
            int[] copy = new int[books.length];
            for (int i = 0; i < books.length; i++) {
                if (!books[i].getcheckedOut()) {
                    count++;
                    message += "No. " + count + " " + books[i] + "\n";
                    copy[count - 1] = i;

                }
            }
            message += "\n\tEnter which book number you want: ";
            int choice = Integer.parseInt(JOptionPane.showInputDialog(message));
            while (choice < 1 || choice > count) {
                choice = Integer.parseInt(JOptionPane.showInputDialog("Must enter one of the listed values, please try again: "));
            }
            int index = copy[choice - 1];
            books[index].setCheckedOut(true);


            try {
                BookReader.writeBookToFile(books, filePath);
                LocalDate date = LocalDate.now();
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                String formattedDate = date.format(formatter);
                LocalDate localDate = LocalDate.now().plusDays(14);
                JOptionPane.showMessageDialog(frame, "\n\tSuccessfully checked out " + books[index] +
                        "\n\tYou checked out a book on " + formattedDate + " the book is due to return on " + localDate);


            } catch (IOException e) {
                System.out.println("Error updating file: " + e.getMessage());
            }


        }
        sc.close();

    }

    public static void organizeAlphabet() {
        JFrame frame = new JFrame();

        String filePath = "bookLibrary.csv";
        LibraryStorage[] books;

        try {
            books = BookReader.readBooksFromFile(filePath);

        } catch (IOException e) {
            System.out.print("Error reading file: " + e.getMessage());
            return;
        }
        String message = "";
        if (books != null && books.length > 0) {
            Arrays.sort(books, Comparator.comparing(LibraryStorage::getTitle, String.CASE_INSENSITIVE_ORDER));
            for (int i = 0; i < books.length; i++) {
                message += books[i] + "\n";
            }
            JOptionPane.showMessageDialog(frame, message);
        } else {
            JOptionPane.showMessageDialog(frame, "No books found");
        }

    }

    public static void DisplayCheckOut() {
        JFrame frame = new JFrame();

        Scanner sc = new Scanner(System.in);

        String filePath = "bookLibrary.csv";
        LibraryStorage[] books;
        try {
            books = BookReader.readBooksFromFile(filePath);
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            return;
        } catch (NumberFormatException e) {
            System.out.println("Error parsing number: " + e.getMessage());
            return;
        } catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e.getMessage());
            return;
        }
        if (books != null) {
            String message = "";
            for (int i = 0; i < books.length; i++) {
                if (books[i] != null && !books[i].getcheckedOut()) {
                    message += books[i] + "\n";
                }
            }
            JOptionPane.showMessageDialog(frame, message);
        } else {
            JOptionPane.showMessageDialog(frame, "No books found");
        }
        sc.close();
    }


    public static void pageNum() {
        JFrame frame = new JFrame();
        String filePath = "bookLibrary.csv";
        LibraryStorage[] books;

        try {
            books = BookReader.readBooksFromFile(filePath);

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            return;
        }
        if (books == null || books.length == 0) {
            System.out.println("No books found");
            return;

        }
        int num = books.length;
        for (int i = 0; i < num; i++) {
            int maxIndex = i;
            for (int j = i + 1; j < num; j++) {
                if (books[j].getPages() > books[maxIndex].getPages()) {
                    maxIndex = j;
                }

            }
            if (maxIndex != i) {
                LibraryStorage temp = books[i];
                books[i] = books[maxIndex];
                books[maxIndex] = temp;
            }

        }
        String message  = "";
        for (int i = 0; i < num; i++) {
            message += books[i] + "\n";
        }
        JOptionPane.showMessageDialog(frame,message);

    }

    public static void displayYear(int year){
        JFrame frame = new JFrame();
        Scanner sc = new Scanner(System.in);

        String filePath = "bookLibrary.csv";
        LibraryStorage[] books;

        try{
            books = BookReader.readBooksFromFile(filePath);
        }
        catch(IOException e){
            System.out.println("Error reading file: " + e.getMessage());
            return;
        }
        if(books != null){
            String message = "";

            for(int i = 0; i<books.length; i++){
                if(books[i].getYear()>=(year)){
                    message += books[i] + "\n";
                }
            }
            JOptionPane.showMessageDialog(frame,message);

        }
        sc.close();
    }

    public static void DisplayAuthor(String authorsName){
        JFrame frame = new JFrame();
        Scanner sc = new Scanner(System.in);

        String filePath = "bookLibrary.csv";
        LibraryStorage[] books;
        try{
            books = BookReader.readBooksFromFile(filePath);
        }
        catch(IOException e){
            System.out.println("Error reading file: " + e.getMessage());
            return;
        }
        if(books != null){
            String message = "";

            for(int i = 0; i<books.length; i++){
                if(books[i] != null && books[i].getAuthor().equalsIgnoreCase(authorsName)){
                    message += books[i] + "\n";
                }
            }
            JOptionPane.showMessageDialog(frame,message);

        }else{
            System.out.println("No books found ");
        }
        sc.close();
    }

    public static void UserReturn(){
        Scanner sc = new Scanner(System.in);
        String filePath = "bookLibrary.csv";

        LibraryStorage[] books;
        try{
            books = BookReader.readBooksFromFile(filePath);
        }
        catch(IOException e){
            System.out.println("Error reading file: " + e.getMessage());
            return;
        }
        String message = "";
        if(books != null) {
            message += "Books available for return:\n";
            int count = 0;
            int[] copy = new int[books.length];
            for (int i = 0; i < books.length; i++) {
                if (books[i].getcheckedOut()) {
                    count++;
                    message += "No. "+ count +" "+ books[i] + "\n";
                    copy[count - 1] = i;

                }
            }

            message += "\nEnter which book number you want to return: ";
            int choice = Integer.parseInt(JOptionPane.showInputDialog(message));
            while(choice<1||choice>count){
                choice = Integer.parseInt(JOptionPane.showInputDialog("Must enter one of the listed values, please try again: "));
                choice = sc.nextInt();
            }
            int index = copy[choice-1];
            books[index].setCheckedOut(false);


            try {
                BookReader.writeBookToFile(books, filePath);


            } catch (IOException e) {
                System.out.println("Error updating file: " + e.getMessage());
            }
        }
        sc.close();
    }

    public static void DisplayAllBooks(){
        JFrame frame = new JFrame();
        Scanner sc = new Scanner(System.in);

        String filePath = "bookLibrary.csv";
        LibraryStorage[] books = null;
        try{
            books = BookReader.readBooksFromFile(filePath);
        }
        catch(IOException e){
            System.out.println("Error reading file: " + e.getMessage());
            return;
        }
        catch (NumberFormatException e) {
            System.out.println("Error parsing number: " + e.getMessage());
            return;
        }
        catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e.getMessage());
            return;
        }
        if(books != null){
            String message = "";
            for(int i = 0; i<books.length; i++){
                if(books[i] != null){
                    message += books[i] + "\n";
                }
            }
            JOptionPane.showMessageDialog(frame,message);
        }else{
            JOptionPane.showMessageDialog(frame,"No books found ");
        }
        sc.close();
    }
}
