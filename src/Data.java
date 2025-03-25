//Muhammad Ahmad 30239993 TUT02, Zonaira Omar 30215560 TUT14, Muhammad Zohaib Talat 30257908 TUT02
//Date: 28-March-2025
import java.util.*;
import java.util.stream.Collectors;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;


/**
 * Enumeration representing the different roles a cricket player can have.
 * These roles determine the player's primary skill set and are used when
 * creating player objects and displaying categorized statistics.
 *
 * @author Muhammad Ahmad
 * @version 1.0
 * @email ahmad.ahmad1@ucalgary.ca
 */
enum Role {
    Batsman,
    Bowler,
    AllRounder,
    Wicketkeeper;
}

//ZOHAIB

/**
 * Abstract base class representing a cricket player.
 * This class encapsulates all core attributes and behaviors common to all player types.
 * Each player is assigned a unique jersey number within their team,
 * and their statistics can be updated and retrieved through the StatTracking interface.
 *
 * @author Muhammad Ahmad
 * @version 1.0
 * @email ahmad.ahmad1@ucalgary.ca
 */
abstract class Player implements Comparable<Player>, StatTracking {

    // Identity Information
    /**
     * The player's full name (e.g., "Virat Kohli")
     */
    private final String name;
    /**
     * Unique jersey number within the team
     */
    private final int jerseyNumber;
    /**
     * The player's designated role (e.g., Batsman, Bowler)
     */
    private final Role role;
    /**
     * The team this player belongs to
     */
    private final Team team;

    // Performance Statistics
    /**
     * Total matches played by the player
     */
    protected int matches;
    /**
     * Total runs scored by the player
     */
    protected int runs;
    /**
     * Total wickets taken by the player
     */
    protected int wickets;
    /**
     * Total catches taken by the player
     */
    protected int catches;
}