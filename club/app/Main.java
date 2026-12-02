package club.app;
import club.model.BasicMembership;
import club.model.Freezable;
import club.model.FreezeLimitException;
import club.model.Membership;
import club.model.PremiumMembership;

public class Main {
    public static void main(String[] args) {
        Membership[] memberships = new Membership[4];
        memberships[0] = new BasicMembership("Asha", 3);
        memberships[1] = new BasicMembership("Ravi");
        memberships[2] = new PremiumMembership("Meera", 6);
        memberships[3] = new PremiumMembership("Karan", 12);

        for (Membership member : memberships) {
            System.out.println("Created: " + member.receipt());
        }

        try {
            new BasicMembership("Tina", 0);
        } catch (RuntimeException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        processFreeze(memberships[2], 20);
        processFreeze(memberships[2], 15);
        processFreeze(memberships[3], 30);
        processFreeze(memberships[0], 10);

        double total = 0;
        for (Membership member : memberships) {
            total += member.totalFee();
        }

        System.out.println("Memberships created: " + Membership.getCreated());
        System.out.println("Total fees: Rs. " + String.format("%.2f", total));
    }

    private static void processFreeze(Membership member, int days) {
        if (member instanceof Freezable) {
            Freezable freezable = (Freezable) member;
            try {
                freezable.freeze(days);
                System.out.println(member.getName() + ": frozen "+ freezable.getFrozenDays() + " day(s)");
            } catch (FreezeLimitException e) {
                System.out.println(member.getName() + ": " + e.getMessage());
            }
        } else {
            System.out.println(member.getName()+ ": freezing not available for " + member.type());
        }
    }
}