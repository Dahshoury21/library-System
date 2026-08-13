public class Magazine extends LibraryItem implements Renewable {

    public Magazine(String catalogueID, String title, int issueNumber) {
        super(catalogueID, title);
    }

    @Override
    public double calculateFine(int overdueDays) {
        double fine = overdueDays * 3.0;
        return Math.min(fine, 30.0); // بحد أقصى 30 جنيه[cite: 1]
    }

    @Override
    public int getLoanPeriodDays() {
        return 7;
    }

    @Override
    public String getCategoryName() {
        return "Magazine";
    }

    @Override
    public boolean renew() {
        if (getStatus() == ItemStatus.ON_LOAN && getRenewalsUsed() < getMaxRenewals()) {
            recordRenewal();
            return true;
        }
        return false;
    }

    @Override
    public int getMaxRenewals() {
        return 1;
    }
}