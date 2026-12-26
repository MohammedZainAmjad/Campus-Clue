CAMPUS CLUE — JAVA OOP MICRO-PROJECT
====================================

A desktop lost-and-found application built with Java Swing. It lets users register lost/found items, view reports, find possible matches, and mark reports as returned.

------------------------------------------------------------
1. INSTALLATION INSTRUCTIONS (WINDOWS)
------------------------------------------------------------

STEP 1 — Install the Java Development Kit (JDK)
1. Open a browser and visit:
   https://www.oracle.com/java/technologies/downloads/
2. Download the Windows x64 installer for JDK 17 (or a newer LTS JDK).
3. Run the downloaded installer and follow the setup prompts.
4. Keep the default installation location unless you have a reason to change it.

STEP 2 — Verify Java is installed
1. Open the Windows Start menu.
2. Search for Command Prompt and open it.
3. Run these commands one at a time:

   java -version
   javac -version

4. Both commands should display a version number.
5. If Windows says a command is not recognized, close and reopen Command Prompt.
   If it still fails, configure the JDK bin folder in the Windows PATH, or rerun
   the JDK installer and follow its setup guidance.

STEP 3 — Install Visual Studio Code (optional, recommended)
1. Visit https://code.visualstudio.com/
2. Download and install Visual Studio Code for Windows.
3. Open VS Code.
4. Open Extensions using Ctrl+Shift+X.
5. Search for "Extension Pack for Java" by Microsoft and install it.

STEP 4 — Extract the project
1. Locate CampusClue_MicroProject.zip in your Downloads folder.
2. Right-click the ZIP file and choose "Extract All..."
3. Choose a convenient folder, such as Documents, and extract it.
4. Open the extracted CampusClue folder.
   It should contain README.txt and the src folder.

STEP 5 — Open the project folder
Option A — Using VS Code:
1. Open VS Code.
2. Select File > Open Folder.
3. Select the extracted CampusClue folder.
4. Open Terminal > New Terminal.

Option B — Using Command Prompt:
1. Open the extracted CampusClue folder in File Explorer.
2. Click the address bar, type cmd, and press Enter.
   Command Prompt will open in that folder.

------------------------------------------------------------
2. COMPILE AND RUN THE PROJECT
------------------------------------------------------------

Make sure the terminal is open in the main CampusClue folder
(the folder containing README.txt and src).

For Windows, compile all Java source files:

   javac -d out src\campusclue\*.java

If compilation succeeds, run the application:

   java -cp out campusclue.CampusClueApp

The Campus Clue window should open.

For macOS/Linux, use:

   javac -d out src/campusclue/*.java
   java -cp out campusclue.CampusClueApp

The application creates a data folder and saves reports in:
   data/campus-clue.dat

------------------------------------------------------------
3. HOW TO TEST / DEMONSTRATE
------------------------------------------------------------

1. Add a LOST report:
   Item name: Scientific Calculator
   Category: Electronics
   Description: black calculator with cracked corner
   Location: Central Library
   Date: 2026-10-30
   Your name/contact: use fictional details for the demo

2. Add a FOUND report:
   Item name: Black Calculator
   Category: Electronics
   Description: calculator with cracked corner
   Location: Central Library
   Date: 2026-10-31
   Your name/contact: use fictional details for the demo

3. Click "Find possible matches".
4. Explain the score and the reasons shown by the program.
5. Select a report in the table and click "Mark selected as returned".
6. Close and reopen the program to verify that reports remain saved.

A match is only a suggestion. It is not proof that the found item belongs to a person.

------------------------------------------------------------
4. MATCHING SCORE
------------------------------------------------------------

Same category                         +35 points
Same location                         +30 points
Description keyword overlap       0 to +25 points
Dates within two days                 +10 points

Scores are capped at 100. Matches scoring 35 or more are displayed.
This is a simple rule-based heuristic, not an AI model.

------------------------------------------------------------
5. OOP CONCEPTS DEMONSTRATED
------------------------------------------------------------

Abstraction:
  Item is an abstract superclass containing common item information.

Inheritance:
  LostItem and FoundItem extend Item.

Encapsulation:
  Item fields are private and accessed through methods.

Polymorphism:
  LostItem and FoundItem override getType().

Enumeration:
  ItemStatus defines OPEN, MATCHED and RETURNED.

Collections:
  List and ArrayList store the item reports.

Exception handling:
  Invalid dates, empty fields and file errors are handled.

File handling:
  DataStore uses Java object serialization to save and load reports.

------------------------------------------------------------
6. PROJECT FILES
------------------------------------------------------------

src/campusclue/Item.java             Common abstract item class
src/campusclue/LostItem.java         Lost-item subclass
src/campusclue/FoundItem.java        Found-item subclass
src/campusclue/ItemStatus.java       Report status enum
src/campusclue/MatchResult.java      Stores a suggested match
src/campusclue/MatchEngine.java      Matching rules and score
src/campusclue/DataStore.java        Saves and loads reports
src/campusclue/CampusClueApp.java   Java Swing interface and main method
data/                                Saved application data (created automatically)

------------------------------------------------------------
7. TROUBLESHOOTING
------------------------------------------------------------

"java is not recognized" or "javac is not recognized":
  Check that the JDK is installed. Reopen the terminal. If needed, add the
  JDK's bin directory to the Windows PATH.

"error: file not found":
  Make sure the terminal is in the main CampusClue folder, not inside src
  or src\campusclue. Run the compile command from the project root.

"Could not find or load main class":
  Compile first, then run the command exactly as shown above. Confirm that
  the out folder was created and that the package name is campusclue.

Window does not open:
  Confirm that java -version works and that compilation completed without errors.

------------------------------------------------------------
8. IMPORTANT NOTES
------------------------------------------------------------

- JDK 17 is recommended. JDK 8 or later should work.
- No external libraries or database are required.
- Use fictional names and contact details during classroom demonstrations.
- Records are stored locally on the computer running the application.
- Ask your faculty whether any specific report format or additional requirements
  are compulsory before final submission.
