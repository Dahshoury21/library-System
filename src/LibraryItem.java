public abstract class LibraryItem {
    private final String catalogueID;
    private final String title;
    private ItemStatus status;
    private String borrowerMemberID;
    private int renewalsUsed;

    public static final String LIBRARY_NAME = "Bayt Al Hekma Library";
    public static final double ADMINISTRATIVE_CHARGE = 10.0;
    private static int totalItemsAdded = 0;

    public LibraryItem(String catalogueID, String title) {
        this.catalogueID = catalogueID;
        this.title = title;
        this.status = ItemStatus.AVAILABLE;
        this.borrowerMemberID = null;
        this.renewalsUsed = 0;
        totalItemsAdded++;
    }

    public abstract double calculateFine(int overdueDays);
    public abstract int getLoanPeriodDays();
    public abstract String getCategoryName();

    public void display() {
        System.out.println("ID: " + catalogueID + " Category: " + getCategoryName() +
                " Title: " + title + " Status: " + status +
                " Borrower ID: " + (borrowerMemberID == null ? "None" : borrowerMemberID) +
                " Loan Period: " + getLoanPeriodDays() + " days" +
                " 1-Day Fine: " + calculateFine(1) + " EGP");
    }

    public boolean lend(String memberID) {
        if (status == ItemStatus.AVAILABLE) {
            this.status = ItemStatus.ON_LOAN;
            this.borrowerMemberID = memberID;
            return true;
        }
        else {
            return false;
        }
    }

    public void returnItem() {
        this.status = ItemStatus.AVAILABLE;
        this.borrowerMemberID = null;
        this.renewalsUsed = 0;
    }

    public boolean markAsLost() {
        if (this.status == ItemStatus.AVAILABLE) {
            this.status = ItemStatus.LOST;
            return true;
        }
        return false;
    }

    public void recordRenewal() {
        this.renewalsUsed++;
    }

    public String getCatalogueID() {
        return catalogueID;
    }
    public String getTitle() {
        return title;
    }
    public ItemStatus getStatus() {
        return status;
    }
    public String getBorrowerMemberID() {
        return borrowerMemberID;
    }
    public int getRenewalsUsed() {
        return renewalsUsed;
    }
    public static int getTotalItemsAdded() {
        return totalItemsAdded;
    }

}
