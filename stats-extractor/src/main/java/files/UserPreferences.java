package files;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Properties;

public class UserPreferences {
    private String input_path;
    private String output_path;
    private final Path config_path;
    private final String currentUserHome;

    public UserPreferences() {
        this.input_path = null;
        this.output_path = null;
        this.currentUserHome = System.getProperty("user.home");
        this.config_path = Paths.get(currentUserHome,".imdb_stats-extractor", "user_preferences", "user-preferences.properties");
    }

    private void makeConfigHidden() throws IOException {
        /*
        * This method sets the folder containing user preferences as hidden according to requirement 6:
        * 6. Where should the user's preferences file be placed?
        * One option (not the only option) is to place the preferences file in the user's home directory, in a hidden directory (that has the same name as the application).
        * Thus, makes default path hidden according to the running OS.
        * Info from:
        * https://stackoverflow.com/questions/1999437/how-to-make-a-folder-hidden-using-java
        * https://stackoverflow.com/questions/2357758/what-does-system-getpropertyos-name-return-in-latest-windows-oss
         */
        String os = System.getProperty("os.name");
        if (os.toUpperCase().contains("win".toUpperCase())) {
            Files.setAttribute(this.config_path.getParent(), "dos:hidden", true);
        }
    }

    private void createDefaultTree() throws IOException {
        /*
        * This function creates the whole tree if not existing.
        * Gets parent dirs of path and creates them first.
        * Then creates file in parent dirs.
        * Writes default paths according to requirements 7, 10:
        *   7. What is the format of the user's preferences file
        *   A plain key-value text file.
        *   input_file=/path/to/input/file
        *   output_file=/path/to/output/file
        *
        *   10. What would reasonable default values be in our case?
        *   Somewhere in the user's home directory.
        *   Therefore:
        *   default_input = "/imdb_stats-extractor/input/imdb_top_1000.csv";
        *   default_output = "/imdb_stats-extractor/output/imdb_stats.csv";
         */

        Files.createDirectories(this.config_path.getParent());
        Files.createFile(this.config_path);

        // Write default values in user-preferences file.
        try (FileWriter writer = new FileWriter(this.config_path.toFile())){
            Path input = Paths.get(this.currentUserHome, ".imdb_stats-extractor", "input", "imdb_top_1000.csv");
            Path output = Paths.get(this.currentUserHome, ".imdb_stats-extractor", "output", "imdb_stats.csv");

            //Store paths on properties file
            Properties props = new Properties();
            props.setProperty("input_file", input.toString());
            props.setProperty("output_file", output.toString());
            props.store(writer, "User Preferences File");

            // Creates also tree according to input and output files route
            Files.createDirectories(input.getParent());
            Files.createDirectories(output.getParent());
        }

    }

    private void readUserPreferences() throws IOException {
        /*
        * This method reads on path where user preferences is located and sets variables.
        * The variables will remain as class instance variables for an easier access to them from MovieCSVReader
         */

        try (FileReader reader = new FileReader(this.config_path.toFile())) {
            Properties props = new Properties();
            props.load(reader);
            this.input_path = props.getProperty("input_file").trim();
            this.output_path = props.getProperty("output_file").trim();
        }
    }

    public void setInputOutputPaths() throws IOException {
        /*
        * This method acts in accordance to requirement 9:
        * 9. How does the application find the user's preferences file on its first run?
        * The application checks the existence of the user's preferences file.
        * If a preferences file is found, then it is used.
        * If it is not found, then a default file is created with default values.
        * To be used in main method after class instance.
         */

        if (!Files.exists(this.config_path)) {
            this.createDefaultTree();
            this.makeConfigHidden(); // Make new dir hidden
        }
        this.readUserPreferences();
    }

    public String getInput_path() {
        return input_path;
    }

    public String getOutput_path() {
        return output_path;
    }

    public String getConfig_path() {
        return String.valueOf(config_path);
    }
}
