//Muhammad Ahmad 30239993 TUT02, Zonaira Omar 30215560 TUT14, Muhammad Zohaib Talat 30257908 TUT02
//Date: 28-March-2025
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;
import java.util.Map;
import java.util.List;
import java.util.HashMap;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.InputStream;

/**
 * JUnit test cases for the cricket team management system.
 * These tests ensure that all major functionalities of the system
 * work correctly, including team and player management, statistics updates,
 * and menu-based outputs.
 *
 * @author Muhammad Ahmad, Muhammad Zohaib Talat, Zonaira Omar
 * @version 1.0
 *   8@email ahmad.ahmad1@ucalgary.ca, muhammadzohaib.talat@ucalgary.ca, zonaira.omar@ucalgary.ca
 */

public class JUnitTests {
    private Data data;
    /**
     * Resets all data before each test case.
     * Ensures that tests run in isolation without interference
     * from previously stored data.
     *
     * @author Zonaira Omar
     * @version 1.0
     * @email zonaira.omar@ucalgary.ca
     */
    @BeforeEach
    public void setUp() {
        data = new Data();
        data.clearAll(); // Resets all stored team and player data before each test case
    }

    /**
     * Utility method to get console output for methods that require user input.
     * This is particularly useful for testing interactive methods in `Main.java`.
     *
     * @param input The simulated user input as a string.
     * @param expectedOutput The expected console output to verify.
     * @param methodToTest The method to be executed and tested.
     *
     * @author Zonaira Omar
     * @version 1.0
     * @email zonaira.omar@ucalgary.ca
     */
    private void assertConsoleOutputForMainFunctions(String input, String expectedOutput, Runnable methodToTest) {
        // Redirect System.in to simulate user input
        ByteArrayInputStream inputStream = new ByteArrayInputStream(input.getBytes());
        System.setIn(inputStream);

        // Capture System.out output
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outputStream));

        try {
            // Run the method that requires user input
            methodToTest.run();

            // Retrieve and validate console output
            String consoleOutput = outputStream.toString();
            assertTrue(consoleOutput.contains(expectedOutput),
                    "Expected output to contain: " + expectedOutput + "\nActual output: " + consoleOutput);
        } finally {
            // Restore System.out and System.in to prevent side effects
            System.setOut(originalOut);
            System.setIn(System.in);
        }
    }

    /**
     * Helper method to capture and get console output for functions.
     * This is particularly useful for testing non-interactive methods in `Data.java`
     * that produce console output, such as display methods.
     *
     * @param methodToTest The method to be executed and tested.
     * @param expectedOutput The expected console output to verify.
     *
     * @author Zonaira Omar
     * @version 1.0
     * @email zonaira.omar@ucalgary.ca
     */
    private void assertConsoleOutput(Runnable methodToTest, String expectedOutput) {
        // Capture System.out output
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outputStream));

        try {
            // Run the method that produces console output
            methodToTest.run();
            String consoleOutput = outputStream.toString().trim();  // Trim excess whitespace

            // Normalize all whitespace (trailing spaces, multiple spaces, newlines)
            consoleOutput = consoleOutput.replaceAll("\\s+", " ").trim();
            expectedOutput = expectedOutput.replaceAll("\\s+", " ").trim();

            // Validate that actual output contains expected output
            assertTrue(consoleOutput.contains(expectedOutput),
                    "Expected output to contain:\n'" + expectedOutput + "'\nActual output:\n'" + consoleOutput + "'");
        } finally {
            // Restore System.out to prevent side effects
            System.setOut(originalOut);
        }
    }

