import java.util.ArrayDeque;
import java.util.Deque;

public class Task2 {
    static SecureParcel bookS1() {
        SecureParcel s1 = new SecureParcel("S1", 3, 8);
        s1.addScan("Uttara");
        s1.addScan("Banani");
        s1.addScan("Motijheel");
        s1.addScan("Jatrabari");
        return s1;
    }

    public static void main(String[] args) {
        SecureParcel s1 = bookS1();
        s1.printLabel();
        System.out.println("Policy: " + s1.policy());
        System.out.println("Last scan: " + s1.lastScan());
        System.out.println("Saved scans: " + s1.savedScans());
    }
}

interface Insurable {
    int premium();

    default String policy() {
        return "BASIC";
    }
}

interface Trackable {
    void addScan(String hub);
    String lastScan();

    default String policy() {
        return "LIVE";
    }
}

class SecureParcel extends FragileParcel implements Insurable, Trackable {
    private static final int DECLARED_VALUE = 1000 + Task1.L * 10;
    private final Deque<String> scans = new ArrayDeque<>();

    public SecureParcel(String code, int weight, int distance) {
        super(code, weight, distance);
    }

    @Override
    public int premium() {
        return DECLARED_VALUE * 10 / 100;
    }

    @Override
    public int charge() {
        return super.charge() + premium();
    }

    @Override
    public String policy() {
        return Insurable.super.policy() + "+" + Trackable.super.policy();
    }

    @Override
    public void addScan(String hub) {
        if (scans.size() == 3) {
            scans.removeFirst();
        }
        scans.addLast(hub);
    }

    @Override
    public String lastScan() {
        return scans.peekLast();
    }

    public String savedScans() {
        return String.join(", ", scans);
    }
}
