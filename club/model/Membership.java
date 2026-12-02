package club.model;

public abstract class Membership {
    private static int counter = 0;

    private final String id;
    private final String name;
    private final int months;

    public Membership(String name) {
        this(name, 1);
    }

    public Membership(String name, int months) {
        if (months < 1 || months > 24) {
            throw new InvalidDurationException(months);
        }

        counter++;
        this.id = String.format("FC%03d", counter);
        this.name = name;
        this.months = months;
    }
    

    public final String getId() {
        return id;
    }

    public final String getName() {
        return name;
    }

    public final int getMonths() {
        return months;
    }

    public abstract String type();

    protected abstract double monthlyFee();

    public double totalFee() {
        return monthlyFee() * months;
    }

    public String receipt() {
        return id + " " + name + " " + type() + " " + months+ " month(s) Rs. " + String.format("%.2f", totalFee());
    }

    public static int getCreated() {
        return counter;
    }
}
