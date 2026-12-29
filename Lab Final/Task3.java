public class Task3 {
    static Parcel[] bookParcels() {
        return new Parcel[] {Task1.bookD1(), Task1.bookF1(), Task2.bookS1()};
    }

    public static void main(String[] args) {
        Parcel[] parcels = bookParcels();
        BillingDesk desk = new BillingDesk();
        int above170 = 0;

        for (Parcel p : parcels) {
            p.printLabel();
            int finalFee = desk.fee(p);
            System.out.println("Final fee: Tk " + finalFee);
            if (finalFee > 170) {
                above170++;
            }
        }

        System.out.println("Total fees: Tk " + desk.fee(parcels));
        System.out.println("Parcels above Tk 170: " + above170);
    }
}

class BillingDesk {
    private static final int DISCOUNT_PERCENT = 5 + Task1.L % 6;

    public int fee(Parcel p) {
        return fee(p, DISCOUNT_PERCENT);
    }

    public int fee(Parcel p, int percent) {
        int charge = p.charge();
        if (p instanceof Insurable) {
            return charge;
        }
        int discount = charge * percent / 100;
        return charge - discount;
    }

    public int fee(Parcel[] parcels) {
        int total = 0;
        for (Parcel p : parcels) {
            total += fee(p);
        }
        return total;
    }
}
