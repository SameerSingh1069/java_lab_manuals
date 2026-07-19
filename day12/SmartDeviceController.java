package day12;

interface SmartDevice {

    void turnOn();

    void turnOff();
}

class SmartLight implements SmartDevice {

    public void turnOn() {
        System.out.println("Smart Light is ON.");
    }

    public void turnOff() {
        System.out.println("Smart Light is OFF.");
    }
}

class SmartFan implements SmartDevice {

    public void turnOn() {
        System.out.println("Smart Fan is ON.");
    }

    public void turnOff() {
        System.out.println("Smart Fan is OFF.");
    }
}

public class SmartDeviceController {

    public static void main(String[] args) {

        SmartDevice light = new SmartLight();
        SmartDevice fan = new SmartFan();

        light.turnOn();
        light.turnOff();

        System.out.println();

        fan.turnOn();
        fan.turnOff();
    }
}