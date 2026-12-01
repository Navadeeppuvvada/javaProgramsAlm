class Package {
    public String destination;
    protected double weight;
    String sender;
    private int trackingId;

    Package(String destination, double weight, String sender, int trackingId) {
        this.destination = destination;
        this.weight = weight;
        this.sender = sender;
        this.trackingId = trackingId;
    }

    public void printLabel() {
        System.out.println("Destination: " + destination);
        System.out.println("Weight: " + weight);
        System.out.println("Sender: " + sender);
        System.out.println("Tracking Id: " + trackingId);
    }

    public int getTrackingId() {
        return trackingId;
    }
}

class Courier {
    void show(Package p) {
        System.out.println("public destination: " + p.destination);
        System.out.println("protected weight: " + p.weight);
        System.out.println("default sender: " + p.sender);
        System.out.println("private trackingId through getter only: " + p.getTrackingId());
    }
}

public class Program05 {
    public static void main(String[] args) {
        Package p = new Package("Hyderabad", 2.5, "Avinash", 101);
        p.printLabel();
        System.out.println();
        Courier c = new Courier();
        c.show(p);
    }
}
