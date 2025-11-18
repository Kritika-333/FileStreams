import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.RandomAccessFile;

public class RandProductMaker extends JFrame {

    private JTextField nameField = new JTextField(30);
    private JTextField idField = new JTextField(10);
    private JTextField costField = new JTextField(10);
    private JTextArea descArea = new JTextArea(4, 30);
    private JTextField recordCountField = new JTextField(10);

    public RandProductMaker() {
        super("Random Product Maker");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel panel = new JPanel(new GridLayout(6, 2));

        panel.add(new JLabel("Product Name:"));
        panel.add(nameField);

        panel.add(new JLabel("Description:"));
        panel.add(new JScrollPane(descArea));

        panel.add(new JLabel("ID (6 chars):"));
        panel.add(idField);

        panel.add(new JLabel("Cost:"));
        panel.add(costField);

        panel.add(new JLabel("Record Count:"));
        recordCountField.setEditable(false);
        panel.add(recordCountField);

        JButton addBtn = new JButton("Add Record");
        JButton clearBtn = new JButton("Clear");
        JButton quitBtn = new JButton("Quit");

        JPanel bottom = new JPanel();
        bottom.add(addBtn);
        bottom.add(clearBtn);
        bottom.add(quitBtn);

        add(panel, BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);

        // ---- ACTIONS ----

        addBtn.addActionListener(this::addRecord);
        clearBtn.addActionListener(e -> clearFields());
        quitBtn.addActionListener(e -> System.exit(0));

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void addRecord(ActionEvent e) {
        try (RandomAccessFile raf = new RandomAccessFile("products.dat", "rw")) {
            raf.seek(raf.length());

            Product p = new Product(
                    nameField.getText(),
                    descArea.getText(),
                    idField.getText(),
                    Double.parseDouble(costField.getText())
            );

            p.writeRandom(raf);

            long count = raf.length() / Product.RECORD_SIZE;
            recordCountField.setText(String.valueOf(count));

            clearFields();

            JOptionPane.showMessageDialog(this, "Record added!");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    private void clearFields() {
        nameField.setText("");
        descArea.setText("");
        idField.setText("");
        costField.setText("");
    }

    public static void main(String[] args) {
        new RandProductMaker();
    }
}
