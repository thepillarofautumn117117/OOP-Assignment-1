public class Task4 {
    public static void main(String[] args) {
        Book[] list = {new Book(552427, "Histories", "Herodotus", "History"),
                new Book(540485, "The Wars of Justinian", "Prokopios", "History"),
                new Book(548201, "Common Sense","Thomas Paine", "Politics")
        };
        System.out.println("The entered data is as follows: ");
        list[0].displayBookDetails();
        list[1].displayBookDetails();
        list[2].displayBookDetails();
        boolean isBookfound = false;
        System.out.println(" ");
        for(Book inlist:list){
            if(inlist.search("Common Sense")){
                System.out.println("Book found.");
                isBookfound = true;
            }
        }
        if(!isBookfound) {
            System.out.println("Book not available!");
        }
        for(Book inlist:list){
            inlist.borrowBook("The Wars of Justinian");
            inlist.borrowBook("Common Sense");
        }
        for(Book inlist:list){
            inlist.returnBook("The Wars of Justinian");
        }
        System.out.println("These books are available: ");
        for(Book inlist:list){
            if(inlist.isAvailable){
                inlist.displayBookDetails();
            }
        }
        System.out.println("These books are not available: ");
        for(Book inlist:list){
            if(!(inlist.isAvailable)){
                inlist.displayBookDetails();
            }
        }
    }
}
    class Book {
        int bookId;
        String title;
        String author;
        String category;
        boolean isAvailable;
        Book(int ID, String T, String writer, String c) {
            bookId = ID;
            title = T;
            author = writer;
            category = c;
            isAvailable = true;
        }
        void borrowBook(String s) {
            if(s.equalsIgnoreCase(author) || s.equalsIgnoreCase(title)) {
                isAvailable = false;
                System.out.println("You successfully borrowed: " + title + " by " + author);
            }
        }
       void returnBook(String s){
                if(s.equalsIgnoreCase(author) || s.equalsIgnoreCase(title)) {
                    isAvailable = false;
                    System.out.println("You successfully returned: " + title + " by " + author);
                }
            }
        void displayBookDetails() {
            System.out.println("\nBook ID: " + bookId);
            System.out.println("Title: " + title);
            System.out.println("Author: " + author);
            System.out.println("Category: " + category);
            System.out.println("Is this book available?: " + isAvailable);
        }
        boolean search(String s){
            if(s.equalsIgnoreCase(author) || s.equalsIgnoreCase(title)){
                return true;
            }
            else{
                return false;
            }
        }
    }

