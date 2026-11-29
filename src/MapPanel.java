import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.awt.event.*;

/**
 * Uses Java Swing and AWT to display a world map
 * and show where friends and family are located.
 */

public class MapPanel extends JPanel {

    private Image mapImage;
    private ArrayList<Person> people;

    public MapPanel() {
        ImageIcon icon = new ImageIcon("images/WorldMap .png");
        if (icon.getIconWidth() == -1) {
            JOptionPane.showMessageDialog(this,
                    "Unable to load the world map image.");
        }
        mapImage = icon.getImage();
        people = new ArrayList<Person>();
        addMouseListener(new MouseListener() {
            @Override
            public void mouseClicked(MouseEvent e) {
                showPersonDetails(e.getX(), e.getY());
            }

            @Override
            public void mousePressed(MouseEvent e) {
            }

            @Override
            public void mouseReleased(MouseEvent e) {
            }

            @Override
            public void mouseEntered(MouseEvent e) {
            }

            @Override
            public void mouseExited(MouseEvent e) {
            }
        });
    }

    private void showPersonDetails(int mouseX, int mouseY) {

        for (Person person : people) {
            int pinX = getXCoordinate(person.getLongitude());
            int pinY = getYCoordinate(person.getLatitude());

            //tolerance for clicking on the pin, since the pin is small
            if (Math.abs(mouseX - pinX) <= 10
                    && Math.abs(mouseY - pinY) <= 10) {

                String availability;

                if (TimeZoneCalc.isAvailable(person)) {
                    availability = "Good time to call";
                } else {
                    availability = "Not a good time to call";
                }

                JOptionPane.showMessageDialog(this,
                        "Name: " + person.getName()
                        + "\nCity: " + person.getCity()
                        + "\nLocal time: " + TimeZoneCalc.getLocalTime(person)
                        + "\nAvailability: " + availability);

                return;
            }
        }
    }

    

    public void addPerson(Person person) {
        people.add(person);
        repaint();
    }

    // Convert longitude into a pixel position based on the panel width.
    private int getXCoordinate(double longitude) {
        return (int) ((longitude + 180) / 360 * getWidth());
    }

    // Latitude is inverted because the y-axis in Swing increases downwards.
    private int getYCoordinate(double latitude) {
        return (int) ((90 - latitude) / 180 * getHeight());
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        //panels dimensions
        g.drawImage(mapImage, 0, 0, getWidth(), getHeight(), this);

        for (Person person : people) {
            int x = getXCoordinate(person.getLongitude());
            int y = getYCoordinate(person.getLatitude());

            if (TimeZoneCalc.isAvailable(person)) {
                g.setColor(Color.GREEN);
            } else {
                g.setColor(Color.RED);
            }

            // Subtract half the diameter to center the dot
            // on the person's location.
            g.fillOval(x - 5, y - 5, 10, 10);

            g.setColor(Color.BLACK);
            g.drawString(person.getName(), x + 8, y);
        }
    }
}
