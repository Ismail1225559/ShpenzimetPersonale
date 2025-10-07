import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class ShpenzimeFrame extends JFrame {
    private JTextField txtIncome, txtExpense, txtQuantity, txtDate, txtType;
    private JLabel lblTotalIncome, lblTotalExpense, lblDifference;
    private JButton btnAdd, btnClear;
    private JTextArea txtExpenseList;

    private ShpenzimeManager expenseManager;

    public ShpenzimeFrame() {
        expenseManager = new ShpenzimeManager();
        setTitle("Aplikacioni i Shpenzimeve Personale");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 400); // Increased width to accommodate the new JTextArea
        setLocationRelativeTo(null);

        // Krijimi i komponentëve të formës
        JPanel panelInput = new JPanel(new GridLayout(0, 2, 5, 5));

        panelInput.add(new JLabel("Të Ardhura:"));
        txtIncome = new JTextField();
        panelInput.add(txtIncome);

        panelInput.add(new JLabel("Shpenzime:"));
        txtExpense = new JTextField();
        panelInput.add(txtExpense);

        panelInput.add(new JLabel("Sasia:"));
        txtQuantity = new JTextField();
        panelInput.add(txtQuantity);

        panelInput.add(new JLabel("Data (YYYY-MM-DD):"));
        txtDate = new JTextField();
        panelInput.add(txtDate);

        panelInput.add(new JLabel("Lloji:"));
        txtType = new JTextField();
        panelInput.add(txtType);

        btnAdd = new JButton("Shto regjistrim");
        panelInput.add(btnAdd);

        btnClear = new JButton("Fshi të gjitha");
        panelInput.add(btnClear);

        // Panel për shfaqjen e totalëve
        JPanel panelTotals = new JPanel(new GridLayout(3, 1));
        lblTotalIncome = new JLabel("Total Të Ardhura: 0");
        lblTotalExpense = new JLabel("Total Shpenzime: 0");
        lblDifference = new JLabel("Diferenca: 0");

        panelTotals.add(lblTotalIncome);
        panelTotals.add(lblTotalExpense);
        panelTotals.add(lblDifference);

        // JTextArea për shfaqjen e listës së shpenzimeve
        txtExpenseList = new JTextArea();
        txtExpenseList.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(txtExpenseList);

        // Shtojmë veprimet e butonave
        btnAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addExpenseRecord();
            }
        });

        btnClear.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                expenseManager.clear();
                updateTotals();
                updateExpenseList();
            }
        });

        // Organizimi i panelit kryesor
        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(panelInput, BorderLayout.CENTER);
        getContentPane().add(panelTotals, BorderLayout.SOUTH);
        getContentPane().add(scrollPane, BorderLayout.EAST); // Add the JTextArea to the right side
    }

    // Metoda për shtimin e një regjistrimi
    private void addExpenseRecord() {
        try {
            double income = Double.parseDouble(txtIncome.getText());
            double expense = Double.parseDouble(txtExpense.getText());
            int quantity = Integer.parseInt(txtQuantity.getText());
            LocalDate date = LocalDate.parse(txtDate.getText());
            String type = txtType.getText();

            // Gjenerojmë një ID të thjeshtë duke përdorur numrin aktual të regjistrimeve
            int id = expenseManager.getShpenzimet().size() + 1;

            Shpenzime s = new Shpenzime(id, income, expense, date, quantity, type);
            expenseManager.addShpenzime(s);

            updateTotals();
            updateExpenseList();

            // Pas shtimit, pastron fushat e inputit
            txtIncome.setText("");
            txtExpense.setText("");
            txtQuantity.setText("");
            txtDate.setText("");
            txtType.setText("");
        } catch (NumberFormatException | DateTimeParseException ex) {
            JOptionPane.showMessageDialog(this, "Gabim në formatin e inputit! Sigurohuni që data të jetë në formatin YYYY-MM-DD dhe numrat të jenë të saktë.", "Gabim", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Metoda për rifreskimin e totalëve në ndërfaqe
    private void updateTotals() {
        lblTotalIncome.setText("Total Të Ardhura: " + expenseManager.getTotalArdhura());
        lblTotalExpense.setText("Total Shpenzime: " + expenseManager.getTotalShpenzime());
        lblDifference.setText("Diferenca: " + expenseManager.getDiferenca());
    }

    // Metoda për rifreskimin e listës së shpenzimeve në ndërfaqe
    private void updateExpenseList() {
        StringBuilder sb = new StringBuilder();
        for (Shpenzime s : expenseManager.getShpenzimet()) {
            sb.append("Shpenzime: ").append(s.getVlereShpenzime())
                    .append(", Lloji: ").append(s.getLloji()).append("\n");
        }
        txtExpenseList.setText(sb.toString());
    }

    // Metoda kryesore për nisjen e aplikacionit
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new ShpenzimeFrame().setVisible(true);
            }
        });
    }
}