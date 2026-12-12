interface Switchable {
    void turnOn();
    void turnOff();
}

interface Adjustable {
    void adjust(int level);
}

class Light implements Switchable, Adjustable {
    public void turnOn() {
        System.out.println("Light is ON");
    }

    public void turnOff() {
        System.out.println("Light is OFF");
    }

    public void adjust(int level) {
        System.out.println("Light brightness set to " + level + "%");
    }

    public void adjust(int level, String colour) {
        System.out.println("Light brightness set to " + level + "% with " + colour + " colour");
    }
}

class Fan implements Switchable, Adjustable {
    public void turnOn() {
        System.out.println("Fan is ON");
    }

    public void turnOff() {
        System.out.println("Fan is OFF");
    }

    public void adjust(int level) {
        System.out.println("Fan speed set to " + level);
    }
}

class Projector implements Switchable {
    public void turnOn() {
        System.out.println("Projector is ON");
    }

    public void turnOff() {
        System.out.println("Projector is OFF");
    }
}

public class Task2 {
    public static void main(String[] args) {
        Light light = new Light();
        Fan fan = new Fan();
        Projector projector = new Projector();

        Switchable[] devices = new Switchable[3];
        devices[0] = light;
        devices[1] = fan;
        devices[2] = projector;

        for (Switchable s : devices) {
            s.turnOn();
        }

        Adjustable[] adjustables = new Adjustable[2];
        adjustables[0] = light;
        adjustables[1] = fan;

        for (Adjustable a : adjustables) {
            a.adjust(70);
        }

        light.adjust(40, "warm");

        for (Switchable s : devices) {
            s.turnOff();
        }
    }
}