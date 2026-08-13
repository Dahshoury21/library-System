public class Member {
    private String name;
    private final String membershipID;
    private final MembershipType membershipType;
    private double balanceOwed;
    private int itemsHeld;

    public Member(String name, String membershipID, MembershipType membershipType) {
        this.name = name;
        this.membershipID = membershipID;
        this.membershipType = membershipType;
        this.balanceOwed = 0.0;
        this.itemsHeld = 0;
    }

    public Member(String name, String membershipID, MembershipType membershipType, double initialBalance) {
        this.name = name;
        this.membershipID = membershipID;
        this.membershipType = membershipType;
        if (initialBalance < 0) {
            this.balanceOwed = 0.0;
        } else {
            this.balanceOwed = initialBalance;
        }
        this.itemsHeld = 0;
    }

    public void reportInfo() {
        System.out.println("Member: " + name + " ID: " + membershipID + " Type: " + membershipType +
                " Items Held: " + itemsHeld + " Balance Owed: " + balanceOwed + " EGP");
    }

    public void setName(String name) {
        this.name = name;
    }

    public void receiveFine(double fine) {
        if (fine > 0) {
            this.balanceOwed += fine;
        }
    }

    public void makePayment(double amount) {
        if (amount > 0 && amount <= balanceOwed) {
            this.balanceOwed = balanceOwed -  amount;
        }
    }

    public boolean canBorrow() {
        return itemsHeld < 3 && balanceOwed <= 100.0;
    }

    public void recordBorrowing() {
        itemsHeld++;
    }

    public void recordReturn() {
        if (itemsHeld > 0) {
            itemsHeld--;
        }
    }

    public String getMembershipID() {
        return membershipID;
    }
    public MembershipType getMembershipType() {
        return membershipType;
    }
    public double getBalanceOwed() {
        return balanceOwed;
    }
    public int getItemsHeld() {
        return itemsHeld;
    }
    public String getName() {
        return name;
    }
}
