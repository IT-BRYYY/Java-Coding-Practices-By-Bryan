package ExerciseNoAiGuide;

abstract class Item {
    private String title;
    private int id;


    protected Item(String title, int id) {
        this.title = title;
        this.id = id;
    }

    public String getTitle(){
        return title;
    }

    public int getId(){
        return id;
    }
    public abstract int getLoanDays();
    public abstract String getDetails();
}

class Book extends Item {

    private String author;
    private int pages;

    Book(String title, int id, String author, int pages) {
        super(title, id);
        this.author = author;
        this.pages = pages;
    }

    public String getAuthor(){
        return author;
    }

    public int getPages(){
        return pages;
    }

    @Override
    public int getLoanDays(){
        return 21;
    }

    @Override
    public String getDetails() {
        return "    Author: " + author + "\n    Pages: " + pages;
    }
}

class DVD extends Item{

    private int minutesDuration;
    private String director;

    DVD(String title, int id, int minutesDuration, String director){
        super(title,id);
        this.minutesDuration = minutesDuration;
        this.director = director;
    }

    public int getMinutesDuration(){
        return minutesDuration;
    }

    public String getDirector(){
        return director;
    }

    @Override
    public int getLoanDays(){
        return 7;
    }

    @Override
    public String getDetails() {
        return "    Director: " + director +"\n    Minutes Duration: " + minutesDuration;
    }
}

class Magazine extends Item {

    private int issueNumber;
    private String month;

    Magazine(String title, int id, int issueNumber, String month) {
        super(title, id);
        this.issueNumber = issueNumber;
        this.month = month;
    }

    public int getIssueNumber(){
        return issueNumber;
    }

    public String getMonth(){
        return month;
    }

    @Override
    public int getLoanDays(){
        return 3;
    }

    @Override
    public String getDetails() {
        return "    Month: " + month + "\n    Issue Number: " + issueNumber;
    }
}

class Main2 {

    public static void main(String[]args){
        Item[] items = {
                new Book ("Java Basic", 12, "James Gosling", 554),
                new DVD ("Dragon Ball", 13, 4,"James Bond"),
                new Magazine ("Joey and Pepsi Case", 14, 123, "January")

        };

        for (Item i : items){
            System.out.println(i.getTitle() + "(ID: " + i.getId() + ") Days Period: " + i.getLoanDays());
            System.out.println(i.getDetails() + "\n");
        }
    }
}