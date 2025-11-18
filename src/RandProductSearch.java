import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.RandomAccessFile;

public class RandProductSearch extends JFrame {

    private JTextField searchField = new JTextField(20);
    private JTextArea resultArea = new JTextArea(20, 50);

    public RandProductSearch() {
        super("Random Product Search");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel top = new JPanel();
        top.add(new JLabel("Search Name:"));
        top.add(searchField);

        JButton searchBtn = new JButton("Search");
        JButton quitBtn = new JButton("Quit");
        top.add(searchBtn);
        top.add(quitBtn);

        resultArea.setEditable(false);

        add(top, BorderLayout.NORTH);
        add(new JScrollPane(resultArea), BorderLayout.CENTER);

        searchBtn.addActionListener(this::searchProducts);
        quitBtn.addActionListener(e -> System.exit(0));

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void searchProducts(ActionEvent e) {
        String q = searchField.getText().toLowerCase();
        resultArea.setText("");

        try (RandomAccessFile raf = new RandomAccessFile("products.dat", "r")) {
            long count = raf.length() / Product.RECORD_SIZE;

            for (int i = 0; i < count; i++) {
                raf.seek(i * Product.RECORD_SIZE);
                Product p = Product.readFromRandom(raf);

                if (p.getName().toLowerCase().contains(q)) {
                    resultArea.append(p.toString() + "\n\n");
                }
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new RandProductSearch();
    }
}
