public class Task4 {
    public static void main(String[] args) {
        Parcel[] parcels = Task3.bookParcels();
        BillingDesk desk = new BillingDesk();
        Rider[] riders = {new BikeRider("Bike Rider"), new VanRider("Van Rider")};

        for (Parcel p : parcels) {
            for (Rider rider : riders) {
                if (rider.canCarry(p)) {
                    rider.deliver(p);
                    System.out.println(p.getCode() + " -> " + rider.getName());
                    break;
                }
            }
        }

        int totalCommissions = 0;
        for (Rider rider : riders) {
            System.out.println(rider.getName() + " earned Tk " + rider.earned());
            totalCommissions += rider.earned();
        }

        int netIncome = desk.fee(parcels) - totalCommissions;
        System.out.println("Hub net income: Tk " + netIncome);
    }
}

interface Payable {
    int earned();
}

abstract class Rider implements Payable {
    private final String name;
    private int total = 0;

    public Rider(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract boolean canCarry(Parcel p);
    public abstract int commission(Parcel p);

    public void deliver(Parcel p) {
        total += commission(p);
    }

    @Override
    public int earned() {
        return total;
    }
}

class BikeRider extends Rider {
    public BikeRider(String name) {
        super(name);
    }

    @Override
    public boolean canCarry(Parcel p) {
        return p.getWeight() <= 5 && !(p instanceof Insurable);
    }

    @Override
    public int commission(Parcel p) {
        return p.charge() * 12 / 100;
    }
}

class VanRider extends Rider {
    public VanRider(String name) {
        super(name);
    }

    @Override
    public boolean canCarry(Parcel p) {
        return true;
    }

    @Override
    public int commission(Parcel p) {
        return p.charge() * 8 / 100 + 30;
    }
}
