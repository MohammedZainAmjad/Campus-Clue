package campusclue;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.filechooser.FileNameExtensionFilter;

import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.nio.file.*;

import java.time.LocalDate;
import java.util.List;
import javax.imageio.ImageIO;

public class CampusClueApp extends JFrame {

    private final List<Item> items;
    private final DataStore store = new DataStore();
    private final MatchEngine matcher = new MatchEngine();

    private File selectedImage = null;

    private final JLabel imagePreview =
        new JLabel("No image selected", SwingConstants.CENTER);

    private final DefaultTableModel model =
        new DefaultTableModel(
            new String[]{
                "ID", "Type", "Item", "Category",
                "Location", "Date", "Status"
            }, 0
        ) {
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };

    private final JTable table = new JTable(model);

    private final JTextField name = new JTextField();
    private final JTextField category = new JTextField();
    private final JTextField description = new JTextField();
    private final JTextField location = new JTextField();
    private final JTextField date =
        new JTextField(LocalDate.now().toString());
    private final JTextField reporter = new JTextField();
    private final JTextField contact = new JTextField();

    private final JComboBox<String> type =
        new JComboBox<>(new String[]{"Lost", "Found"});

    public CampusClueApp() {

        super("Campus Clue - Lost and Found");

        items = store.load();

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);

        build();
        refresh();
    }



private void build() {

    // Main registration form
    JPanel form = new JPanel();
    form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));
    form.setBorder(
        BorderFactory.createTitledBorder("Register an item")
    );

    addFixedField(form, "Report type", type);
    addFixedField(form, "Item name", name);
    addFixedField(form, "Category", category);
    addFixedField(form, "Description / clues", description);
    addFixedField(form, "Location", location);
    addFixedField(form, "Date (YYYY-MM-DD)", date);
    addFixedField(form, "Your name", reporter);
    addFixedField(form, "Contact", contact);

    // Photo preview
    imagePreview.setPreferredSize(new Dimension(240, 160));
    imagePreview.setMinimumSize(new Dimension(240, 160));
    imagePreview.setBorder(
        BorderFactory.createLineBorder(Color.GRAY)
    );

    JButton attachPhoto = new JButton("Attach Photo");
    JButton removePhotoButton = new JButton("Remove Photo");

    JPanel photoButtons = new JPanel();
    photoButtons.add(attachPhoto);
    photoButtons.add(removePhotoButton);

    JPanel photoPanel = new JPanel(new BorderLayout(5, 5));
    photoPanel.setBorder(
        BorderFactory.createTitledBorder("Item Photograph")
    );
    photoPanel.setPreferredSize(new Dimension(270, 220));

    photoPanel.add(imagePreview, BorderLayout.CENTER);
    photoPanel.add(photoButtons, BorderLayout.SOUTH);

    // Combine registration and photograph panels
    JPanel topContent = new JPanel(new BorderLayout(12, 0));
    topContent.add(form, BorderLayout.CENTER);
    topContent.add(photoPanel, BorderLayout.EAST);

    topContent.setBorder(
        BorderFactory.createEmptyBorder(10, 10, 10, 10)
    );

    // Action buttons
    JButton save = new JButton("Add report");
    JButton matches = new JButton("Find possible matches");
    JButton returned = new JButton("Mark selected as returned");
    JButton viewPhoto = new JButton("View selected photo");

    JPanel buttons = new JPanel();
    buttons.add(save);
    buttons.add(matches);
    buttons.add(returned);
    buttons.add(viewPhoto);

    JPanel north = new JPanel(new BorderLayout());
    north.add(topContent, BorderLayout.CENTER);
    north.add(buttons, BorderLayout.SOUTH);

    add(north, BorderLayout.NORTH);
    add(new JScrollPane(table), BorderLayout.CENTER);

    table.setAutoCreateRowSorter(true);

    attachPhoto.addActionListener(e -> choosePhoto());
    removePhotoButton.addActionListener(e -> removePhoto());
    save.addActionListener(e -> addReport());
    matches.addActionListener(e -> showMatches());
    returned.addActionListener(e -> markReturned());
    viewPhoto.addActionListener(e -> viewSelectedPhoto());
}

