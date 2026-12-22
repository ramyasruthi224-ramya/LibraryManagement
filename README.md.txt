Library data in CSV files and the results to check against.

WHAT IS INSIDE
--------------
- books.csv
    20 fictional books: ISBN, title, author, year and whether the book is available.
- expected_checks.md
    What your program should find in this data: the overdue loans, search results and sort
    order.
- loans.csv
    10 loans with issue and due dates (14-day loan); some are overdue on 2026-12-07.
- members.csv
    8 fictional members.

USEFUL LINKS
------------
- Eclipse Temurin JDK: https://adoptium.net/
    Free Java (JDK) download
- Java API documentation: https://docs.oracle.com/en/java/javase/21/docs/api/

HOW TO USE THESE FILES
----------------------
1. Load the three CSV files at start (or use them as the first data your program saves).
2. Build the features, then check them with expected_checks.md.
3. Save, restart and load: the data must be the same.

GOOD TO KNOW
------------
- Dates are in ISO format (yyyy-MM-dd): LocalDate.parse() reads them directly.

These files were made by VirtualWorks for internship practice. You may use them in this
task and show your finished work in your portfolio.
