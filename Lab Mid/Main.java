/*
 * Name       : MD YEAMIN FOYSAL
 * Student ID : 41250102642
 * K (last four digits of ID) = 2642
 *
 * Fine per day = 2 + (2642 mod 4) = 2 + 2 = 4 taka
 * Grace days = 3 + (2642 mod 3) = 3 + 2 = 5 days
 * First record number = 500 + (2642 mod 100) = 500 + 42 = 542
 */

import java.util.Scanner;

class BorrowRecord {
    static final int FINE_PER_DAY = 4;
    static final int GRACE_DAYS = 5;
    static final int MIN_DAYS = 1;
    static final int MAX_DAYS = 30;

    private static int nextRecordNo = 542;
    private static int recordCount = 0;

    private String title;
    private int daysKept;
    private int recordNo;

    BorrowRecord(String title, int daysKept) {
        this.recordNo = nextRecordNo;
        nextRecordNo++;
        recordCount++;

        this.title = title;
        setDaysKept(daysKept);
    }

    public void setDaysKept(int days) {
        if (days >= MIN_DAYS && days <= MAX_DAYS) {
            this.daysKept = days;
        }
    }

    public int getRecordNo() {
        return recordNo;
    }

    public String getTitle() {
        return title;
    }

    public int getDaysKept() {
        return daysKept;
    }

    public int calculateFine() {
        if (daysKept > GRACE_DAYS) {
            return (daysKept - GRACE_DAYS) * FINE_PER_DAY;
        }
        return 0;
    }

    public static int getRecordCount() {
        return recordCount;
    }
}

public class Main {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        BorrowRecord[] records = new BorrowRecord[3];

        for (int i = 0; i < records.length; i++) {
            System.out.println("Book " + (i + 1));

            System.out.print("Enter days kept: ");
            int days = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter book title: ");
            String title = sc.nextLine();

            records[i] = new BorrowRecord(title, days);
        }

        int totalFine = 0;
        System.out.println();
        System.out.println("----- Fine Desk Report ------ ");
        for (BorrowRecord r : records) {
            int fine = r.calculateFine();
            totalFine += fine;
            System.out.println("Record No: " + r.getRecordNo()
                    + " | Title: " + r.getTitle()
                    + " | Days Kept: " + r.getDaysKept()
                    + " | Fine: " + fine + " taka");
        }
        System.out.println("Total Fine: " + totalFine + " taka");

        System.out.println("Records created so far: " + BorrowRecord.getRecordCount());

        sc.close();
    }
}

/*
 * C1 (Prediction, written before the first run):
 *   Fine per day = 4, grace days = 5.
 *   Book 1: 12 days -> (12 - 5) * 4 = 28 taka.
 *   Book 2: 4 days  -> within grace, 0 taka.
 *   Book 3: 40 days -> outside 1..30, so it is rejected and days stay 0 -> 0 taka.
 *   Total fine = 28 + 0 + 0 = 28 taka.
 *
 * C2:
 *   BorrowRecord has a private static counter (nextRecordNo) that starts at 542.
 *   Because it is static, there is only one copy for the whole class, not one per
 *   object. Every time the constructor runs, it copies the current counter value
 *   into the new record's recordNo and then adds one to the counter. So the first
 *   record gets 542, the second 543, the third 544, and the user never types them.
 *   There is no setter for recordNo, so outside code cannot change it.
 *
 * C3:
 *   Scanner is in the java.util package (import java.util.Scanner;).
 *   If the import line is removed, the compiler stops with "cannot find symbol"
 *   errors for the class Scanner (on both the variable type and "new Scanner(...)"),
 *   because it no longer knows where the Scanner class comes from.
 */
