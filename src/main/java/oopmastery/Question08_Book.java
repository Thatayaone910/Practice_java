package oopmastery;

public class Question08_Book {

    private String title;
    private boolean borrowed;

    public Question08_Book(String title) {
        // TODO:
        // Store the title
        // A new book should not be borrowed
        this.title = title;
        this.borrowed = false;
    }

    public void borrow() {
        // TODO:
        // Only allow borrowing if
        // the book is not already borrowed
        if(borrowed == false){
            borrowed = true;

        }
    }

    public void returnBook() {
        // TODO:
        // Mark the book as returned
        borrowed = false;
    }

    public boolean isBorrowed() {
        // TODO:
        return borrowed;
    }

    public String getTitle() {
        // TODO:
        return title;
    }
}