class LibraryStorage{
    private String title;
    private String author;
    private String genre;
    private int pages;
    private int year;
    private boolean checkedOut;

    public LibraryStorage(String title, String author, String genre, int pages, int year, boolean checkedOut){
        setTitle(title);
        setAuthor(author);
        setGenre(genre);
        setPages(pages);
        setYear(year);
        setCheckedOut(checkedOut);


    }
    public String getTitle(){

        return title;
    }
    public void setTitle(String title){
        if(title == null || title.isBlank()){
            throw new IllegalArgumentException("Title must have a value.");
        }
        this.title = title;
    }
    public String getAuthor(){

        return author;
    }
    public void setAuthor(String author){
        if(author == null || author.isBlank()){
            throw new IllegalArgumentException("Author must have a name.");
        }
        this.author = author;
    }
    public String getGenre(){

        return genre;
    }
    public void setGenre(String genre){
        if(genre == null || genre.isBlank()){
            throw new IllegalArgumentException("Book must have a set genre.");
        }
        this.genre = genre;
    }
    public int getPages(){
        return pages;
    }
    public void setPages(int pages){
        if(pages < 1){
            throw new IllegalArgumentException("Book must have a page value.");
        }
        this.pages = pages;
    }
    public int getYear(){

        return year;
    }
    public void setYear(int year){
        if(year < 0 || year > 2026){
            throw new IllegalArgumentException("Book must have a published date.");

        }
        this.year = year;
    }
    public boolean getcheckedOut(){

        return checkedOut;
    }
    public void setCheckedOut(boolean checkedOut){

        this.checkedOut = checkedOut;
    }
    @Override
    public String toString(){
        return String.format("Title: %s Author: %s Genre: %s Pages: %d year: %d checked out: %b ",
                title, author, genre, pages, year, checkedOut);
    }
}
