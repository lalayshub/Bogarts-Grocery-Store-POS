
import Logic.Clock;
import Logic.FileHandler;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import Logic.ProductListLogic;
import Logic.SaleRecord;
import java.util.ArrayList;
import java.time.format.DateTimeParseException;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.Scanner;
import javax.swing.BoxLayout;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import java.io.File;
import javax.swing.BorderFactory;
import java.time.ZoneId;
//dapat may search product
//logo
//initial amount si cashier, text file, trans-> add/minus sa initial amount

public class SalesHistoryAndProductList extends javax.swing.JFrame {

    private static final String SEARCH_PLACEHOLDER = "Search Product Stock";
    private String logInId;
    private final ProductListLogic screenLogic = new ProductListLogic();
    private JLabel[] productRowLabels;
    private JButton[] restockButtons;
    ArrayList<JLabel> salesPreviewLabel = new ArrayList<>();//para sa successful transaction, automatic na ga-add sa salesHistory
    ArrayList<SaleRecord> sales = new ArrayList<>();// daya do ga buyot it transaction records

    public void setLogIn(String logInId) {//access the logIn Id from productcartFrmae
        this.logInId = logInId;
    }

    private void loadSales() {
        //retrieve previous trans from the file
        try {
            File file = new File("data/sales_history.txt");

            file.getParentFile().mkdirs();
            file.createNewFile();
            Scanner sc = new Scanner(file);

            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] data = line.split("\\s*\\|\\s*");//0/more whitespaces characters, pipe character(separate data using pipe and removes spaces aroundit) 

                if (data.length < 4 || data[0].isEmpty()) {
                    continue;
                }

                SaleRecord record = new SaleRecord(data[0], data[2], LocalDate.parse(data[1], dateFormat), Double.parseDouble(data[3]), "");//each line from the txt file hay magiging object

                sales.add(record);//add sa arraylist
                addSalesPreview(record);//display sa row
            }

