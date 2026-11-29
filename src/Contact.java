import java.io.*;
import java.util.ArrayList;

/**
 * Saves contacts to a local file so the user doesn't
 * have to add everyone again each time the app opens.
 */

public class Contact {
    
    private static final String FILE_NAME = "contacts.txt";

    public static void saveContact(Person person)
        throws IOException {

        PrintWriter writer = new PrintWriter(
                new FileWriter(FILE_NAME, true));

        writer.println(person.getName() + "|"
                + person.getCity() + "|"
                + person.getTimeZone() + "|"
                + person.getLatitude() + "|"
                + person.getLongitude());

        boolean failed = writer.checkError();
        writer.close();

        if (failed) {
            throw new IOException("Unable to save contact");
        }
    }

    public static ArrayList<Person> loadContacts()
        throws IOException {

        ArrayList<Person> people = new ArrayList<>();

        File file = new File(FILE_NAME);

        // The file won't exist when the app is opened
        // for the first time.
        if (!file.exists()) {
            return people;
        }

        BufferedReader reader = new BufferedReader(
                new FileReader(file));

        try {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|", -1);

                if (parts.length == 5) {
                    try {
                        Person person = new Person(
                                parts[0],
                                parts[1],
                                parts[2],
                                Double.parseDouble(parts[3]),
                                Double.parseDouble(parts[4]));

                        java.time.ZoneId.of(person.getTimeZone());
                        people.add(person);

                    } catch (IllegalArgumentException
                            | java.time.DateTimeException e) {
                        // Skip damaged entries so other contacts can load.
                    }
                }
            }
        } finally {
            reader.close();
        }

        return people;
    }

}
