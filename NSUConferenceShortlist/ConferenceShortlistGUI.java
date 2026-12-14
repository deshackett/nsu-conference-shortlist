package Conference;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.Color;

public class ConferenceShortlistGUI extends JFrame implements ActionListener {
    private ConferenceShortlist shortlist = new ConferenceShortlist();
    private File saveFile = new File("conference-shortlist.txt");

    private JTextField nameField = new JTextField();
    private JTextField datesField = new JTextField();
    private JTextField companyField = new JTextField();
    private JTextField personField = new JTextField();
    private JTextField conflictField = new JTextField();
    private JTextField searchField = new JTextField();

    private JButton addButton = new JButton("Add Conference");
    private JButton searchButton = new JButton("Search Company");
    private JButton showAllButton = new JButton("Show All");
    private JButton saveButton = new JButton("Save Shortlist");
    private JButton loadButton = new JButton("Load Shortlist");

    private JLabel statusLabel = new JLabel("Ready to add a conference.");
    private JLabel[] resultLabels =
            new JLabel[ConferenceShortlist.MAX_CONFERENCES];

    public ConferenceShortlistGUI() {
        setTitle("NSU Conference Shortlist");
        setSize(800, 560);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel formPanel = new JPanel(new GridLayout(9, 2, 8, 5));

        formPanel.add(new JLabel("Conference Name"));
        formPanel.add(nameField);

        formPanel.add(new JLabel("Conference Dates"));
        formPanel.add(datesField);

        formPanel.add(new JLabel("Company"));
        formPanel.add(companyField);

        formPanel.add(new JLabel("Person or Role"));
        formPanel.add(personField);

        formPanel.add(new JLabel("School Conflict (Yes or No)"));
        formPanel.add(conflictField);

        formPanel.add(addButton);
        formPanel.add(showAllButton);

        formPanel.add(new JLabel("Company to Search"));
        formPanel.add(searchField);

        formPanel.add(searchButton);
        formPanel.add(statusLabel);

        formPanel.add(saveButton);
        formPanel.add(loadButton);

        addButton.addActionListener(this);
        showAllButton.addActionListener(this);
        searchButton.addActionListener(this);
        saveButton.addActionListener(this);
        loadButton.addActionListener(this);

        JPanel resultsPanel =
                new JPanel(new GridLayout(resultLabels.length + 1, 1));

        JLabel resultsHeading = new JLabel("  Shortlist Results");
        resultsHeading.setOpaque(true);
        resultsHeading.setBackground(new Color(0, 122, 83));
        resultsHeading.setForeground(Color.WHITE);
        resultsPanel.add(resultsHeading);

        for (int i = 0; i < resultLabels.length; i++) {
            resultLabels[i] = new JLabel(" ");
            resultsPanel.add(resultLabels[i]);
        }
        formPanel.setBackground(new Color(225, 239, 229));
        resultsPanel.setBackground(new Color(255, 247, 219));

        statusLabel.setOpaque(true);
        statusLabel.setBackground(new Color(240, 197, 80));
        statusLabel.setForeground(new Color(20, 65, 42));
        
        formPanel.setBackground(Color.WHITE);
        resultsPanel.setBackground(new Color(245, 248, 246));

        addButton.setBackground(new Color(243, 208, 62));
        addButton.setForeground(Color.BLACK);
        addButton.setContentAreaFilled(false);
        addButton.setOpaque(true);

        statusLabel.setForeground(new Color(0, 122, 83));

        setLayout(new GridLayout(2, 1));
        add(formPanel);
        add(resultsPanel);
    }

    public void actionPerformed(ActionEvent event) {
        if (event.getSource() == addButton) {
            addConferenceFromForm();
        } else if (event.getSource() == showAllButton) {
            displayConferences("");
        } else if (event.getSource() == searchButton) {
            String companyToFind = searchField.getText().trim();

            if (companyToFind.equals("")) {
                statusLabel.setText("Enter a company to search.");
            } else {
                displayConferences(companyToFind);
            }
        } else if (event.getSource() == saveButton) {
            saveConferences();
        } else if (event.getSource() == loadButton) {
            loadConferences();
        }
    }

    private void addConferenceFromForm() {
        String name = nameField.getText().trim();
        String dates = datesField.getText().trim();
        String company = companyField.getText().trim();
        String person = personField.getText().trim();
        String conflict = conflictField.getText().trim();

        if (name.equals("") || dates.equals("") || company.equals("")
                || person.equals("") || conflict.equals("")) {
            statusLabel.setText("Please fill in all five fields.");
            return;
        }

        if (conflict.equalsIgnoreCase("Yes")) {
            conflict = "Yes";
        } else if (conflict.equalsIgnoreCase("No")) {
            conflict = "No";
        } else {
            statusLabel.setText("Enter Yes or No for the school conflict.");
            return;
        }

        Conference conference =
                new Conference(name, dates, company, person, conflict);

        if (shortlist.addConference(conference)) {
            nameField.setText("");
            datesField.setText("");
            companyField.setText("");
            personField.setText("");
            conflictField.setText("");

            displayConferences("");
            statusLabel.setText("Added " + name + ".");
        } else {
            statusLabel.setText("The shortlist is full.");
        }
    }

    private void displayConferences(String companyToFind) {
        for (int i = 0; i < resultLabels.length; i++) {
            resultLabels[i].setText(" ");
        }

        int matches = 0;

        for (int i = 0; i < shortlist.getCount(); i++) {
            Conference conference = shortlist.getConference(i);

            if (companyToFind.equals("")
                    || conference.getCompany().equalsIgnoreCase(companyToFind)) {
                resultLabels[matches].setText(
                        conference.getName() + " | "
                        + conference.getDates() + " | "
                        + conference.getCompany() + " | "
                        + conference.getPerson() + " | School conflict: "
                        + conference.getSchoolConflict());
                matches++;
            }
        }

        statusLabel.setText("Conferences shown: " + matches);
    }

    private void saveConferences() {
        try {
            shortlist.saveShortlist(saveFile);
            statusLabel.setText("Shortlist saved.");
        } catch (IOException exception) {
            statusLabel.setText("Could not save the shortlist.");
        }
    }

    private void loadConferences() {
        try {
            shortlist.loadShortlist(saveFile);
            displayConferences("");
            statusLabel.setText("Saved shortlist loaded.");
        } catch (FileNotFoundException exception) {
            statusLabel.setText("Save a shortlist before loading it.");
        } catch (IOException exception) {
            statusLabel.setText(exception.getMessage());
        }
    }

    public static void main(String[] args) {
        ConferenceShortlistGUI window = new ConferenceShortlistGUI();
        window.setVisible(true);
    }
}