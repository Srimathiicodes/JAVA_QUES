class Report {

    String title;
    String author;
    int pages;
    String format;
    String colour;

    Report(String title) {
        this(title, "Unknown", 1, "PDF", "Black");
    }

    Report(String title, String author, int pages) {
        this(title, author, pages, "PDF", "Black");
    }

    private Report(String title, String author,
                   int pages, String format, String colour) {

        this.title = title;
        this.author = author;
        this.pages = pages;
        this.format = format;
        this.colour = colour;
    }

    static Report quick(String title) {
        return new Report(title);
    }

    static Report full(String title, String author, int pages) {
        return new Report(title, author, pages);
    }

    static class Builder {

        String title;
        String author = "Unknown";
        int pages = 1;
        String format = "PDF";
        String colour = "Black";

        Builder(String title) {
            this.title = title;
        }

        Builder author(String author) {
            this.author = author;
            return this;
        }

        Builder pages(int pages) {
            this.pages = pages;
            return this;
        }

        Builder format(String format) {
            this.format = format;
            return this;
        }

        Builder colour(String colour) {
            this.colour = colour;
            return this;
        }

        Report build() {
            return new Report(title, author, pages, format, colour);
        }
    }

    void display() {
        System.out.println(title + " | " + author +
                " | " + pages + " | " + format + " | " + colour);
    }

    public static void main(String[] args) {

        Report r1 = new Report("Java Report");

        Report r2 = Report.full("Java Report", "Arun", 20);

        Report r3 = new Report.Builder("Java Report")
                .author("Arun")
                .pages(20)
                .format("DOCX")
                .colour("Blue")
                .build();

        r1.display();
        r2.display();
        r3.display();
    }
}

/*
Builder is preferred when many optional fields exist
because it improves readability and flexibility.
*/
