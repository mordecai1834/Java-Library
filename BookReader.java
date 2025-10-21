import java.io.*;

public class BookReader{
    private static int getLineCount(String path ) throws IOException{
        int lineCount = 0;
        File file = new File(path);
        try(BufferedReader reader = new BufferedReader(new FileReader(path))){
            while(reader.readLine() != null){
                lineCount ++;
            }
        }
        catch (IOException e){
            throw e;
        }
        return lineCount;
    }

    static LibraryStorage[] readBooksFromFile(String path) throws IOException{
        int numBooks = getLineCount(path) - 1;
        LibraryStorage[] libraryStorage = new LibraryStorage[numBooks];

        try(BufferedReader reader = new BufferedReader(new FileReader(path))){
            String line = reader.readLine();
            for(int i = 0;  i < numBooks; i++){
                line = reader.readLine();
                String[] columns = line.split(",");
                String Title = columns[0].trim();
                String Author = columns[1].trim();
                String Genre = columns[2].trim();
                int pages = Integer.parseInt(columns[3].trim());
                int year = Integer.parseInt(columns[4].trim());
                boolean checkedOut = Boolean.parseBoolean(columns[5].trim());

                libraryStorage[i] = new LibraryStorage(Title, Author, Genre, pages, year, checkedOut);
            }

        }catch (IOException e){
            throw e;
        }
        return libraryStorage;
    }

    public static void writeBookToFile(LibraryStorage[] books, String path) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(path))) {
            writer.write("Title,Author,Genre,Pages,Year,CheckedOut");
            writer.newLine();

            for(int i =0; i<books.length;i++) {
                writer.write(String.format("%s,%s,%s,%d,%d,%b\n",
                        books[i].getTitle(),
                        books[i].getAuthor(),
                        books[i].getGenre(),
                        books[i].getPages(),
                        books[i].getYear(),
                        books[i].getcheckedOut()));
            }
        } catch (IOException e) {
            throw e;
        }
    }
}
