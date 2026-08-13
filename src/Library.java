import java.util.ArrayList;
import java.util.List;

public class Library {
    private List<LibraryItem> catalogue = new ArrayList<>();
    private List<Member> members = new ArrayList<>();
    private final int MAX_CATALOGUE_CAPACITY = 100;
    private final int MAX_MEMBERS_CAPACITY = 50;

    public boolean registerItem(LibraryItem item) {
        if (catalogue.size() >= MAX_CATALOGUE_CAPACITY) return false;
        if (findItemByID(item.getCatalogueID()) != null) return false;
        catalogue.add(item);
        return true;
    }

    public boolean registerMember(Member member) {
        if (members.size() >= MAX_MEMBERS_CAPACITY) return false;
        if (findMemberByID(member.getMembershipID()) != null) return false;
        members.add(member);
        return true;
    }

    public LibraryItem findItemByID(String id) {
        for (LibraryItem item : catalogue) {
            if (item.getCatalogueID().equalsIgnoreCase(id)) return item;
        }
        return null;
    }

    public Member findMemberByID(String id) {
        for (Member m : members) {
            if (m.getMembershipID().equalsIgnoreCase(id)) return m;
        }
        return null;
    }

    public void listCatalogue() {
        for (LibraryItem item : catalogue) {
            item.display();
        }
    }

    public void listItemsByStatus(ItemStatus status) {
        for (LibraryItem item : catalogue) {
            if (item.getStatus() == status) {
                item.display();
            }
        }
    }

    public void listAllMembers() {
        for (Member m : members) {
            m.reportInfo();
        }
    }

    public int getItemsOnLoanCount() {
        int count = 0;
        for (LibraryItem item : catalogue) {
            if (item.getStatus() == ItemStatus.ON_LOAN) count++;
        }
        return count;
    }

    public double getLoanRate() {
        if (catalogue.isEmpty()) return 0.0;
        return (double) getItemsOnLoanCount() / catalogue.size() * 100.0;
    }

    public double getTotalOutstanding() {
        double total = 0;
        for (Member m : members) {
            total += m.getBalanceOwed();
        }
        return total;
    }

    public double calculateProjectedFines(int overdueDays) {
        double projected = 0;
        for (LibraryItem item : catalogue) {
            if (item.getStatus() == ItemStatus.ON_LOAN) {
                projected += item.calculateFine(overdueDays);
            }
        }
        return projected;
    }

    public boolean lendItem(String itemID, String memberID) {
        LibraryItem item = findItemByID(itemID);
        Member member = findMemberByID(memberID);
        if (item == null || member == null) return false;
        if (item.getStatus() != ItemStatus.AVAILABLE || !member.canBorrow()) return false;

        if (item.lend(memberID)) {
            member.recordBorrowing();
            return true;
        }
        return false;
    }

    public void returnItem(String itemID, int overdueDays) {
        if (overdueDays < 0) return;
        LibraryItem item = findItemByID(itemID);
        if (item == null || item.getStatus() != ItemStatus.ON_LOAN) return;

        String memberID = item.getBorrowerMemberID();
        Member member = findMemberByID(memberID);

        double baseFine = item.calculateFine(overdueDays);
        double waiver = member != null ? member.getMembershipType().getWaiverRate() : 0.0;
        double discountedFine = baseFine * (1.0 - waiver);
        double totalCharge = discountedFine + LibraryItem.ADMINISTRATIVE_CHARGE;

        if (overdueDays == 0) {
            totalCharge = 0.0;
        }

        if (member != null && totalCharge > 0) {
            member.receiveFine(totalCharge);
        }

        item.returnItem();
        if (member != null) {
            member.recordReturn();
        }

        System.out.println("Return processed. Base Fine: " + baseFine + " Waiver: " + (waiver * 100) +
                "% Admin Charge: " + (overdueDays == 0 ? 0 : LibraryItem.ADMINISTRATIVE_CHARGE) +
                "Total Charged to Member: " + totalCharge);
    }

    public void renewItem(String itemID) {
        LibraryItem item = findItemByID(itemID);
        if (item == null) {
            System.out.println("Item not found.");
            return;
        }
        if (item instanceof Renewable) {
            Renewable rItem = (Renewable) item;
            if (rItem.renew()) {
                System.out.println("Renewal successful.");
            } else {
                System.out.println("Renewal failed (not on loan or limit reached).");
            }
        } else {
            System.out.println("This item type (e.g., DVD) does not support renewal.");
        }
    }

    public boolean markItemAsLost(String itemID) {
        LibraryItem item = findItemByID(itemID);
        if (item != null) {
            return item.markAsLost();
        }
        return false;
    }

    public void printReport() {
        System.out.println("Library Report");
        System.out.println("Catalogue Size: " + catalogue.size());
        System.out.println("Items Ever Added: " + LibraryItem.getTotalItemsAdded());
        System.out.println("Items on Loan: " + getItemsOnLoanCount());
        System.out.println("Loan Rate: " + getLoanRate());
        System.out.println("Total Outstanding Fines: " + getTotalOutstanding());
        System.out.println("Projected Fines (5-day overdue scenario): " + calculateProjectedFines(5) + " EGP");
    }
}