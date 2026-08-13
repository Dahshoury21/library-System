public class Book extends LibraryItem implements Renewable {

    public Book(String catalogueID, String title, String author, int pageCount) {
        super(catalogueID, title);
    }

    @Override
    public double calculateFine(int overdueDays) {
        return overdueDays * 5.0;
    }

    @Override
    public int getLoanPeriodDays() {
        return 14;
    }

    @Override
    public String getCategoryName() {
        return "Book";
    }

    @Override
    public boolean renew() {
        if (getStatus() == ItemStatus.ON_LOAN && getRenewalsUsed() < getMaxRenewals()) {
            recordRenewal();
            return true;
        }
        else {
            return false;
        }
    }

    @Override
    public int getMaxRenewals() {
        return 2;
    }
}