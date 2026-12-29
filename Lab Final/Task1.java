public class Task1 {
    static final int L = 42;

    static DocumentParcel bookD1() {
        return new DocumentParcel("D1", 1, 10 + L % 7);
    }

    static FragileParcel bookF1() {
        return new FragileParcel("F1", 4 + L % 4, 12);
    }

    public static void main(String[] args) {
        DocumentParcel d1 = bookD1();
        FragileParcel f1 = bookF1();

        d1.printLabel();
        f1.printLabel();
    }
}

abstract class Parcel {
    private final String code;
    private final int weight;
    private final int distance;

    public Parcel(String code, int weight, int distance) {
        this.code = code;
        this.weight = weight;
        this.distance = distance;
    }

    public String getCode() {
        return code;
    }

    public int getWeight() {
        return weight;
    }

    public int getDistance() {
        return distance;
    }

    public abstract int charge();

    public void printLabel() {
        String type = getClass().getSimpleName();
        System.out.println(code + " | " + type + " | Tk " + charge());
    }
}

class DocumentParcel extends Parcel {
    public DocumentParcel(String code, int weight, int distance) {
        super(code, weight, distance);
    }

    @Override
    public int charge() {
        return 40 + 2 * getDistance();
    }
}

class FragileParcel extends Parcel {
    public FragileParcel(String code, int weight, int distance) {
        super(code, weight, distance);
    }

    @Override
    public int charge() {
        int amount = 60 + 15 * getWeight() + 3 * getDistance();
        if (getWeight() > 5) {
            amount += 25;
        }
        return amount;
    }
}
