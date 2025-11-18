public class Product {
    private String name;
    private String description;
    private String ID;
    private double cost;

    public static final int NAME_LEN = 35;
    public static final int DESC_LEN = 75;
    public static final int ID_LEN = 6;

    // 116 chars * 2 bytes + double (8 bytes) = 240 bytes
    public static final int RECORD_SIZE = (NAME_LEN + DESC_LEN + ID_LEN) * 2 + 8;

    public Product(String name, String description, String ID, double cost) {
        this.name = name;
        this.description = description;
        this.ID = ID;
        this.cost = cost;
    }

    public String getName() { return name; }
    public String getDescription() { return description; }
    public String getID() { return ID; }
    public double getCost() { return cost; }

    // ---- Helper methods ----

    public static String pad(String s, int length) {
        if (s == null) s = "";
        if (s.length() > length) return s.substring(0, length);
        StringBuilder sb = new StringBuilder(s);
        while (sb.length() < length)
            sb.append(' ');
        return sb.toString();
    }

    public void writeRandom(java.io.RandomAccessFile raf) throws java.io.IOException {
        raf.writeChars(pad(name, NAME_LEN));
        raf.writeChars(pad(description, DESC_LEN));
        raf.writeChars(pad(ID, ID_LEN));
        raf.writeDouble(cost);
    }

    public static String readFixedString(java.io.RandomAccessFile raf, int length)
            throws java.io.IOException {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            sb.append(raf.readChar());
        }
        return sb.toString().trim();
    }

    public static Product readFromRandom(java.io.RandomAccessFile raf)
            throws java.io.IOException {

        String name = readFixedString(raf, NAME_LEN);
        String desc = readFixedString(raf, DESC_LEN);
        String id = readFixedString(raf, ID_LEN);
        double cost = raf.readDouble();

        return new Product(name, desc, id, cost);
    }

    @Override
    public String toString() {
        return String.format("Name: %s | ID: %s | Cost: %.2f\nDesc: %s\n",
                name, ID, cost, description);
    }
}
