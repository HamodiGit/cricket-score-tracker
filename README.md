# Cricket Score Tracker (CPSC 233 – Winter 2025 Project)

This Java program is a comprehensive GUI-based application for tracking cricket team and player statistics. It supports both **console mode** (Demo 2) and **JavaFX GUI mode** (Demo 3), along with CSV save/load functionality for persistent data storage.

---

## Authors

- **Muhammad Ahmad**  
  UCID: 30239993  
  Tutorial: TUT02  
  Email: ahmad.ahmad1@ucalgary.ca

- **Muhammad Zohaib Talat**  
  UCID: 30257908  
  Tutorial: TUT02  
  Email: muhammadzohaib.talat@ucalgary.ca

- **Zonaira Omar**  
  UCID: 30215560  
  Tutorial: TUT14  
  Email: zonaira.omar@ucalgary.ca

---

## Program Overview

Cricket Score Tracker is designed to:
- Add, update, and delete cricket **teams** and **players**
- Store individual stats like matches, runs, wickets, and catches
- Query and display top performers, team data, and individual stats
- Show a dream team selection
- Load/save all data using a CSV file
- Run via both GUI and command-line interface

---

## Features

### Input Operations
- Add a team or player
- Update existing team/player stats
- Remove teams or players

### Output Features (8+)
- View top 3 batsmen or bowlers
- Show a complete "Dream Team"
- Display team wins
- View total runs, wickets, catches, or matches by a player
- View all stored data

### File I/O
- Save all current data to `CSV`
- Load data from existing `CSV`
- Load file on startup via command-line argument (e.g., `testdata.csv`)

---

## How to Run 

- To load a CSV file on startup:

`java --module-path "C:\Program Files\Java\javafx-sdk-24.0.1\lib" --add-modules javafx.controls,javafx.fxml -jar filename.jar testdata.csv`

- Can be run as a console CMD program (Demo 2) [via Main.java] or as a GUI program (Demo 3) [via JavaFXMain.java]


- If you want to run as a `.jar` file, you can run it using the following command:

```bash
java --module-path "C:\Program Files\Java\javafx-sdk-24.0.1\lib" --add-modules javafx.controls,javafx.fxml -jar filename.jar