            sc.close();

        } catch (Exception e) {
            System.out.println("No previous sales found.");
        }

        updateTotalSales();

    }

    private void filterSalesPreview() {
        //based on selected startdate, enddate
        salesPreviewPanel.removeAll();//remove the rows
        salesPreviewLabel.clear();

        LocalDate start = null;
        LocalDate end = null;
        try {
            if (fromDateChooser.getDate() != null) {
                start = fromDateChooser.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            }
            if (toDateChooser.getDate() != null) {
                end = toDateChooser.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            }
            if (start != null && end == null) {
                end = start;
            }
            if (end != null && start == null) {
                start = end;
            }

            for (SaleRecord sale : sales) {
                if ((start == null || !sale.date.isBefore(start)) && (end == null || !sale.date.isAfter(end))) {
                    addSalesPreview(sale);
                }
            }

            salesPreviewPanel.revalidate();//updates after removing
            salesPreviewPanel.repaint();//refresh

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Invalid date format.");
        }

    }

    public SalesHistoryAndProductList() {
        initComponents();
        setResizable(false);
        setTitle("Sales History and Product List");
        salesPreviewPanel.setLayout(new BoxLayout(salesPreviewPanel, BoxLayout.Y_AXIS));
        jPanel1.setFocusable(true);
        pack();
        setLocationRelativeTo(null);

        Clock.startClock(Time, Date);
        initScreenLogic();
        loadSales();//retrieve previous transaction
        fromDateChooser.getJCalendar().setWeekOfYearVisible(false);
        toDateChooser.getJCalendar().setWeekOfYearVisible(false);

    }

    //receive it info halin sa receipt after it successful payment
    public boolean recordSuccessfulSale(String transactionNo, String cashierId, LocalDate date, double totalAmountDue, String receipt) {

        SaleRecord record = new SaleRecord(transactionNo, cashierId, date, totalAmountDue, receipt);//completed transaction details
        FileHandler fileHandler = new FileHandler();

        if (fileHandler.saveSale(record)) {
            sales.add(record);
            addSalesPreview(record);
            updateTotalSales();

            return true;
        } else {
            JOptionPane.showMessageDialog(this, "Error saving transaction.");
            return false;
        }
    }

    private void viewReceipt(SaleRecord sale) {
        //retrieve the saved file of the selected trans ag display it messageDialog using jtextarea
        try {
            File file = new File("data/" + sale.transactionNo + ".txt");
            Scanner scanner = new Scanner(file);

            String receiptText = "";

            while (scanner.hasNextLine()) {
                receiptText += scanner.nextLine() + "\n";//line break
            }

            scanner.close();

            JTextArea area = new JTextArea(receiptText);
            area.setEditable(false);
            area.setFont(new java.awt.Font("Monospaced", java.awt.Font.PLAIN, 12));

            JOptionPane.showMessageDialog(this, new JScrollPane(area), "Receipt", JOptionPane.PLAIN_MESSAGE);//display full receipt

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Receipt not found!");
        }
    }

    private void addSalesPreview(SaleRecord sale) {
        JLabel preview = new JLabel(sale.formatRow());

        preview.setBackground(new Color(204, 204, 204));
        preview.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 1));
        preview.setForeground(Color.BLACK);
        preview.setOpaque(true);

        preview.setPreferredSize(new Dimension(395, 43));
        preview.setMinimumSize(new Dimension(395, 43));
        preview.setMaximumSize(new Dimension(395, 43));
        preview.setAlignmentX(Component.LEFT_ALIGNMENT);

        preview.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        salesPreviewLabel.add(preview);
        salesPreviewPanel.add(preview);

        salesPreviewPanel.revalidate();//for layout update
        salesPreviewPanel.repaint();//refresh the display

        preview.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent e) {
                viewReceipt(sale);
            }
        });

    }
    DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("MM/dd/yyyy");

    private void updateTotalSales() {//displays the sales based on the date&time input, but while there is no input it will the display the sales overtime

        double totalSales = 0.0;
        try {
            LocalDate start = null;
            LocalDate end = null;

            if (fromDateChooser.getDate() != null) {
                start = fromDateChooser.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            }
            if (toDateChooser.getDate() != null) {
                end = toDateChooser.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            }

            for (SaleRecord sale : sales) {
                if ((start == null || !sale.date.isBefore(start)) && (end == null || !sale.date.isAfter(end))) {
                    totalSales = totalSales += sale.totalAmountDue;
                }
            }
            lblTotalSales.setText("Total Sales: Php " + String.format("%,.2f", totalSales));
        } catch (DateTimeParseException e) {
            JOptionPane.showMessageDialog(this, "Invalid date format!");
        }

    }

    private void initScreenLogic() {

        //////////// nag add ako
         addWindowFocusListener(new WindowAdapter() {
            @Override
            public void windowGainedFocus(WindowEvent e) {
                refreshStockView();
            }
        });

        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                refreshStockView();
            }
        });

        productRowLabels = new JLabel[]{
            jLabel8, jLabel9, jLabel10, jLabel11, jLabel12, jLabel13, jLabel14
        };
        restockButtons = new JButton[]{
            jButton1, jButton2, jButton3, jButton4, jButton5, jButton6, jButton7
        };

        Date.setForeground(new Color(102, 102, 102));
        jLabel7.setText(" Item ID         |                 Name                 |         Stock");
        jLabel16.setText("RESTOCK");

        for (JButton btn : restockButtons) {
            btn.setText("ADD STOCK");
        }

        for (int i = 0; i < restockButtons.length; i++) {
            final int rowIndex = i;
            restockButtons[i].addActionListener(e -> handleRestockClick(rowIndex));
        }
        setupSearchPlaceholder(jTextField1, SEARCH_PLACEHOLDER);
        jTextField1.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                refreshProductRows();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                refreshProductRows();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                refreshProductRows();
            }
        });
        refreshProductRows();
    }

    private String getActiveSearchKeyword() {
        String text = jTextField1.getText().trim();
        return text.equals(SEARCH_PLACEHOLDER) ? "" : text;
    }

    private void refreshProductRows() {
        int count = screenLogic.searchProducts(getActiveSearchKeyword()).size();

        for (int i = 0; i < productRowLabels.length; i++) {
            if (i < count) {
                productRowLabels[i].setText(screenLogic.getProductRowText(i));
                productRowLabels[i].setVisible(true);
                restockButtons[i].setVisible(true);
            } else {
                productRowLabels[i].setText("");
                productRowLabels[i].setVisible(false);
                restockButtons[i].setVisible(false);
            }
        }
    }

    //////////// iya nag bag o it code 
    ///
   
   private void handleRestockClick(int rowIndex) {
        Product.ProductsCatalog.getInstance().syncStockFromFile();

        Product.ProductsCatalog.Item selected = screenLogic.getProductAt(rowIndex);
        if (selected == null) {
            return;
        }

        int currentStock = selected.getStock();

        RestockItemDialog dialog = new RestockItemDialog(
                this,
                true,
                selected.getId(),
                selected.getName(),
                currentStock
        );
        dialog.setVisible(true);

        if (!dialog.isSaved()) {
            return;
        }

        int qty = dialog.getAddedQuantity();
        boolean added = Product.ProductsCatalog.getInstance().addStockAndSave(selected, qty);
        if (!added) {
            return;
        }

        JOptionPane.showMessageDialog(
                this,
                "Successfully saved! New Stock: " + dialog.getNewStock(),
                "Success",
                JOptionPane.INFORMATION_MESSAGE
        );
        refreshProductRows();
    }

    ////////////////////////// hasta iya
   //////////////
   
   public void refreshStockView() {
        Product.ProductsCatalog.getInstance().syncStockFromFile();
        refreshProductRows();
    }
