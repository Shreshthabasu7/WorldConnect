
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.IOException;


public class Main {

    public static void main(String[] args) {

                              
        JFrame frame = new JFrame("WorldConnect");

        frame.setSize(800, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        MapPanel map = new MapPanel();

        JPanel inputPanel = new JPanel();

        JTextField nameField = new JTextField(10);
        JTextField cityField = new JTextField(10);
        JButton addButton = new JButton("Add Contact");
        JButton settingsButton = new JButton("Availability Settings");

        inputPanel.add(new JLabel("Name:"));
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("City:"));
        inputPanel.add(cityField);

        inputPanel.add(addButton);
        inputPanel.add(settingsButton);

        frame.setLayout(new BorderLayout());
        frame.add(map, BorderLayout.CENTER);
        frame.add(inputPanel, BorderLayout.SOUTH);

        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String name = nameField.getText().trim();
                String city = cityField.getText().trim();

                // check the input before making an API request
                // to avoid unnecessary network calls.

                if (name.isEmpty() || city.isEmpty()) {
                    JOptionPane.showMessageDialog(frame,
                            "Please enter both a name and a city.");
                    return;
                }

                try {
                    Person person = Geocoding.createPerson(name, city);
                    Contact.saveContact(person);
                    map.addPerson(person);

                    nameField.setText("");
                    cityField.setText("");

                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(frame,
                            "Unable to find location. Check the city or internet connection.");
                }
            }
        });

        settingsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String start = JOptionPane.showInputDialog(
                        frame, "Enter start hour (0-23):");

                String end = JOptionPane.showInputDialog(
                        frame, "Enter end hour (1-24):");

                if (start == null || end == null) {
                    return;
                }

                try {
                    int startHour = Integer.parseInt(start);
                    int endHour = Integer.parseInt(end);

                    if (startHour < 0 || endHour > 24 
                            || startHour >= endHour) {
                        JOptionPane.showMessageDialog(frame,
                                "Invalid availability hours.");
                        return;
                    }

                    TimeZoneCalc.setAvailabilityHours(startHour, endHour);
                    map.repaint();

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame,
                            "Please enter valid numbers.");
                }
            }
        });

        try {
            for (Person person : Contact.loadContacts()) {
                map.addPerson(person);
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(frame,
                    "Unable to load saved contacts.");
        }

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);


    }

}