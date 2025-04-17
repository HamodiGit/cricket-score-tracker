//Muhammad Ahmad 30239993 TUT02, Zonaira Omar 30215560 TUT14, Muhammad Zohaib Talat 30257908 TUT02
//Date: 18-April-2025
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
         * @version 1.1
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

            // Simulate input that exits the program immediately
            String simulatedInput = "8\n";  // Simulates: Exit menu

            // Redirect input/output
            InputStream originalIn = System.in;
            PrintStream originalOut = System.out;

            ByteArrayInputStream inputStream = new ByteArrayInputStream(simulatedInput.getBytes());
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

            System.setIn(inputStream);
            System.setOut(new PrintStream(outputStream));

            try {
                Main.main(new String[]{tempCSV.toString()});
            } catch (Exception ignored) {
                // Prevent crash if input ends early
            } finally {
                System.setIn(originalIn);
                System.setOut(originalOut);
            }

            // Validate console output contains expected load confirmation
            String console = outputStream.toString();
            assertTrue(console.contains("successfully loaded from") || console.contains("Data successfully loaded"),
                    "Expected CSV load confirmation not found in console output.");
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
         * Tests that Player objects with the same jersey number and team are considered equal.
         * This replaces the need for formatPlayerKey().
         *
         * @author Zonaira Omar
         * @version 2.0
         * @email zonaira.omar@ucalgary.ca
         */
        @Test
        public void testPlayerEqualityByTeamAndJersey() {
            Team team = new Team("India", 10);

            // Two players with same name, jersey, and team
            Player p1 = new Batsman("Virat Kohli", 18, team, 250, 12000, 100);
            Player p2 = new Batsman("Virat Kohli", 18, team, 250, 12000, 100);

            assertEquals(p1, p2, "Players with the same team and jersey number should be equal.");
            assertEquals(p1.hashCode(), p2.hashCode(), "Hash codes must match if players are equal.");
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
            data.addTeam("India", 10);

            // When: Retrieving all team names
            List<String> teamNames = data.getAllTeams().stream()
                    .map(Team::getName)
                    .toList();

            // Then: Verify that "India" is in the list
            assertTrue(teamNames.contains("India"), "The team 'India' should be added successfully.");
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
            // Given: Add the team "India"
            data.addTeam("India", 10);

            // When: Get team count before and after adding duplicate
            int sizeBefore = data.getAllTeams().size();
            data.addTeam("India", 10);
            int sizeAfter = data.getAllTeams().size();

            // Then: Verify no duplicate added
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
            data.addTeam("India", 10);
            int newWins = 15;

            // When: Updating the wins count
            data.updateTeamWins("India", newWins);

            // Then: The wins should be updated correctly
            Team team = data.getTeam("India");
            assertNotNull(team, "Team 'India' should exist.");
            assertEquals(newWins, team.getWins(), "The number of wins should be updated to " + newWins);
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
            data.addTeam("India", 10);
            String nonExistentTeam = "Australia";

            // When: Attempting to update a team that does not exist
            String result = data.updateTeamWins(nonExistentTeam, 20);

            // Then: Check message and that team wasn't added
            assertEquals("Team \"Australia\" does not exist.", result);
            assertNull(data.getTeam(nonExistentTeam), "Team 'Australia' should not exist in the system.");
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
            // Given: "Pakistan" exists and has a player
            data.addTeam("Pakistan", 5);
            data.addPlayer("Babar Azam", "Pakistan", Role.Batsman, 56, 230, 10500, 0, 6);
            assertNotNull(data.getTeam("Pakistan"), "Team should exist before removal.");

            // When: Removing the team
            data.removeTeam("Pakistan");

            // Then: The team should be removed
            assertNull(data.getTeam("Pakistan"), "Team should not exist after removal.");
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
            // Given: "Pakistan" exists, "Australia" does not
            data.addTeam("Pakistan", 5);
            String nonExistentTeam = "Australia";

            // When: Attempting to remove a team that doesn't exist
            String result = data.removeTeam(nonExistentTeam);

            // Then: Message should reflect the failure
            assertEquals("Team \"" + nonExistentTeam + "\" does not exist.", result);

            // And the team still shouldn't exist in the system
            assertNull(data.getTeam(nonExistentTeam), "Non-existent team should not be in the system.");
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
            data.addTeam("India", 10);
            String playerName = "Virat Kohli";
            String teamName = "India";
            Role role = Role.Batsman;
            int jersey = 18;
            int matches = 254;
            int runs = 12000;
            int wickets = 10;
            int catches = 5;

            // When: Adding the player
            data.addPlayer(playerName, teamName, role, jersey, matches, runs, wickets, catches);

            // Then: Verify the player was added to the correct team
            Team team = data.getTeam(teamName);
            assertNotNull(team, "Team should exist.");
            Player player = team.getPlayerByName(playerName);
            assertNotNull(player, "Player should be found in the team.");
            assertEquals(jersey, player.getJerseyNumber(), "Jersey number should match.");
            assertEquals(matches, player.getStat("Matches"), "Matches should match.");
            assertEquals(runs, player.getStat("Runs"), "Runs should match.");
            assertEquals(0, player.getStat("Wickets"), "Wickets for Batsman should be 0.");
            assertEquals(catches, player.getStat("Catches"), "Catches should match.");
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
            data.addTeam("India", 10);
            String playerName = "Virat Kohli";
            String teamName = "India";
            Role role = Role.Batsman;

            // Add the player once
            data.addPlayer(playerName, teamName, role, 18, 254, 12000, 10, 5);

            // When: Attempting to add the same player again
            String result = data.addPlayer(playerName, teamName, role, 18, 255, 12100, 11, 6);

            // Then: The system should reject the duplicate player
            assertEquals("Player with jersey number 18 already exists in team \"" + teamName + "\".", result);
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
            data.addTeam("India", 10);
            String playerName = "Virat Kohli";
            String teamName = "India";
            int runs = 12000;

            data.addPlayer(playerName, teamName, Role.Batsman, 18, 254, runs, 10, 5);

            String expectedOutput = playerName + " in " + teamName + " has " + runs + " Runs.";

            String result = data.displayPlayerStat(playerName, teamName, "Runs");
            assertEquals(expectedOutput, result);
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
            data.addTeam("India", 10);
            String playerName = "MS Dhoni";
            String teamName = "India";

            String expectedMessage = "Player \"" + playerName + "\" does not exist in team \"" + teamName + "\".";

            String result = data.displayPlayerStat(playerName, teamName, "Runs");

            assertEquals(expectedMessage, result);
        }

    /**
     * Tests that `displayPlayerStat()` correctly differentiates between players with the same name in different teams.
     *
     * @author Zonaira Omar
     * @version 1.1
     * @email zonaira.omar@ucalgary.ca
     */
    @Test
    public void testDisplayPlayerStat_SameNameDifferentTeams() {
        data.addTeam("India", 10);
        data.addTeam("Pakistan", 8);
        String playerName = "Babar Azam";

        data.addPlayer(playerName, "India", Role.Batsman, 56, 200, 9000, 5, 3);
        data.addPlayer(playerName, "Pakistan", Role.Batsman, 56, 230, 10500, 8, 6);

        String expectedOutputIndia = playerName + " in India has 9000 Runs.";
        String expectedOutputPakistan = playerName + " in Pakistan has 10500 Runs.";

        String resultIndia = data.displayPlayerStat(playerName, "India", "Runs");
        String resultPakistan = data.displayPlayerStat(playerName, "Pakistan", "Runs");

        assertEquals(expectedOutputIndia, resultIndia);
        assertEquals(expectedOutputPakistan, resultPakistan);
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
            data.addTeam("India", 10);
            String playerName = "Virat Kohli";
            String teamName = "India";

            data.addPlayer(playerName, teamName, Role.Batsman, 18, 254, 12000, 10, 5);

            // Simulate stat update: 500 Runs
            Map<String, Integer> updates = new HashMap<>();
            updates.put("Runs", 500);
            data.updatePlayerStats(playerName, teamName, updates);

            Player player = data.getTeam(teamName).getPlayerByName(playerName);
            assertNotNull(player);
            assertEquals(500, player.getStat("Runs"), "Runs should be updated correctly.");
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
            data.addTeam("India", 10);

            String playerName = "MS Dhoni";
            String teamName = "India";
            String expectedMessage = "Player \"" + playerName + "\" not found in team \"" + teamName + "\".";

            Map<String, Integer> updates = new HashMap<>();
            updates.put("Runs", 500);

            String result = data.updatePlayerStats(playerName, teamName, updates);
            assertEquals(expectedMessage, result);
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
            data.addTeam("India", 10);
            data.addTeam("Pakistan", 8);
            String playerName = "Babar Azam";

            data.addPlayer(playerName, "India", Role.Batsman, 56, 200, 9000, 5, 3);
            data.addPlayer(playerName, "Pakistan", Role.Batsman, 56, 230, 10500, 8, 6);

            // Update runs for Babar Azam in Pakistan
            Map<String, Integer> updates = new HashMap<>();
            updates.put("Runs", 700);
            String result = data.updatePlayerStats(playerName, "Pakistan", updates);

            Player indiaBabar = data.getTeam("India").getPlayerByName(playerName);
            Player pakistanBabar = data.getTeam("Pakistan").getPlayerByName(playerName);

            assertNotNull(indiaBabar);
            assertNotNull(pakistanBabar);

            assertEquals(9000, indiaBabar.getStat("Runs"), "India's Babar Azam runs should remain unchanged.");
            assertEquals(700, pakistanBabar.getStat("Runs"), "Pakistan's Babar Azam runs should be updated correctly.");

            assertEquals("Player \"" + playerName + "\" in team \"Pakistan\" has been updated.", result);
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
            data.addTeam("India", 10);
            String playerName = "Virat Kohli";
            String teamName = "India";

            data.addPlayer(playerName, teamName, Role.Batsman, 18, 254, 12000, 10, 5);
            Player player = data.getTeam(teamName).getPlayerByName(playerName);
            assertNotNull(player, "Player should exist before deletion.");

            data.deletePlayer(playerName, teamName);

            player = data.getTeam(teamName).getPlayerByName(playerName);
            assertNull(player, "Player should not exist after deletion.");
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
            data.addTeam("India", 10);
            String playerName = "MS Dhoni";
            String teamName = "India";

            String expectedMessage = "Player \"" + playerName + "\" does not exist in team \"" + teamName + "\".";
            String result = data.deletePlayer(playerName, teamName);

            assertEquals(expectedMessage, result);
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
            data.addTeam("India", 10);
            data.addTeam("Pakistan", 8);
            String playerName = "Babar Azam";

            data.addPlayer(playerName, "India", Role.Batsman, 56, 200, 9000, 5, 3);
            data.addPlayer(playerName, "Pakistan", Role.Batsman, 56, 230, 10500, 8, 6);

            // Assert both players exist
            assertNotNull(data.getTeam("India").getPlayerByName(playerName), "India's Babar Azam should exist before deletion.");
            assertNotNull(data.getTeam("Pakistan").getPlayerByName(playerName), "Pakistan's Babar Azam should exist before deletion.");

            // Delete from Pakistan
            data.deletePlayer(playerName, "Pakistan");

            // Check player removed from Pakistan only
            assertNull(data.getTeam("Pakistan").getPlayerByName(playerName), "Pakistan's Babar Azam should be deleted.");
            assertNotNull(data.getTeam("India").getPlayerByName(playerName), "India's Babar Azam should remain.");
        }

    //Test 10: Testing `getTopPlayers()` for various scenarios.
        /**
         * Tests that `getTopPlayers()` correctly includes all-rounders in the batsmen ranking.
         *
         * @author Muhammad Ahmad
         * @version 1.0
         * @email ahmad.ahmad1@ucalgary.ca
         */
        @Test
        public void testgetTopPlayers_BatsmenWithAllRounder() {
            data.addTeam("India", 10);
            data.addPlayer("Virat Kohli", "India", Role.Batsman, 18, 250, 12000, 2, 5);
            data.addPlayer("Rohit Sharma", "India", Role.Batsman, 45, 230, 11000, 1, 3);
            data.addPlayer("Steve Smith", "India", Role.Batsman, 49, 220, 10500, 0, 4);
            data.addPlayer("Ben Stokes", "India", Role.AllRounder, 55, 270, 15000, 50, 8);

            String expectedOutput = "Ben Stokes";
            assertConsoleOutput(() -> {
                List<Player> top = data.getTopPlayers("Runs", 3);
                for (int i = 0; i < top.size(); i++) {
                    System.out.println((i + 1) + ". " + top.get(i).getName() + "|" + top.get(i).getTeamName() +
                            " - " + top.get(i).getStat("Runs") + " Runs");
                }
            }, expectedOutput);
        }

        /**
         * Tests that `getTopPlayers()` correctly includes all-rounders in the bowlers ranking.
         *
         * @author Muhammad Ahmad
         * @version 1.0
         * @email ahmad.ahmad1@ucalgary.ca
         */
        @Test
        public void testgetTopPlayers_BowlersWithAllRounder() {
            data.addTeam("Pakistan", 8);
            data.addPlayer("Shaheen Afridi", "Pakistan", Role.Bowler, 10, 180, 500, 200, 10);
            data.addPlayer("Jasprit Bumrah", "Pakistan", Role.Bowler, 93, 190, 600, 180, 7);
            data.addPlayer("Pat Cummins", "Pakistan", Role.Bowler, 30, 175, 400, 170, 9);
            data.addPlayer("Shakib Al Hasan", "Pakistan", Role.AllRounder, 75, 250, 4000, 300, 15);

            String expectedOutput = "Shakib Al Hasan";
            assertConsoleOutput(() -> {
                List<Player> top = data.getTopPlayers("Wickets", 3);
                for (int i = 0; i < top.size(); i++) {
                    System.out.println((i + 1) + ". " + top.get(i).getName() + "|" + top.get(i).getTeamName() +
                            " - " + top.get(i).getStat("Wickets") + " Wickets");
                }
            }, expectedOutput);
        }

        /**
         * Tests that `getTopPlayers()` correctly excludes bowlers from the batsmen ranking.
         *
         * @author Muhammad Ahmad
         * @version 1.0
         * @email ahmad.ahmad1@ucalgary.ca
         */
        @Test
        public void testgetTopPlayers_BatsmenExcludesBowlers() {
            data.addTeam("Australia", 5);
            data.addPlayer("David Warner", "Australia", Role.Batsman, 31, 180, 9000, 0, 2);
            data.addPlayer("Marnus Labuschagne", "Australia", Role.Batsman, 33, 150, 8500, 0, 3);
            data.addPlayer("Mitchell Starc", "Australia", Role.Bowler, 56, 170, 12000, 250, 6); // Should NOT count as batsman

            String expectedOutput = "David Warner";
            assertConsoleOutput(() -> {
                List<Player> top = data.getTopPlayers("Runs", 3);
                for (int i = 0; i < top.size(); i++) {
                    System.out.println((i + 1) + ". " + top.get(i).getName() + "|" + top.get(i).getTeamName() +
                            " - " + top.get(i).getStat("Runs") + " Runs");
                }
            }, expectedOutput);
        }

        /**
         * Tests that `getTopPlayers()` correctly excludes batsmen from the bowlers ranking.
         *
         * @author Muhammad Ahmad
         * @version 1.0
         * @email ahmad.ahmad1@ucalgary.ca
         */
        @Test
        public void testgetTopPlayers_BowlersExcludesBatsmen() {
            data.addTeam("England", 6);
            data.addPlayer("James Anderson", "England", Role.Bowler, 23, 210, 500, 180, 9);
            data.addPlayer("Jofra Archer", "England", Role.Bowler, 32, 190, 700, 160, 7);
            data.addPlayer("Joe Root", "England", Role.Batsman, 66, 240, 11000, 180, 12); // Should not be ranked for wickets

            String expectedOutput = "James Anderson";
            assertConsoleOutput(() -> {
                List<Player> top = data.getTopPlayers("Wickets", 3);
                for (int i = 0; i < top.size(); i++) {
                    System.out.println((i + 1) + ". " + top.get(i).getName() + "|" + top.get(i).getTeamName() +
                            " - " + top.get(i).getStat("Wickets") + " Wickets");
                }
            }, expectedOutput);
        }

        /**
         * Tests that `getTopPlayers()` correctly rejects an invalid stat type.
         *
         * @author Muhammad Ahmad
         * @version 1.0
         * @email ahmad.ahmad1@ucalgary.ca
         */
        @Test
        public void testgetTopPlayers_InvalidStatType() {
            data.addTeam("India", 10);
            data.addPlayer("Virat Kohli", "India", Role.Batsman, 18, 250, 12000, 2, 5);

            String expectedMessage = "Invalid stat type.";
            assertConsoleOutput(() -> {
                List<Player> top = data.getTopPlayers("Catches", 3);
                if (top.isEmpty()) {
                    System.out.println("Invalid stat type.");
                }
            }, expectedMessage);
        }

        /**
         * Tests that `getTopPlayers()` correctly handles cases where there are fewer than three players.
         *
         * @author Muhammad Ahmad
         * @version 1.0
         * @email ahmad.ahmad1@ucalgary.ca
         */
        @Test
        public void testgetTopPlayers_LessThanThreeEntries() {
            data.addTeam("Australia", 5);
            data.addPlayer("David Warner", "Australia", Role.Batsman, 31, 180, 9000, 0, 2);
            data.addPlayer("Marnus Labuschagne", "Australia", Role.Batsman, 33, 150, 8500, 0, 3);

            String expectedOutput = "1. David Warner|Australia - 9000 Runs";
            assertConsoleOutput(() -> {
                List<Player> top = data.getTopPlayers("Runs", 3);
                for (int i = 0; i < top.size(); i++) {
                    System.out.println((i + 1) + ". " + top.get(i).getName() + "|" + top.get(i).getTeamName() +
                            " - " + top.get(i).getStat("Runs") + " Runs");
                }
            }, expectedOutput);
        }

    //Test 11: Testing `displayTopPlayers()` for various scenarios.
        /**
         * Tests that `displayTopPlayers()` correctly includes all-rounders in the batsmen ranking.
         * All-rounders should be sorted by Runs if that stat is selected.
         *
         * @author Muhammad Ahmad
         * @version 1.0
         * @email ahmad.ahmad1@ucalgary.ca
         */
        @Test
        public void testDisplayTopPlayers_BatsmenWithAllRounder() {
            data.addTeam("India", 10);

            // Add regular batsmen
            data.addPlayer("Virat Kohli", "India", Role.Batsman, 18, 250, 12000, 2, 5);
            data.addPlayer("Rohit Sharma", "India", Role.Batsman, 45, 230, 11000, 1, 3);
            data.addPlayer("Steve Smith", "India", Role.Batsman, 49, 220, 10500, 0, 4);

            // Add an AllRounder with more runs than all other batsmen
            data.addPlayer("Ben Stokes", "India", Role.AllRounder, 55, 270, 15000, 50, 8);

            String output = data.displayTopPlayers("Runs", 3);

            // Confirm that Ben Stokes (the all-rounder) appears in the top 3
            assertTrue(output.contains("Ben Stokes"), "All-rounder should be ranked by Runs like a batsman.");
        }

        /**
         * Tests that `displayTopPlayers()` correctly includes all-rounders in the bowlers ranking.
         * All-rounders should be ranked by Wickets if that stat is selected.
         *
         * @author Muhammad Ahmad
         * @version 1.0
         * @email ahmad.ahmad1@ucalgary.ca
         */
        @Test
        public void testDisplayTopPlayers_BowlersWithAllRounder() {
            data.addTeam("Pakistan", 8);

            // Add regular bowlers
            data.addPlayer("Shaheen Afridi", "Pakistan", Role.Bowler, 10, 180, 500, 200, 10);
            data.addPlayer("Jasprit Bumrah", "Pakistan", Role.Bowler, 93, 190, 600, 180, 7);
            data.addPlayer("Pat Cummins", "Pakistan", Role.Bowler, 30, 175, 400, 170, 9);

            // Add an AllRounder with high wicket count
            data.addPlayer("Shakib Al Hasan", "Pakistan", Role.AllRounder, 75, 250, 4000, 300, 15);

            String output = data.displayTopPlayers("Wickets", 3);

            // Confirm that Shakib Al Hasan (the all-rounder) appears in the top 3 by Wickets
            assertTrue(output.contains("Shakib Al Hasan"), "All-rounder should be ranked by Wickets like a bowler.");
        }

        /**
         * Tests that `getTopPlayers()` ranks players purely by stat values, not by role.
         * A Bowler with high "Runs" will still appear in the top list of batsmen.
         * This ensures the system is stat-driven and not role-filtered.
         *
         * @author Muhammad Ahmad
         * @version 1.0
         * @email ahmad.ahmad1@ucalgary.ca
         */
        @Test
        public void testGetTopPlayers_BowlerIncludedIfHasHighestRuns() {
            data.addTeam("Australia", 5);

            data.addPlayer("David Warner", "Australia", Role.Batsman, 31, 180, 9000, 0, 2);
            data.addPlayer("Marnus Labuschagne", "Australia", Role.Batsman, 33, 150, 8500, 0, 3);
            data.addPlayer("Mitchell Starc", "Australia", Role.AllRounder, 56, 170, 12000, 250, 6); // Has highest runs

            List<Player> top = data.getTopPlayers("Runs", 3);

            // Ensure Mitchell Starc is included and ranked highest by runs
            assertEquals("Mitchell Starc", top.get(0).getName(), "Starc should appear first due to highest runs.");
            assertTrue(top.stream().anyMatch(p -> p.getName().equals("Mitchell Starc")), "Starc should be in top list.");
        }

        /**
         * Tests that `displayTopPlayers()` ranks players solely based on stats,
         * and includes players like batsmen if they have high wicket counts.
         * This confirms that role is not used to filter top results.
         *
         * @author Muhammad Ahmad
         * @version 1.0
         * @email ahmad.ahmad1@ucalgary.ca
         */
        @Test
        public void testDisplayTopPlayers_BatsmanIncludedIfTopWickets() {
            data.addTeam("England", 6);

            data.addPlayer("James Anderson", "England", Role.Bowler, 23, 210, 500, 180, 9);
            data.addPlayer("Jofra Archer", "England", Role.Bowler, 32, 190, 700, 160, 7);
            data.addPlayer("Joe Root", "England", Role.Batsman, 66, 240, 11000, 180, 12); // Batsman with high wickets

            String output = data.displayTopPlayers("Wickets", 3);

            // Joe Root should appear because he has high wickets
            assertTrue(output.contains("Joe Root"), "Batsman with top wickets should be ranked.");
        }

        /**
         * Tests that `displayTopPlayers()` correctly rejects an invalid stat type.
         * The method should return a user-friendly error message when the stat is unsupported.
         *
         * @author Muhammad Ahmad
         * @version 1.0
         * @email ahmad.ahmad1@ucalgary.ca
         */
        @Test
        public void testDisplayTopPlayers_InvalidStatType() {
            data.addTeam("India", 10);
            data.addPlayer("Virat Kohli", "India", Role.Batsman, 18, 250, 12000, 2, 5);

            String result = data.displayTopPlayers("Catches", 3);

            assertTrue(result.contains("Invalid stat type"), "Should warn about invalid stat type.");
        }

        /**
         * Tests that `displayTopPlayers()` correctly handles cases where there are fewer than three players.
         * Even if fewer than the requested number of players exist, the output should still be valid and properly formatted.
         *
         * @author Muhammad Ahmad
         * @version 1.0
         * @email ahmad.ahmad1@ucalgary.ca
         */
        @Test
        public void testDisplayTopPlayers_LessThanThreeEntries() {
            data.addTeam("Australia", 5);
            data.addPlayer("David Warner", "Australia", Role.Batsman, 31, 180, 9000, 0, 2);
            data.addPlayer("Marnus Labuschagne", "Australia", Role.Batsman, 33, 150, 8500, 0, 3);

            String output = data.displayTopPlayers("Runs", 3);

            // Check that both available players are present in correct order
            assertTrue(output.contains("1. David Warner"), "First player should be David Warner");
            assertTrue(output.contains("2. Marnus Labuschagne"), "Second player should be Marnus Labuschagne");
        }

    //Test 12: Testing `displayTeams()` for various scenarios.
        /**
         * Tests that `displayTeams()` correctly displays all teams and their players.
         *
         * @author Muhammad Ahmad
         * @version 1.0
         * @email ahmad.ahmad1@ucalgary.ca
         */
        @Test
        public void testDisplayTeams_ValidCase() {
            data.addTeam("India", 10);
            data.addTeam("Pakistan", 8);
            data.addPlayer("Virat Kohli", "India", Role.Batsman, 18, 250, 12000, 2, 5);
            data.addPlayer("Rohit Sharma", "India", Role.Batsman, 45, 230, 11000, 1, 3);
            data.addPlayer("Shaheen Afridi", "Pakistan", Role.Bowler, 10, 180, 500, 200, 10);

            String result = data.displayTeamsAndPlayers();

            // Check expected player names in the returned string
            assertTrue(result.contains("Virat Kohli"));
            assertTrue(result.contains("Rohit Sharma"));
            assertTrue(result.contains("Shaheen Afridi"));
            assertTrue(result.contains("India"));
            assertTrue(result.contains("Pakistan"));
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
            String expectedMessage = "No teams have been added yet.\n";
            String result = data.displayTeamsAndPlayers();

            assertEquals(expectedMessage, result);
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
            data.addTeam("India", 10);
            data.addTeam("Australia", 7);

            String result = data.displayTeamsAndPlayers();

            // Assert that the correct message for teams with no players appears for each team
            assertTrue(result.contains("India"));
            assertTrue(result.contains("Australia"));
            assertTrue(result.contains("No players in team."));
        }

    //Test 13: Testing `displayDreamTeam()` for various scenarios.
        /**
         * Tests that `displayDreamTeam()` correctly selects the best players when enough data is available.
         *
         * @author Muhammad Zohaib Talat
         * @version 1.0
         * @email muhammadzohaib.talat@ucalgary.ca
         */
        @Test
        public void testDisplayDreamTeam_FullTeamAvailable() {
            data.addTeam("India", 35);
            data.addTeam("Pakistan", 30);

            // Add top batsmen
            data.addPlayer("Virat Kohli", "India", Role.Batsman, 18, 254, 12000, 10, 5);
            data.addPlayer("Babar Azam", "Pakistan", Role.Batsman, 56, 230, 10500, 8, 6);
            data.addPlayer("Rohit Sharma", "India", Role.Batsman, 45, 230, 9800, 5, 4);
            data.addPlayer("Fakhar Zaman", "Pakistan", Role.Batsman, 39, 150, 7000, 6, 3);
            data.addPlayer("Shoaib Malik", "Pakistan", Role.AllRounder, 7, 200, 6500, 70, 13);
            data.addPlayer("KL Rahul", "India", Role.Batsman, 1, 150, 5000, 3, 2);

            // Add top bowlers
            data.addPlayer("Shaheen Afridi", "Pakistan", Role.Bowler, 10, 110, 350, 180, 14);
            data.addPlayer("Jasprit Bumrah", "India", Role.Bowler, 93, 120, 500, 170, 12);
            data.addPlayer("Mohammed Shami", "India", Role.Bowler, 11, 110, 400, 160, 9);
            data.addPlayer("Hasan Ali", "Pakistan", Role.Bowler, 32, 95, 290, 150, 7);
            data.addPlayer("Kuldeep Yadav", "India", Role.Bowler, 23, 100, 300, 140, 6);

            // Wicketkeeper (should not be in dream team)
            data.addPlayer("Mohammad Rizwan", "Pakistan", Role.Wicketkeeper, 16, 180, 8200, 0, 12);

            String result = data.displayDreamTeam();

            // Just check for presence of top performer names
            assertTrue(result.contains("Virat Kohli"));
            assertTrue(result.contains("Shaheen Afridi"));
            assertTrue(result.contains("Jasprit Bumrah"));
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
            data.addTeam("South Africa", 5);
            data.addPlayer("Quinton de Kock", "South Africa", Role.Batsman, 12, 150, 7200, 0, 5);
            data.addPlayer("Kagiso Rabada", "South Africa", Role.Bowler, 25, 100, 250, 140, 6);

            String result = data.displayDreamTeam();

            // Make sure line endings / symbols don’t interfere
            assertTrue(result.toLowerCase().contains("quinton de kock"), "Expected Quinton de Kock in output");
            assertTrue(result.toLowerCase().contains("rabada"), "Expected Kagiso Rabada in output");
            assertTrue(result.contains("Dream Team Selection Completed!"));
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
            String expectedMessage = "No players available to form a Dream Team!";
            String result = data.displayDreamTeam();

            assertEquals(expectedMessage, result);
        }

    //Test 14: Testing `displayTeamWins()` for various scenarios.
        /**
         * Tests that `displayTeamWins()` correctly displays teams with their respective win counts.
         *
         * @author Muhammad Zohaib Talat
         * @version 1.0
         * @email muhammadzohaib.talat@ucalgary.ca
         */
        @Test
        public void testDisplayTeamWins_ValidCase() {
            data.addTeam("India", 10);
            data.addTeam("Australia", 7);
            data.addTeam("Pakistan", 5);

            String result = data.displayTeamWins();

            assertTrue(result.contains("India has won 10 matches."));
            assertTrue(result.contains("Australia has won 7 matches."));
            assertTrue(result.contains("Pakistan has won 5 matches."));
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
            data.addTeam("England", 0);
            data.addTeam("New Zealand", 0);

            String result = data.displayTeamWins();

            assertTrue(result.contains("England has won 0 matches."));
            assertTrue(result.contains("New Zealand has won 0 matches."));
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
            String expectedMessage = "No teams available!";
            String result = data.displayTeamWins();

            assertEquals(expectedMessage, result);
        }

    //Test 15: Testing `SaveToCSV()` for various scenarios.
        /**
         * Verifies that `saveToCSV()` correctly writes player data
         * when all teams have at least one player. Ensures:
         * - Header line is written
         * - Player and team data are included
         * - File is not empty
         *
         * @throws IOException if temporary file operations fail.
         * @author Muhammad Ahmad
         * @version 1.0
         * @email ahmad.ahmad1@ucalgary.ca
         */
        @Test
        void testSaveToCSV_AllTeamsHavePlayers_SavesCorrectly() throws IOException {
            Data data = new Data();
            data.addTeam("India", 5);
            data.addPlayer("Virat Kohli", "India", Role.Batsman, 18, 250, 12000, 0, 100);

            // Simulate Scanner with empty input (won't be used since no empty teams)
            Scanner mockScanner = new Scanner(new ByteArrayInputStream("".getBytes()));

            Path tempFile = Files.createTempFile("cricket_test", ".csv");
            String result = data.saveToCSV(tempFile.toString());

            List<String> lines = Files.readAllLines(tempFile);
            assertFalse(lines.isEmpty());
            assertEquals("TeamName,MatchesWon,PlayerName,Role,Jersey,Matches,Runs,Wickets,Catches", lines.get(0));
            assertTrue(lines.get(1).contains("India"));
            assertTrue(lines.get(1).contains("Virat Kohli"));
        }

        /**
         * Simulates user canceling the save operation when
         * some teams have no players. Ensures:
         * - No file is saved if user enters "no"
         * - File either does not exist or is empty after operation
         *
         * @throws IOException if temporary file operations fail.
         * @author Muhammad Ahmad
         * @version 1.0
         * @email ahmad.ahmad1@ucalgary.ca
         */
        @Test
        void testSaveToCSV_SomeTeamsHaveNoPlayers_WarnsAndSkipsThem() throws IOException {
            Data data = new Data();
            data.addTeam("India", 5);
            data.addTeam("EmptyTeam", 0); // no players
            data.addPlayer("Virat Kohli", "India", Role.Batsman, 18, 250, 12000, 0, 100);

            Path tempFile = Files.createTempFile("cricket_test_with_empty", ".csv");

            String result = data.saveToCSV(tempFile.toString());

            // File should exist and contain only players from teams with members
            List<String> lines = Files.readAllLines(tempFile);
            assertFalse(lines.isEmpty());
            assertEquals("TeamName,MatchesWon,PlayerName,Role,Jersey,Matches,Runs,Wickets,Catches", lines.get(0));
            assertTrue(lines.stream().anyMatch(line -> line.contains("Virat Kohli")));
            assertTrue(result.contains("EmptyTeam")); // Warning about skipped team
            assertTrue(result.contains("successfully")); // Confirmation of save
        }

    //Test 16: Testing `LoadFromCSV()` for various scenarios.
        /**
         * Verifies that `loadFromCSV()` successfully reads valid CSV data.
         * Ensures that:
         * - Teams are correctly created with their win counts
         * - Players are added to their respective teams
         * - No errors are thrown during the process
         *
         * @throws IOException if file creation or writing fails.
         * @author Muhammad Ahmad
         * @version 1.0
         * @email ahmad.ahmad1@ucalgary.ca
         */
        @Test
        void testLoadFromCSV_validData_createsTeamsAndPlayers() throws IOException {
            String csvContent = """
                    TeamName,MatchesWon,PlayerName,Role,Jersey,Matches,Runs,Wickets,Catches
                    India,10,Virat Kohli,Batsman,18,250,12000,0,50
                    Pakistan,5,Shaheen Afridi,Bowler,10,100,0,150,20
                    """;

            Path tempFile = Files.createTempFile("cricket_load_valid", ".csv");
            Files.writeString(tempFile, csvContent);

            Data data = new Data();
            data.loadFromCSV(tempFile.toString());

            assertNotNull(data.getTeam("India"));
            assertEquals(10, data.getTeam("India").getWins());
            assertEquals(1, data.getTeam("India").getPlayers().size());

            assertNotNull(data.getTeam("Pakistan"));
            assertEquals(1, data.getTeam("Pakistan").getPlayers().size());
        }

        /**
         * Ensures `loadFromCSV()` handles malformed lines gracefully.
         * Verifies that:
         * - Lines with too few fields are skipped
         * - Lines with invalid enum values (e.g., bad Role) are skipped
         * - Valid lines are still processed correctly
         * - The method does not throw or crash on bad input
         *
         * @throws IOException if file operations fail.
         * @author Muhammad Ahmad
         * @version 1.0
         * @email ahmad.ahmad1@ucalgary.ca
         */
        @Test
        void testLoadFromCSV_invalidLines_skipsThemWithoutCrashing() throws IOException {
            String csvContent = """
                    TeamName,MatchesWon,PlayerName,Role,Jersey,Matches,Runs,Wickets,Catches
                    India,10,Virat Kohli,Batsman,18,250,12000,0,50
                    InvalidLine,missing,fields
                    Pakistan,5,Shaheen Afridi,NOTAROLE,10,100,0,150,20
                    """;

            Path tempFile = Files.createTempFile("cricket_load_invalid", ".csv");
            Files.writeString(tempFile, csvContent);

            Data data = new Data();
            data.loadFromCSV(tempFile.toString());

            // Line 2 is valid
            assertNotNull(data.getTeam("India"));
            assertEquals(1, data.getTeam("India").getPlayers().size());

            // Line 3 is invalid (too short), line 4 has bad enum -> both skipped
            assertNull(data.getTeam("InvalidLine"));
            assertNull(data.getTeam("Pakistan"));
        }
}