// Test 1: Testing both functions in Main.java with valid and invalid inputs to see expected responses & ensuring they accept valid input and return expected output and testing main with a custom file parameter
    /**
     * Tests the main method (`Main.main()`) with both valid and invalid inputs.
     *
     * @author Zonaira Omar
     * @version 1.0
     * @email zonaira.omar@ucalgary.ca
     */
    @Test
    public void testMainMethod() {
        // Simulate valid input to immediately exit
        String inputToExit = "10\n";  // 10 = Exit

        assertConsoleOutputForMainFunctions(inputToExit,
                "Exiting... Thank you for using Cricket Score Tracker!", () -> {
                    Main.main(new String[]{});
                });

        // Simulate invalid input followed by exit
        String invalidThenExit = "25\n10\n";  // Invalid, then exit

        assertConsoleOutputForMainFunctions(invalidThenExit,
                "Invalid choice. Please try again.", () -> {
                    Main.main(new String[]{});
                });
    }

    /**
     * Tests that the Main.main method correctly loads data from a CSV
     * when passed as a startup argument and exits safely.
     *
     * @author Muhammad Ahmad
     * @version 1.0
     * @email ahmad.ahmad1@ucalgary.ca
     */
    @Test
    void testMain_withCSVStartupArg_loadsDataSuccessfully() throws IOException {
        // Prepare valid CSV content
        String csvContent = """
            TeamName,MatchesWon,PlayerName,Role,Jersey,Matches,Runs,Wickets,Catches
            India,10,Rohit Sharma,Batsman,45,200,9000,0,45
            """;

        // Write CSV to a temp file
        Path tempCSV = Files.createTempFile("startup_test", ".csv");
        Files.writeString(tempCSV, csvContent);

        // Simulate enough user input to cover menu and exit
        String simulatedInput = "8\n";  // Simulates: Exit menu

        // Prepare input/output stream redirection
        InputStream originalIn = System.in;
        PrintStream originalOut = System.out;

        ByteArrayInputStream inputStream = new ByteArrayInputStream(simulatedInput.getBytes());
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

        System.setIn(inputStream);
        System.setOut(new PrintStream(outputStream));

        // Run the Main method with the startup argument
        try {
            Main.main(new String[]{tempCSV.toString()});
        } catch (Exception e) {
            // Safe exit if input runs out, prevent crashing
        } finally {
            System.setIn(originalIn);
            System.setOut(originalOut);
        }

        // Validate console output
        String console = outputStream.toString();
        assertTrue(console.contains("Loading data from startup file"), "Startup file message not found.");
        assertTrue(console.contains("Data loaded from"), "Load confirmation not found.");
    }

    /**
     * Tests the `outputMenu` method with both valid and invalid inputs.
     *
     * @author Zonaira Omar
     * @version 1.0
     * @email zonaira.omar@ucalgary.ca
     */
    @Test
    public void testOutputMenuMethod() {
        // Simulate valid input: choosing "10" to return to the main menu
        String validInput = "10\n";
        String invalidInput = "25\n10\n"; // Invalid choice first, then return

        // Run the test for valid input
        assertConsoleOutputForMainFunctions(validInput, "Returning to Main Menu", () -> {
            Main.outputMenu(new Scanner(System.in), data);
        });

        // Run the test for invalid input
        assertConsoleOutputForMainFunctions(invalidInput, "Invalid choice. Please try again.", () -> {
            Main.outputMenu(new Scanner(System.in), data);
        });
    }

    //Test 2: Testing `formatPlayerKey()` for a valid input.
        /**
         * This test is necessary because `formatPlayerKey()` is private,
         * and cannot be accessed directly. Instead, we use the public getter
         * `getFormattedPlayerKey()` for controlled access.
         *
         * @author Zonaira Omar
         * @version 1.0
         * @email zonaira.omar@ucalgary.ca
         */
        @Test
        public void testFormatPlayerKey() {
            // Given: Valid player name and team name
            String playerName = "Virat Kohli";
            String teamName = "India";
            String expectedKey = "Virat Kohli|India";

            // When: Calling the formatPlayerKey method via the public getter
            String actualKey = Data.getFormattedPlayerKey(playerName, teamName);

            // Then: Verify that the formatted key matches the expected output
            assertEquals(expectedKey, actualKey, "The formatted player key should be in the format 'PlayerName|TeamName'.");
        }

    //Test 3: Testing `addTeam()` for both valid and invalid cases.
        /**
         * Tests the successful addition of a team.
         *
         * @author Zonaira Omar
         * @version 1.0
         * @email zonaira.omar@ucalgary.ca
         */
        @Test
        public void testAddTeamSuccess() {
            // Given: A new team "India"
            Data.addTeam("India", 10);

            // When: Retrieving the list of teams
            List<String> teams = Data.getTeams();

            // Then: Verify that "India" is in the list
            assertTrue(teams.contains("India"), "The team 'India' should be added successfully.");
        }

        /**
         * Tests that attempting to add a duplicate team does not modify the team list.
         *
         * @author Zonaira Omar
         * @version 1.0
         * @email zonaira.omar@ucalgary.ca
         */
        @Test
        public void testAddTeamAlreadyExists() {
            // Given: Adding the team "India" initially
            Data.addTeam("India", 10);

            // When: Checking the initial team count
            int sizeBefore = Data.getTeams().size();

            // Attempting to add the same team again
            Data.addTeam("India", 10);

            // Then: Verify that the number of teams remains unchanged
            int sizeAfter = Data.getTeams().size();
            assertEquals(sizeBefore, sizeAfter, "Duplicate team should not be added to the list.");
        }

    //Test 4: Testing `updateTeamWins()` for both valid and invalid cases.
        /**
         * Tests that `updateTeamWins()` correctly updates the win count for a valid team.
         *
         * @author Zonaira Omar
         * @version 1.0
         * @email zonaira.omar@ucalgary.ca
         */
        @Test
        public void testUpdateTeamWins_ValidTeam() {
            // Given: India exists with 10 wins
            Data.addTeam("India", 10);
            int newWins = 15;

            // When: Updating the wins count
            Data.updateTeamWins("India", newWins);

            // Then: The wins should be updated correctly
            assertEquals(newWins, Data.getTeamWins().get("India"),
                    "The number of wins should be updated to " + newWins);
        }

        /**
         * Tests that `updateTeamWins()` handles the case where the team does not exist.
         *
         * @author Zonaira Omar
         * @version 1.0
         * @email zonaira.omar@ucalgary.ca
         */
        @Test
        public void testUpdateTeamWins_InvalidTeam() {
            // Given: "Australia" does not exist
            Data.addTeam("India", 10);
            String nonExistentTeam = "Australia";

            // When: Attempting to update a team that does not exist
            String expectedMessage = "Team does not exist!";
            assertConsoleOutput(() -> Data.updateTeamWins(nonExistentTeam, 20), expectedMessage);

            // Then: Verify that "Australia" was not added to the team wins map
            assertFalse(Data.getTeamWins().containsKey(nonExistentTeam),
                    "Team should not exist in the system.");
        }

    //Test 5: Testing `removeTeam()` for both valid and invalid cases.
        /**
         * Tests that `removeTeam()` correctly removes an existing team and its players.
         *
         * @author Zonaira Omar
         * @version 1.0
         * @email zonaira.omar@ucalgary.ca
         */
        @Test
        public void testRemoveTeam_ValidTeam() {
            // Given: "Pakistan" exists in the system
            Data.addTeam("Pakistan", 5);
            Data.addPlayer("Babar Azam", "Pakistan", "Batsman", 56, 230, 10500, 8, 6);
            assertTrue(Data.getTeamWins().containsKey("Pakistan"), "Team should exist before removal.");

            // When: Removing the team
            Data.removeTeam("Pakistan");

            // Then: The team should be completely removed from all relevant data structures
            assertFalse(Data.getTeamWins().containsKey("Pakistan"), "Team should not exist after removal.");
            assertFalse(Data.getTeamPlayers().containsKey("Pakistan"), "Team players should also be removed.");
            assertFalse(Data.getTeams().contains("Pakistan"), "Team should not be present in the team list after removal.");
        }

        /**
         * Tests that `removeTeam()` correctly handles the case where the team does not exist.
         *
         * @author Zonaira Omar
         * @version 1.0
         * @email zonaira.omar@ucalgary.ca
         */
        @Test
        public void testRemoveTeam_InvalidTeam() {
            // Given: "Pakistan" exists, but "Australia" does not
            Data.addTeam("Pakistan", 5);
            String nonExistentTeam = "Australia";

            // When: Attempting to remove a non-existent team
            String expectedMessage = "Team " + nonExistentTeam + " does not exist!";
            assertConsoleOutput(() -> Data.removeTeam(nonExistentTeam), expectedMessage);

            // Then: Verify that "Australia" was not mistakenly added or modified
            assertFalse(Data.getTeamWins().containsKey(nonExistentTeam), "Non-existent team should not be in the system.");
        }

    //Test 6: Testing `addPlayer()` for both valid and invalid cases.
        /**
         * Tests that `addPlayer()` correctly adds a player with all details properly recorded.
         *
         * @author Zonaira Omar
         * @version 1.0
         * @email zonaira.omar@ucalgary.ca
         */
        @Test
        public void testAddPlayer_ValidPlayer() {
            // Given: A valid team and player details
            Data.addTeam("India", 10);
            String playerName = "Virat Kohli";
            String teamName = "India";
            String role = "Batsman";
            int jersey = 18;
            int matches = 254;
            int runs = 12000;
            int wickets = 10;
            int catches = 5;

            // When: Adding the player
            Data.addPlayer(playerName, teamName, role, jersey, matches, runs, wickets, catches);

            // Then: Verify that the player exists in the correct team
            String playerKey = Data.getFormattedPlayerKey(playerName, teamName);
            assertTrue(Data.getTeamPlayers().get(teamName).contains(playerKey), "Player should be added to the team.");

            // Verify all player details are correct
            Map<String, Integer> playerStats = Data.getPlayerStats().get(playerKey);
            assertNotNull(playerStats, "Player stats should not be null.");
            assertEquals(jersey, playerStats.get(Data.getStatJersey()), "Jersey number should match.");
            assertEquals(matches, playerStats.get(Data.getStatMatches()), "Matches played should match.");
            assertEquals(runs, playerStats.get(Data.getStatRuns()), "Runs scored should match.");
            assertEquals(wickets, playerStats.get(Data.getStatWickets()), "Wickets should match.");
            assertEquals(catches, playerStats.get(Data.getStatCatches()), "Catches should match.");
        }

        /**
         * Tests that `addPlayer()` prevents adding a duplicate player in the same team.
         *
         * @author Zonaira Omar
         * @version 1.0
         * @email zonaira.omar@ucalgary.ca
         */
        @Test
        public void testAddPlayer_DuplicatePlayer() {
            // Given: A valid team and player details
            Data.addTeam("India", 10);
            String playerName = "Virat Kohli";
            String teamName = "India";
            String role = "Batsman";

            // Adding the player once
            Data.addPlayer(playerName, teamName, role, 18, 254, 12000, 10, 5);

            // When: Attempting to add the same player again with different stats
            String expectedMessage = "Player already exists in team " + teamName + "!";
            assertConsoleOutput(() -> Data.addPlayer(playerName, teamName, role, 18, 255, 12100, 11, 6), expectedMessage);
        }

    //Test 7: Testing `displayPlayerStat()` for various scenarios.
        /**
         * Tests that `displayPlayerStat()` correctly displays stats for a valid player.
         *
         * @author Zonaira Omar
         * @version 1.0
         * @email zonaira.omar@ucalgary.ca
         */
        @Test
        public void testDisplayPlayerStat_ValidPlayer() {
            // Given: A team and a player with known stats
            Data.addTeam("India", 10);
            String playerName = "Virat Kohli";
            String teamName = "India";
            int runs = 12000;

            // Add player with predefined statistics
            Data.addPlayer(playerName, teamName, "Batsman", 18, 254, runs, 10, 5);

            // When: Retrieving the player's runs stat
            String expectedOutput = "Player " + playerName + " in " + teamName + " has " + runs + " Runs Scored.";
            assertConsoleOutput(() -> Data.displayPlayerStat(playerName, teamName, Data.getStatRuns()), expectedOutput);
        }

        /**
         * Tests that `displayPlayerStat()` correctly handles a non-existent player.
         *
         * @author Zonaira Omar
         * @version 1.0
         * @email zonaira.omar@ucalgary.ca
         */
        @Test
        public void testDisplayPlayerStat_InvalidPlayer() {
            // Given: A team exists but the player does not
            Data.addTeam("India", 10);
            String playerName = "MS Dhoni";
            String teamName = "India";

            // When: Attempting to retrieve stats for a non-existent player
            String expectedMessage = "Player " + playerName + " does not exist in " + teamName + "!";
            assertConsoleOutput(() -> Data.displayPlayerStat(playerName, teamName, Data.getStatRuns()), expectedMessage);
        }

        /**
         * Tests that `displayPlayerStat()` correctly differentiates between players with the same name in different teams.
         *
         * @author Zonaira Omar
         * @version 1.0
         * @email zonaira.omar@ucalgary.ca
         */
        @Test
        public void testDisplayPlayerStat_SameNameDifferentTeams() {
            // Given: Two teams with the same player name
            Data.addTeam("India", 10);
            Data.addTeam("Pakistan", 8);
            String playerName = "Babar Azam";
            String teamIndia = "India";
            String teamPakistan = "Pakistan";

            // Add player to both teams with different stats
            Data.addPlayer(playerName, teamIndia, "Batsman", 56, 200, 9000, 5, 3);
            Data.addPlayer(playerName, teamPakistan, "Batsman", 56, 230, 10500, 8, 6);

            // When: Retrieving player stats from each team
            String expectedOutputIndia = "Player " + playerName + " in " + teamIndia + " has 9000 Runs Scored.";
            assertConsoleOutput(() -> Data.displayPlayerStat(playerName, teamIndia, Data.getStatRuns()), expectedOutputIndia);

            String expectedOutputPakistan = "Player " + playerName + " in " + teamPakistan + " has 10500 Runs Scored.";
            assertConsoleOutput(() -> Data.displayPlayerStat(playerName, teamPakistan, Data.getStatRuns()), expectedOutputPakistan);
        }

    //Test 8: Testing `updatePlayerStats()` for various scenarios.
        /**
         * Tests that `updatePlayerStats()` correctly updates the stats for an existing player.
         *
         * @author Zonaira Omar
         * @version 1.0
         * @email zonaira.omar@ucalgary.ca
         */
        @Test
        public void testUpdatePlayerStats_ValidPlayer() {
            // Given: A team and a player with known stats
            Data.addTeam("India", 10);
            String playerName = "Virat Kohli";
            String teamName = "India";

            // Add player with predefined statistics
            Data.addPlayer(playerName, teamName, "Batsman", 18, 254, 12000, 10, 5);

            // When: Simulating user input to update stats (adding 500 runs)
            String input = "Virat Kohli\nIndia\n500\n0\n0\n";
            simulateUserInput(input, () -> Data.updatePlayerStats(new Scanner(System.in)));

            // Then: Verify that only the runs have been updated correctly
            String playerKey = Data.getFormattedPlayerKey(playerName, teamName);
            Map<String, Integer> stats = Data.getPlayerStats().get(playerKey);

            assertNotNull(stats, "Stats should not be null.");
            assertEquals(12500, stats.get(Data.getStatRuns()), "Runs should be updated correctly.");
        }

        /**
         * Tests that `updatePlayerStats()` correctly handles an invalid player.
         *
         * @author Zonaira Omar
         * @version 1.0
         * @email zonaira.omar@ucalgary.ca
         */
        @Test
        public void testUpdatePlayerStats_InvalidPlayer() {
            // Given: A team exists but the player does not
            Data.addTeam("India", 10);
            String playerName = "MS Dhoni";
            String teamName = "India";

            // When: Attempting to update stats for a non-existent player
            String input = "MS Dhoni\nIndia\n500\n0\n0\n";
            String expectedMessage = "Player not found in " + teamName + "!";

            assertConsoleOutput(() -> Data.updatePlayerStats(new Scanner(new ByteArrayInputStream(input.getBytes()))), expectedMessage);
        }

        /**
         * Tests that `updatePlayerStats()` correctly differentiates between players with the same name in different teams.
         *
         * @author Zonaira Omar
         * @version 1.0
         * @email zonaira.omar@ucalgary.ca
         */
        @Test
        public void testUpdatePlayerStats_SameNameDifferentTeams() {
            // Given: Two teams with the same player name
            Data.addTeam("India", 10);
            Data.addTeam("Pakistan", 8);
            String playerName = "Babar Azam";
            String teamIndia = "India";
            String teamPakistan = "Pakistan";

            // Add player to both teams with different stats
            Data.addPlayer(playerName, teamIndia, "Batsman", 56, 200, 9000, 5, 3);
            Data.addPlayer(playerName, teamPakistan, "Batsman", 56, 230, 10500, 8, 6);

            // When: Simulating input to update runs for "Babar Azam" in Pakistan (add 700)
            String input = "Babar Azam\nPakistan\n700\n0\n0\n";
            simulateUserInput(input, () -> Data.updatePlayerStats(new Scanner(System.in)));

            // Then: Verify only Pakistan's Babar Azam has updated runs
            String playerKeyIndia = Data.getFormattedPlayerKey(playerName, teamIndia);
            String playerKeyPakistan = Data.getFormattedPlayerKey(playerName, teamPakistan);
            Map<String, Integer> statsIndia = Data.getPlayerStats().get(playerKeyIndia);
            Map<String, Integer> statsPakistan = Data.getPlayerStats().get(playerKeyPakistan);

            assertNotNull(statsIndia, "India's Babar Azam stats should not be null.");
            assertNotNull(statsPakistan, "Pakistan's Babar Azam stats should not be null.");

            assertEquals(9000, statsIndia.get(Data.getStatRuns()), "India's Babar Azam runs should remain unchanged.");
            assertEquals(11200, statsPakistan.get(Data.getStatRuns()), "Pakistan's Babar Azam runs should be updated correctly.");
        }

    //Test 9: Testing `deletePlayer()` for various scenarios.
        /**
         * Tests that `deletePlayer()` correctly removes a player from the system.
         *
         * @author Zonaira Omar
         * @version 1.0
         * @email zonaira.omar@ucalgary.ca
         */
        @Test
        public void testDeletePlayer_ValidPlayer() {
            // Given: A team and a player exist
            Data.addTeam("India", 10);
            String playerName = "Virat Kohli";
            String teamName = "India";

            // Add player with predefined statistics
            Data.addPlayer(playerName, teamName, "Batsman", 18, 254, 12000, 10, 5);

            // Ensure player exists before deletion
            String playerKey = Data.getFormattedPlayerKey(playerName, teamName);
            assertTrue(Data.getPlayerStats().containsKey(playerKey), "Player should exist before deletion.");

            // When: Deleting the player
            Data.deletePlayer(playerName, teamName);

            // Then: Verify that the player is fully removed from the system
            assertFalse(Data.getPlayerStats().containsKey(playerKey), "Player should not exist after deletion.");
            assertFalse(Data.getTeamPlayers().get(teamName).contains(playerKey), "Player should be removed from the team.");
        }

        /**
         * Tests that `deletePlayer()` correctly handles an attempt to remove a non-existent player.
         *
         * @author Zonaira Omar
         * @version 1.0
         * @email zonaira.omar@ucalgary.ca
         */
        @Test
        public void testDeletePlayer_InvalidPlayer() {
            // Given: A team exists but no players are added
            Data.addTeam("India", 10);
            String playerName = "MS Dhoni";
            String teamName = "India";

            // When: Attempting to delete a non-existent player
            String expectedMessage = "Player " + playerName + " does not exist in " + teamName + "!";
            assertConsoleOutput(() -> Data.deletePlayer(playerName, teamName), expectedMessage);
        }

        /**
         * Tests that `deletePlayer()` correctly differentiates between players with the same name in different teams.
         *
         * @author Zonaira Omar
         * @version 1.0
         * @email zonaira.omar@ucalgary.ca
         */
        @Test
        public void testDeletePlayer_SameNameDifferentTeams() {
            // Given: Two teams with the same player name
            Data.addTeam("India", 10);
            Data.addTeam("Pakistan", 8);
            String playerName = "Babar Azam";
            String teamIndia = "India";
            String teamPakistan = "Pakistan";

            // Add player to both teams with different stats
            Data.addPlayer(playerName, teamIndia, "Batsman", 56, 200, 9000, 5, 3);
            Data.addPlayer(playerName, teamPakistan, "Batsman", 56, 230, 10500, 8, 6);

            // Ensure both players exist before deletion
            String playerKeyIndia = Data.getFormattedPlayerKey(playerName, teamIndia);
            String playerKeyPakistan = Data.getFormattedPlayerKey(playerName, teamPakistan);
            assertTrue(Data.getPlayerStats().containsKey(playerKeyIndia), "India's Babar Azam should exist before deletion.");
            assertTrue(Data.getPlayerStats().containsKey(playerKeyPakistan), "Pakistan's Babar Azam should exist before deletion.");

            // When: Deleting Babar Azam from Pakistan
            Data.deletePlayer(playerName, teamPakistan);

            // Then: Only Pakistan's Babar Azam should be removed
            assertFalse(Data.getPlayerStats().containsKey(playerKeyPakistan), "Pakistan's Babar Azam should be deleted.");
            assertTrue(Data.getPlayerStats().containsKey(playerKeyIndia), "India's Babar Azam should remain.");

            // Verify the player is removed from teamPlayers list
            assertFalse(Data.getTeamPlayers().get(teamPakistan).contains(playerKeyPakistan), "Pakistan's Babar Azam should be removed from the team.");
            assertTrue(Data.getTeamPlayers().get(teamIndia).contains(playerKeyIndia), "India's Babar Azam should still be in the team.");
        }

    //Test 10: Testing `displayTopPlayers()` for various scenarios.
        /**
         * Tests that `displayTopPlayers()` correctly includes all-rounders in the batsmen ranking.
         *
         * @author Muhammad Ahmad
         * @version 1.0
         * @email ahmad.ahmad1@ucalgary.ca
         */
        @Test
        public void testDisplayTopPlayers_BatsmenWithAllRounder() {
            // Given: 3 batsmen and 1 all-rounder with the highest runs
            Data.addTeam("India", 10);
            Data.addPlayer("Virat Kohli", "India", "Batsman", 18, 250, 12000, 2, 5);
            Data.addPlayer("Rohit Sharma", "India", "Batsman", 45, 230, 11000, 1, 3);
            Data.addPlayer("Steve Smith", "India", "Batsman", 49, 220, 10500, 0, 4);
            Data.addPlayer("Ben Stokes", "India", "All-Rounder", 55, 270, 15000, 50, 8); // Should be at the top due to highest runs

            // When: Retrieving the top batsmen
            String expectedOutput = "1. Ben Stokes|India - 15000 Runs Scored\n2. Virat Kohli|India - 12000 Runs Scored\n3. Rohit Sharma|India - 11000 Runs Scored";
            assertConsoleOutput(() -> Data.displayTopPlayers("Runs Scored"), expectedOutput);
        }

        /**
         * Tests that `displayTopPlayers()` correctly includes all-rounders in the bowlers ranking.
         *
         * @author Muhammad Ahmad
         * @version 1.0
         * @email ahmad.ahmad1@ucalgary.ca
         */
        @Test
        public void testDisplayTopPlayers_BowlersWithAllRounder() {
            // Given: 3 bowlers and 1 all-rounder with the highest wickets
            Data.addTeam("Pakistan", 8);
            Data.addPlayer("Shaheen Afridi", "Pakistan", "Bowler", 10, 180, 500, 200, 10);
            Data.addPlayer("Jasprit Bumrah", "Pakistan", "Bowler", 93, 190, 600, 180, 7);
            Data.addPlayer("Pat Cummins", "Pakistan", "Bowler", 30, 175, 400, 170, 9);
            Data.addPlayer("Shakib Al Hasan", "Pakistan", "All-Rounder", 75, 250, 4000, 300, 15); // Should be at the top due to highest wickets

            // When: Retrieving the top bowlers
            String expectedOutput = "1. Shakib Al Hasan|Pakistan - 300 Wickets\n2. Shaheen Afridi|Pakistan - 200 Wickets\n3. Jasprit Bumrah|Pakistan - 180 Wickets";
            assertConsoleOutput(() -> Data.displayTopPlayers("Wickets"), expectedOutput);
        }

        /**
         * Tests that `displayTopPlayers()` correctly excludes bowlers from the batsmen ranking.
         *
         * @author Muhammad Ahmad
         * @version 1.0
         * @email ahmad.ahmad1@ucalgary.ca
         */
        @Test
        public void testDisplayTopPlayers_BatsmenExcludesBowlers() {
            // Given: A bowler with artificially high runs (should NOT appear in batsmen list)
            Data.addTeam("Australia", 5);
            Data.addPlayer("David Warner", "Australia", "Batsman", 31, 180, 9000, 0, 2);
            Data.addPlayer("Marnus Labuschagne", "Australia", "Batsman", 33, 150, 8500, 0, 3);
            Data.addPlayer("Mitchell Starc", "Australia", "Bowler", 56, 170, 12000, 250, 6); // Should NOT appear in batsmen list

            // When: Retrieving the top batsmen
            String expectedOutput = "1. David Warner|Australia - 9000 Runs Scored\n2. Marnus Labuschagne|Australia - 8500 Runs Scored";
            assertConsoleOutput(() -> Data.displayTopPlayers("Runs Scored"), expectedOutput);
        }

        /**
         * Tests that `displayTopPlayers()` correctly excludes batsmen from the bowlers ranking.
         *
         * @author Muhammad Ahmad
         * @version 1.0
         * @email ahmad.ahmad1@ucalgary.ca
         */
        @Test
        public void testDisplayTopPlayers_BowlersExcludesBatsmen() {
            // Given: A batsman with artificially high wickets (should NOT appear in bowlers list)
            Data.addTeam("England", 6);
            Data.addPlayer("James Anderson", "England", "Bowler", 23, 210, 500, 180, 9);
            Data.addPlayer("Jofra Archer", "England", "Bowler", 32, 190, 700, 160, 7);
            Data.addPlayer("Joe Root", "England", "Batsman", 66, 240, 11000, 180, 12); // Should NOT appear in bowlers list

            // When: Retrieving the top bowlers
            String expectedOutput = "1. James Anderson|England - 180 Wickets\n2. Jofra Archer|England - 160 Wickets";
            assertConsoleOutput(() -> Data.displayTopPlayers("Wickets"), expectedOutput);
        }

        /**
         * Tests that `displayTopPlayers()` correctly rejects an invalid stat type.
         *
         * @author Muhammad Ahmad
         * @version 1.0
         * @email ahmad.ahmad1@ucalgary.ca
         */
        @Test
        public void testDisplayTopPlayers_InvalidStatType() {
            // Given: A player exists
            Data.addTeam("India", 10);
            Data.addPlayer("Virat Kohli", "India", "Batsman", 18, 250, 12000, 2, 5);

            // When: Attempting to retrieve players with an invalid stat type
            String expectedMessage = "Invalid stat type.";
            assertConsoleOutput(() -> Data.displayTopPlayers("Catches"), expectedMessage);
        }

        /**
         * Tests that `displayTopPlayers()` correctly handles cases where there are fewer than three players.
         *
         * @author Muhammad Ahmad
         * @version 1.0
         * @email ahmad.ahmad1@ucalgary.ca
         */
        @Test
        public void testDisplayTopPlayers_LessThanThreeEntries() {
            // Given: Only 2 players exist in the category
            Data.addTeam("Australia", 5);
            Data.addPlayer("David Warner", "Australia", "Batsman", 31, 180, 9000, 0, 2);
            Data.addPlayer("Marnus Labuschagne", "Australia", "Batsman", 33, 150, 8500, 0, 3);

            // When: Retrieving the top batsmen
            String expectedOutput = "1. David Warner|Australia - 9000 Runs Scored\n2. Marnus Labuschagne|Australia - 8500 Runs Scored";
            assertConsoleOutput(() -> Data.displayTopPlayers("Runs Scored"), expectedOutput);
        }

    //Test 11: Testing `displayTeams()` for various scenarios.
        /**
         * Tests that `displayTeams()` correctly displays all teams and their players.
         *
         * @author Muhammad Ahmad
         * @version 1.0
         * @email ahmad.ahmad1@ucalgary.ca
         */
        @Test
        public void testDisplayTeams_ValidCase() {
            // Given: Multiple teams with players
            Data.addTeam("India", 10);
            Data.addTeam("Pakistan", 8);
            Data.addPlayer("Virat Kohli", "India", "Batsman", 18, 250, 12000, 2, 5);
            Data.addPlayer("Rohit Sharma", "India", "Batsman", 45, 230, 11000, 1, 3);
            Data.addPlayer("Shaheen Afridi", "Pakistan", "Bowler", 10, 180, 500, 200, 10);

            // When: Displaying teams and players
            String expectedOutput = "Total Teams & Players:\nIndia: (Has won 10 matches)\n"
                    + "- Rohit Sharma (Batsman) [Jersey: 45, Matches: 230, Runs: 11000, Wickets: 1, Catches: 3]\n"
                    + "- Virat Kohli (Batsman) [Jersey: 18, Matches: 250, Runs: 12000, Wickets: 2, Catches: 5]\n"
                    + "Pakistan: (Has won 8 matches)\n"
                    + "- Shaheen Afridi (Bowler) [Jersey: 10, Matches: 180, Runs: 500, Wickets: 200, Catches: 10]";

            assertConsoleOutput(() -> Data.displayTeams(), expectedOutput);
        }

        /**
         * Tests that `displayTeams()` correctly handles the case when no teams exist.
         *
         * @author Muhammad Ahmad
         * @version 1.0
         * @email ahmad.ahmad1@ucalgary.ca
         */
        @Test
        public void testDisplayTeams_NoTeamsExist() {
            // Given: No teams exist
            String expectedMessage = "No teams have been added yet.";

            // When: Displaying teams with no teams added
            assertConsoleOutput(() -> Data.displayTeams(), expectedMessage);
        }

        /**
         * Tests that `displayTeams()` correctly handles the case when teams exist but no players have been added.
         *
         * @author Muhammad Ahmad
         * @version 1.0
         * @email ahmad.ahmad1@ucalgary.ca
         */
        @Test
        public void testDisplayTeams_TeamsExistNoPlayers() {
            // Given: Teams exist, but no players have been added
            Data.addTeam("India", 10);
            Data.addTeam("Australia", 7);

            // When: Displaying teams with no players
            String expectedOutput = "Total Teams & Players:\nAustralia: (Has won 7 matches) No players added yet.\nIndia: (Has won 10 matches) No players added yet.";

            assertConsoleOutput(() -> Data.displayTeams(), expectedOutput);
        }

    //Test 12: Testing `displayDreamTeam()` for various scenarios.
        /**
         * Tests that `displayDreamTeam()` correctly selects the best players when enough data is available.
         *
         * @author Muhammad Zohaib Talat
         * @version 1.0
         * @email muhammadzohaib.talat@ucalgary.ca
         */
        @Test
        public void testDisplayDreamTeam_FullTeamAvailable() {
            // Given: Full team composition
            Data.addTeam("India", 35);
            Data.addTeam("Pakistan", 30);

            // Add top batsmen, bowlers, all-rounders, and a wicketkeeper (excluded from selection)
            Data.addPlayer("Virat Kohli", "India", "Batsman", 18, 254, 12000, 10, 5);
            Data.addPlayer("Babar Azam", "Pakistan", "Batsman", 56, 230, 10500, 8, 6);
            Data.addPlayer("Rohit Sharma", "India", "Batsman", 45, 230, 9800, 5, 4);
            Data.addPlayer("Fakhar Zaman", "Pakistan", "Batsman", 39, 150, 7000, 6, 3);
            Data.addPlayer("Shoaib Malik", "Pakistan", "All-Rounder", 7, 200, 6500, 70, 13);
            Data.addPlayer("KL Rahul", "India", "Batsman", 1, 150, 5000, 3, 2);

            Data.addPlayer("Shaheen Afridi", "Pakistan", "Bowler", 10, 110, 350, 180, 14);
            Data.addPlayer("Jasprit Bumrah", "India", "Bowler", 93, 120, 500, 170, 12);
            Data.addPlayer("Mohammed Shami", "India", "Bowler", 11, 110, 400, 160, 9);
            Data.addPlayer("Hasan Ali", "Pakistan", "Bowler", 32, 95, 290, 150, 7);
            Data.addPlayer("Kuldeep Yadav", "India", "Bowler", 23, 100, 300, 140, 6);

            // Wicketkeeper (should NOT be included in the selection)
            Data.addPlayer("Mohammad Rizwan", "Pakistan", "Wicketkeeper", 16, 180, 8200, 0, 12);

            // Expected output contains top batsmen, bowlers (excluding wicketkeepers)
            String expectedOutput = "Dream Team Selection:\n"
                    + "Top 6 Batsmen:\n"
                    + "1. Virat Kohli|India - 12000 Runs\n"
                    + "2. Babar Azam|Pakistan - 10500 Runs\n"
                    + "3. Rohit Sharma|India - 9800 Runs\n"
                    + "4. Fakhar Zaman|Pakistan - 7000 Runs\n"
                    + "5. Shoaib Malik|Pakistan - 6500 Runs\n"
                    + "6. KL Rahul|India - 5000 Runs\n"
                    + "Top 5 Bowlers:\n"
                    + "1. Shaheen Afridi|Pakistan - 180 Wickets\n"
                    + "2. Jasprit Bumrah|India - 170 Wickets\n"
                    + "3. Mohammed Shami|India - 160 Wickets\n"
                    + "4. Hasan Ali|Pakistan - 150 Wickets\n"
                    + "5. Kuldeep Yadav|India - 140 Wickets\n"
                    + "Dream Team Selection Completed!";

            assertConsoleOutput(() -> Data.displayDreamTeam(), expectedOutput);
        }

        /**
         * Tests that `displayDreamTeam()` correctly selects available players when fewer than required exist.
         *
         * @author Muhammad Zohaib Talat
         * @version 1.0
         * @email muhammadzohaib.talat@ucalgary.ca
         */
        @Test
        public void testDisplayDreamTeam_LimitedPlayers() {
            // Given: Not enough players to fill a full dream team
            Data.addTeam("South Africa", 5);
            Data.addPlayer("Quinton de Kock", "South Africa", "Batsman", 12, 150, 7200, 0, 5);
            Data.addPlayer("Kagiso Rabada", "South Africa", "Bowler", 25, 100, 250, 140, 6);

            // When: Selecting the dream team
            String expectedOutput = "Dream Team Selection:\n"
                    + "Top 6 Batsmen:\n"
                    + "1. Quinton de Kock|South Africa - 7200 Runs\n"
                    + "Top 5 Bowlers:\n"
                    + "1. Kagiso Rabada|South Africa - 140 Wickets\n"
                    + "Dream Team Selection Completed!";

            assertConsoleOutput(() -> Data.displayDreamTeam(), expectedOutput);
        }

        /**
         * Tests that `displayDreamTeam()` correctly handles the case where no players exist.
         *
         * @author Muhammad Zohaib Talat
         * @version 1.0
         * @email muhammadzohaib.talat@ucalgary.ca
         */
        @Test
        public void testDisplayDreamTeam_NoPlayers() {
            // Given: No teams or players exist
            String expectedMessage = "No players available to form a Dream Team!";

            // When: Attempting to select a dream team with no players
            assertConsoleOutput(() -> Data.displayDreamTeam(), expectedMessage);
        }

    //Test 13: Testing `displayTeamWins()` for various scenarios.
        /**
         * Tests that `displayTeamWins()` correctly displays teams with their respective win counts.
         *
         * @author Muhammad Zohaib Talat
         * @version 1.0
         * @email muhammadzohaib.talat@ucalgary.ca
         */
        @Test
        public void testDisplayTeamWins_ValidCase() {
            // Given: Teams with non-zero wins
            Data.addTeam("India", 10);
            Data.addTeam("Australia", 7);
            Data.addTeam("Pakistan", 5);

            // When: Displaying team wins
            String expectedOutput = "Total Matches Won by Each Team:\n"
                    + "- India has won 10 matches.\n"
                    + "- Australia has won 7 matches.\n"
                    + "- Pakistan has won 5 matches.";

            assertConsoleOutput(() -> Data.displayTeamWins(), expectedOutput);
        }

        /**
         * Tests that `displayTeamWins()` correctly displays teams that have zero wins.
         *
         * @author Muhammad Zohaib Talat
         * @version 1.0
         * @email muhammadzohaib.talat@ucalgary.ca
         */
        @Test
        public void testDisplayTeamWins_ZeroWins() {
            // Given: Teams with zero wins
            Data.addTeam("England", 0);
            Data.addTeam("New Zealand", 0);

            // When: Displaying team wins
            String expectedOutput = "Total Matches Won by Each Team:\n"
                    + "- England has won 0 matches.\n"
                    + "- New Zealand has won 0 matches.";

            assertConsoleOutput(() -> Data.displayTeamWins(), expectedOutput);
        }

        /**
         * Tests that `displayTeamWins()` correctly handles the case when no teams exist.
         *
         * @author Muhammad Zohaib Talat
         * @version 1.0
         * @email muhammadzohaib.talat@ucalgary.ca
         */
        @Test
        public void testDisplayTeamWins_NoTeamsExist() {
            // Given: No teams added
            String expectedMessage = "No teams available!";

            // When: Attempting to display team wins with no teams added
            assertConsoleOutput(() -> Data.displayTeamWins(), expectedMessage);
        }
}
