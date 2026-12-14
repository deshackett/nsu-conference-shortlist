package Conference;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class ConferenceShortlist {
    public static final int MAX_CONFERENCES = 8;

    private Conference[] conferences = new Conference[MAX_CONFERENCES];
    private int count = 0;

    public boolean addConference(Conference conference) {
        if (count == conferences.length) {
            return false;
        }

        conferences[count] = conference;
        count++;
        return true;
    }

    public int getCount() {
        return count;
    }

    public Conference getConference(int index) {
        return conferences[index];
    }

    public void saveShortlist(File file) throws IOException {
        PrintWriter output = new PrintWriter(file);

        for (int i = 0; i < count; i++) {
            Conference conference = conferences[i];
            output.println(conference.getName());
            output.println(conference.getDates());
            output.println(conference.getCompany());
            output.println(conference.getPerson());
            output.println(conference.getSchoolConflict());
        }

        output.close();

        if (output.checkError()) {
            throw new IOException("The shortlist could not be saved.");
        }
    }

    public void loadShortlist(File file) throws IOException {
        Conference[] loadedConferences = new Conference[MAX_CONFERENCES];
        int loadedCount = 0;

        Scanner input = new Scanner(file);
        try {
            while (input.hasNextLine()) {
                if (loadedCount == loadedConferences.length) {
                    throw new IOException("The saved list has more than eight entries.");
                }

                String name = readLine(input);
                String dates = readLine(input);
                String company = readLine(input);
                String person = readLine(input);
                String conflict = readLine(input);

                loadedConferences[loadedCount] =
                        new Conference(name, dates, company, person, conflict);
                loadedCount++;
            }

            if (input.ioException() != null) {
                throw new IOException("The shortlist could not be read.");
            }
        } finally {
            input.close();
        }

        conferences = loadedConferences;
        count = loadedCount;
    }

    private String readLine(Scanner input) throws IOException {
        if (!input.hasNextLine()) {
            throw new IOException("The saved file has an incomplete conference.");
        }

        return input.nextLine();
    }
}