// BAGONG ADD: Helper method para sa placeholder na mawawala pag-click at babalik pag-delete/blangko

    private void setupSearchPlaceholder(javax.swing.JTextField field, String placeholder) {
        Color placeholderColor = Color.GRAY;
        Color activeColor = Color.BLACK;

        // Ipakita agad ang placeholder sa simula sa kulay gray
        field.setText(placeholder);
        field.setForeground(placeholderColor);

        // FocusListener: Inaalis ang placeholder pag-click/focus at ibinabalik kung walang laman pag-alis
        field.addFocusListener(new java.awt.event.FocusAdapter() {
            @Override
            public void focusGained(java.awt.event.FocusEvent evt) {
                if (field.getText().equals(placeholder)) {
                    field.setText("");
                    field.setForeground(activeColor);
                }
            }

            @Override
            public void focusLost(java.awt.event.FocusEvent evt) {
                if (field.getText().trim().isEmpty()) {
                    field.setText(placeholder);
                    field.setForeground(placeholderColor);
                }
            }
        });

        // DocumentListener: Binabantayan ang pag-type at pagbura ng text sa loob ng field
        field.getDocument().addDocumentListener(new DocumentListener() {
            // Sabay na sine-check kung kailangang ipakita o itago ang placeholder depende sa focus at laman
            private void checkIfCleared() {
                javax.swing.SwingUtilities.invokeLater(() -> {
                    if (!field.hasFocus() && field.getText().trim().isEmpty()) {
                        field.setText(placeholder);
                        field.setForeground(placeholderColor);
                    } else if (field.hasFocus() && field.getText().equals(placeholder)) {
                        field.setText("");
                        field.setForeground(activeColor);
                    }
                });
            }

            @Override
            public void insertUpdate(DocumentEvent e) {
                // Ginagawang normal/black ang text color kapag may isinisingit na character
                javax.swing.SwingUtilities.invokeLater(() -> {
                    if (!field.getText().equals(placeholder)) {
                        field.setForeground(activeColor);
                    }
                });
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                // Kapag na-delete lahat ng tinype at naging empty, ibabalik ang placeholder
                javax.swing.SwingUtilities.invokeLater(() -> {
                    if (field.getText().isEmpty()) {
                        field.setText(placeholder);
                        field.setForeground(placeholderColor);
                        if (field.hasFocus()) {
                            field.setCaretPosition(0);
                        }
                    }
                });
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                checkIfCleared();
            }
        });

        // KeyListener: Sinisigurong hindi madudugtungan ng character ang placeholder text kapag nag-type
        field.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyTyped(java.awt.event.KeyEvent evt) {
                char c = evt.getKeyChar();
                if (!Character.isISOControl(c) && field.getText().equals(placeholder)) {
                    javax.swing.SwingUtilities.invokeLater(() -> {
                        String current = field.getText();
                        if (current.endsWith(placeholder)) {
                            field.setText(current.substring(0, current.length() - placeholder.length()));
                            field.setForeground(activeColor);
                        }
                    });
                }
            }
        });
    }

    /////////////////
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        pnlColoredRec = new javax.swing.JPanel();
        lblShop = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        lblTotalSales = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jLabel16 = new javax.swing.JLabel();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        jButton7 = new javax.swing.JButton();
        jButton8 = new javax.swing.JButton();
        Time = new javax.swing.JLabel();
        Date = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        salesPreviewPanel = new javax.swing.JPanel();
        fromDateChooser = new com.toedter.calendar.JDateChooser();
        toDateChooser = new com.toedter.calendar.JDateChooser();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 4, true));
        jPanel1.setPreferredSize(new java.awt.Dimension(925, 525));

        pnlColoredRec.setBackground(new java.awt.Color(0, 47, 108));
        pnlColoredRec.setPreferredSize(new java.awt.Dimension(917, 45));

        lblShop.setBackground(new java.awt.Color(95, 167, 208));
        lblShop.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblShop.setForeground(new java.awt.Color(255, 255, 255));
        lblShop.setText("DailyPick Grocery Store");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Sales History");

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Products");
        jLabel1.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("←");
        jLabel3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel3MouseClicked(evt);
            }
        });

        jLabel15.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel15.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Glossy DailyPick Grocery Badge (2).png"))); // NOI18N

        javax.swing.GroupLayout pnlColoredRecLayout = new javax.swing.GroupLayout(pnlColoredRec);
        pnlColoredRec.setLayout(pnlColoredRecLayout);
        pnlColoredRecLayout.setHorizontalGroup(
            pnlColoredRecLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlColoredRecLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(62, 62, 62)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel15)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblShop)
                .addGap(160, 160, 160)
                .addComponent(jLabel1)
                .addGap(81, 81, 81))
        );
        pnlColoredRecLayout.setVerticalGroup(
            pnlColoredRecLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlColoredRecLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlColoredRecLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlColoredRecLayout.createSequentialGroup()
                        .addComponent(jLabel15, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(pnlColoredRecLayout.createSequentialGroup()
                        .addGroup(pnlColoredRecLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel1)
                            .addComponent(lblShop, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(pnlColoredRecLayout.createSequentialGroup()
                        .addGroup(pnlColoredRecLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel4.setText("From:");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel5.setText("To:");

        jTextField1.setBackground(new java.awt.Color(204, 204, 204));
        jTextField1.setText("jTextField1");
        jTextField1.setOpaque(true);

        jLabel7.setBackground(new java.awt.Color(204, 204, 204));
        jLabel7.setText("jLabel7");
        jLabel7.setOpaque(true);

        jLabel8.setBackground(new java.awt.Color(204, 204, 204));
        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel8.setText("jLabel6");
        jLabel8.setOpaque(true);

        jLabel9.setBackground(new java.awt.Color(204, 204, 204));
        jLabel9.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel9.setText("jLabel6");
        jLabel9.setOpaque(true);

        jLabel10.setBackground(new java.awt.Color(204, 204, 204));
        jLabel10.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel10.setText("jLabel6");
        jLabel10.setOpaque(true);

        jLabel11.setBackground(new java.awt.Color(204, 204, 204));
        jLabel11.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel11.setText("jLabel6");
        jLabel11.setOpaque(true);

        jLabel12.setBackground(new java.awt.Color(204, 204, 204));
        jLabel12.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel12.setText("jLabel6");
        jLabel12.setOpaque(true);

        jLabel13.setBackground(new java.awt.Color(204, 204, 204));
        jLabel13.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel13.setText("jLabel6");
        jLabel13.setOpaque(true);

        jLabel14.setBackground(new java.awt.Color(204, 204, 204));
        jLabel14.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel14.setText("jLabel6");
        jLabel14.setOpaque(true);

        lblTotalSales.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        lblTotalSales.setText("Total Sales: ");
        lblTotalSales.setOpaque(true);

        jButton1.setBackground(new java.awt.Color(255, 213, 79));
        jButton1.setText("jButton1");

        jLabel16.setBackground(new java.awt.Color(204, 204, 204));
        jLabel16.setText("jLabel7");
        jLabel16.setOpaque(true);

        jButton2.setBackground(new java.awt.Color(255, 213, 79));
        jButton2.setText("jButton2");

        jButton3.setBackground(new java.awt.Color(255, 213, 79));
        jButton3.setText("jButton3");

        jButton4.setBackground(new java.awt.Color(255, 213, 79));
        jButton4.setText("jButton4");

        jButton5.setBackground(new java.awt.Color(255, 213, 79));
        jButton5.setText("jButton5");

        jButton6.setBackground(new java.awt.Color(255, 213, 79));
        jButton6.setText("jButton6");
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });

        jButton7.setBackground(new java.awt.Color(255, 213, 79));
        jButton7.setText("jButton7");

        jButton8.setBackground(new java.awt.Color(255, 213, 79));
        jButton8.setText("OK");
        jButton8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton8ActionPerformed(evt);
            }
        });

        Time.setForeground(new java.awt.Color(95, 167, 208));
        Time.setText("jLabel6");
        Time.setOpaque(true);

        Date.setForeground(new java.awt.Color(102, 102, 102));
        Date.setText("jLabel6");

        jScrollPane1.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        javax.swing.GroupLayout salesPreviewPanelLayout = new javax.swing.GroupLayout(salesPreviewPanel);
        salesPreviewPanel.setLayout(salesPreviewPanelLayout);
        salesPreviewPanelLayout.setHorizontalGroup(
            salesPreviewPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 389, Short.MAX_VALUE)
        );
        salesPreviewPanelLayout.setVerticalGroup(
            salesPreviewPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 373, Short.MAX_VALUE)
        );

        jScrollPane1.setViewportView(salesPreviewPanel);

        fromDateChooser.setDateFormatString("MM/ dd/ yyyy");

        toDateChooser.setDateFormatString("MM/ dd/ yyyy");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlColoredRec, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jScrollPane1)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(lblTotalSales, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGap(213, 213, 213)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 41, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(fromDateChooser, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(toDateChooser, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(18, 18, 18)
                        .addComponent(jButton8, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(37, 37, 37)))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel14, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel7, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel10, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel11, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel12, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel13, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel9, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel8, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel16, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jButton2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jButton3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jButton4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jButton5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jButton7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jButton6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 429, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(23, 23, 23))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Time, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Date))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(pnlColoredRec, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(fromDateChooser, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5)
                    .addComponent(jLabel4)
                    .addComponent(jButton8)
                    .addComponent(toDateChooser, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(3, 3, 3)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(6, 6, 6)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jButton2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(6, 6, 6)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(6, 6, 6)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(jButton5, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED))
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                                        .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(6, 6, 6)))
                                .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jButton7, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton6, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 50, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(20, 20, 20)
                                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(5, 5, 5)
                                .addComponent(lblTotalSales, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(Time)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(Date)))
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 537, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton8ActionPerformed
        // TODO add your handling code here:
        filterSalesPreview();
        updateTotalSales();
    }//GEN-LAST:event_jButton8ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton6ActionPerformed

    private void jLabel3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel3MouseClicked
        // TODO add your handling code here:
        new ProductCartFrame(true, logInId).setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jLabel3MouseClicked

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(SalesHistoryAndProductList.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(SalesHistoryAndProductList.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(SalesHistoryAndProductList.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(SalesHistoryAndProductList.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new SalesHistoryAndProductList().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Date;
    private javax.swing.JLabel Time;
    private com.toedter.calendar.JDateChooser fromDateChooser;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton7;
    private javax.swing.JButton jButton8;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JLabel lblShop;
    private javax.swing.JLabel lblTotalSales;
    private javax.swing.JPanel pnlColoredRec;
    private javax.swing.JPanel salesPreviewPanel;
    private com.toedter.calendar.JDateChooser toDateChooser;
    // End of variables declaration//GEN-END:variables
}