// Creates a fixed-height form row
private void addFixedField(
        JPanel panel, String label, Component component) {

    JPanel row = new JPanel(new BorderLayout(10, 0));

    JLabel fieldLabel = new JLabel(label);
    fieldLabel.setPreferredSize(new Dimension(145, 28));

    component.setPreferredSize(new Dimension(300, 28));
    component.setMaximumSize(new Dimension(Integer.MAX_VALUE, 28));

    row.add(fieldLabel, BorderLayout.WEST);
    row.add(component, BorderLayout.CENTER);

    row.setPreferredSize(new Dimension(600, 34));
    row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 34));
    row.setAlignmentX(Component.LEFT_ALIGNMENT);

    panel.add(row);
}

    private void addField(
        JPanel panel, String label, Component component
    ) {
        panel.add(new JLabel(label));
        panel.add(component);
    }

    // Select an image
    private void choosePhoto() {

        JFileChooser chooser = new JFileChooser();

        chooser.setDialogTitle("Select Item Photograph");

        chooser.setFileFilter(
            new FileNameExtensionFilter(
                "Image Files (JPG, JPEG, PNG)",
                "jpg", "jpeg", "png"
            )
        );

        int result = chooser.showOpenDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {

            File file = chooser.getSelectedFile();

            try {

                if (ImageIO.read(file) == null) {
                    error("Please select a valid image.");
                    return;
                }

                selectedImage = file;

                displayPreview(file);

            } catch (IOException ex) {

                error("Unable to read image: " + ex.getMessage());
            }
        }
    }

    // Display image preview
    private void displayPreview(File file) {

        ImageIcon original = new ImageIcon(file.getAbsolutePath());

        Image scaled = original.getImage().getScaledInstance(
            180, 120, Image.SCALE_SMOOTH
        );

        imagePreview.setIcon(new ImageIcon(scaled));
        imagePreview.setText("");
    }

    // Remove selected image
    private void removePhoto() {

        selectedImage = null;

        imagePreview.setIcon(null);
        imagePreview.setText("No image selected");
    }

    // Save image inside project folder
    private String saveImage(File source, String itemId)
            throws IOException {

        String fileName = source.getName();

        String extension = fileName.substring(
            fileName.lastIndexOf('.') + 1
        ).toLowerCase();

        if (!extension.equals("jpg")
                && !extension.equals("jpeg")
                && !extension.equals("png")) {

            throw new IOException("Only JPG, JPEG and PNG are allowed.");
        }

        Path directory = Paths.get("data", "images");

        Files.createDirectories(directory);

        String newFileName = itemId + "." + extension;

        Path destination = directory.resolve(newFileName);

        Files.copy(
            source.toPath(),
            destination,
            StandardCopyOption.REPLACE_EXISTING
        );

        return destination.toString();
    }

    // Register report
    private void addReport() {

        try {

            LocalDate d = LocalDate.parse(date.getText().trim());

            Item item = type.getSelectedItem().equals("Lost")
                ? new LostItem(
                    name.getText(), category.getText(),
                    description.getText(), location.getText(),
                    d, reporter.getText(), contact.getText()
                )
                : new FoundItem(
                    name.getText(), category.getText(),
                    description.getText(), location.getText(),
                    d, reporter.getText(), contact.getText()
                );

            // Attach photograph to report
            if (selectedImage != null) {

                String path = saveImage(
                    selectedImage, item.getId()
                );

                item.setImagePath(path);
            }

            items.add(item);

            saveData();
            refresh();

            JOptionPane.showMessageDialog(
                this,
                "Report saved successfully!\nReference ID: "
                    + item.getId()
            );

            // Clear form
            name.setText("");
            category.setText("");
            description.setText("");
            location.setText("");
            reporter.setText("");
            contact.setText("");
            date.setText(LocalDate.now().toString());

            removePhoto();

        } catch (java.time.format.DateTimeParseException ex) {

            error("Use date format YYYY-MM-DD.");

        } catch (IllegalArgumentException ex) {

            error(ex.getMessage());

        } catch (IOException ex) {

            error("Image could not be saved: " + ex.getMessage());
        }
    }

    // Existing matching functionality
    private void showMatches() {

        List<MatchResult> found = matcher.findMatches(items);

        if (found.isEmpty()) {

            JOptionPane.showMessageDialog(
                this, "No possible matches yet."
            );

            return;
        }

        StringBuilder s = new StringBuilder();

        for (MatchResult m : found) {

            s.append("Score: ").append(m.getScore()).append("%\n");

            s.append("Lost: ")
                .append(m.getLost().getName())
                .append(" [").append(m.getLost().getId()).append("]\n");

            s.append("Found: ")
                .append(m.getFound().getName())
                .append(" [").append(m.getFound().getId()).append("]\n");

            s.append("Why: ")
                .append(m.getReason()).append("\n\n");
        }

        JTextArea area = new JTextArea(s.toString(), 15, 55);

        area.setEditable(false);

        JOptionPane.showMessageDialog(
            this,
            new JScrollPane(area),
            "Possible matches - verify manually",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    // View photograph of selected report
    private void viewSelectedPhoto() {

        int row = table.getSelectedRow();

        if (row < 0) {
            error("Select a report first.");
            return;
        }

        String id = (String) model.getValueAt(
            table.convertRowIndexToModel(row), 0
        );

        for (Item item : items) {

            if (item.getId().equals(id)) {

                String path = item.getImagePath();

                if (path == null || path.isEmpty()) {
                    error("No photograph attached to this report.");
                    return;
                }

                File file = new File(path);

                if (!file.exists()) {
                    error("Photograph file not found.");
                    return;
                }

                ImageIcon original = new ImageIcon(path);

                Image scaled = original.getImage().getScaledInstance(
                    450, 350, Image.SCALE_SMOOTH
                );

                JLabel image = new JLabel(new ImageIcon(scaled));

                JOptionPane.showMessageDialog(
                    this,
                    image,
                    "Item Photograph - " + item.getName(),
                    JOptionPane.PLAIN_MESSAGE
                );

                return;
            }
        }
    }

    // Mark returned
    private void markReturned() {

        int row = table.getSelectedRow();

        if (row < 0) {
            error("Select a report first.");
            return;
        }

        String id = (String) model.getValueAt(
            table.convertRowIndexToModel(row), 0
        );

        for (Item i : items) {

            if (i.getId().equals(id)) {

                i.setStatus(ItemStatus.RETURNED);

                saveData();
                refresh();

                return;
            }
        }
    }

    // Refresh table
    private void refresh() {

        model.setRowCount(0);

        for (Item i : items) {

            model.addRow(new Object[]{
                i.getId(),
                i.getType(),
                i.getName(),
                i.getCategory(),
                i.getLocation(),
                i.getDate(),
                i.getStatus()
            });
        }
    }

    private void saveData() {

        try {

            store.save(items);

        } catch (IOException e) {

            error("Could not save: " + e.getMessage());
        }
    }

    private void error(String s) {

        JOptionPane.showMessageDialog(
            this,
            s,
            "Campus Clue",
            JOptionPane.ERROR_MESSAGE
        );
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            try {

                UIManager.setLookAndFeel(
                    UIManager.getSystemLookAndFeelClassName()
                );

            } catch (Exception ignored) {}

            new CampusClueApp().setVisible(true);
        });
    }
}