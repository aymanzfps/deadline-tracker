# Deadline Tracker

A simple Java desktop app that shows all of my important deadlines in one place, with how many days are left, sorted and color-coded by urgency.

## The Problem

I use a calendar app to keep track of my daily schedule, but it falls short when it comes to important deadlines: it doesn't show how many days are left or give me one table of everything that's due. Because of this, I've missed some homework assignments and had to scramble to meet deadlines for important documents like my visa and ID paperwork.

So I built an app that runs locally on my laptop alongside my calendar. I add deadlines, and it shows them in one table sorted by urgency so nothing slips through the cracks.

## How It Works

When I open the app, it loads my saved deadlines from `data/deadlines.csv` and sorts them by due date. Each row shows the task, its due date, and how many days I have left, with the earliest deadline at the top. Adding or editing a deadline sorts the list again, while deleting a row leaves the others in order. After each change, the app saves the list and refreshes the table.

`Main` starts the app. Three classes handle the deadlines and the window:

- `Deadline` stores one task's name and due date and calculates the number of days between today and that date.
- `DeadlineList` manages and sorts the list and reads and writes the CSV file.
- `DeadlineWindow` displays the Swing table and handles the Add Deadline, Edit, and Delete buttons.

![System diagram](System-Diagram.drawing.png)

The final app differs from the diagram in two ways: it saves after every change instead of only when the window closes, and it has an Edit button that I added after finishing the MVP.

## Tech Stack

| Part | What I used |
| --- | --- |
| Language | Java 25 or newer |
| GUI | Java Swing (`javax.swing`) |
| Date calculations | `LocalDate` and `ChronoUnit` |
| File I/O | `BufferedReader` and `PrintWriter` |
| Data structures and sorting | `ArrayList` and `Comparator` |
| Data storage | Local CSV file at `data/deadlines.csv` |
| External libraries | None. Everything is built into Java. |

## Setup and Running

Install JDK 25 or newer. Check your version with `java -version`.

1. Clone the repository and enter the project folder.

   ```bash
   git clone https://github.com/aymanzfps/deadline-tracker.git
   cd deadline-tracker
   ```

2. Compile the source files.

   ```bash
   javac -d out src/*.java
   ```

3. Run from the project folder so the app can find the `data` directory.

   ```bash
   java -cp out Main
   ```

You can also open the project folder in IntelliJ IDEA and run `src/Main.java`.

Adding your first deadline creates `data/deadlines.csv`. Each line stores one deadline as `name,YYYY-MM-DD`. See [the sample CSV](data/sample-deadline.csv) for an example.

## Example

![Deadline Tracker showing red, yellow, and green deadline rows](docs/screenshot.png)

**Adding a deadline.** On November 29, 2026, enter `Calc 3 homework` and `2026-12-03`, then click **Add Deadline**. The table shows `Calc 3 homework | 2026-12-03 | 4` in red. It appears above the later deadlines.

**Invalid input.** Enter `Calc 3 homework` and type `banana` in the date field. Clicking **Add Deadline** opens an error dialog with this message:

> Please enter the date as YYYY-MM-DD (e.g. 2026-12-05).

A blank name shows `Name cannot be blank`, and clicking **Edit** or **Delete** with no row selected asks you to select a deadline first. Nothing is added or changed in any of these cases.

**Damaged save file.** If `data/deadlines.csv` contains a line with no comma or a date that can't be read, the app skips that line and still loads the rest.

## Roadmap

**Version 1.0 (MVP)**

- [x] Add a deadline with a name and due date
- [x] Delete a deadline
- [x] Show days left for each deadline
- [x] Sort deadlines by urgency, most urgent first
- [x] Save and load deadlines from a CSV file
- [x] Color-code rows by days left (🔴 overdue or under 7 days, 🟡 7–29 days, 🟢 30 or more days)

**Schedule feature**

- [x] Edit an existing deadline (built on the `edit-deadline` branch and merged into `main`)

**Future (Version 2.0+)**

- [ ] Mark a deadline as done
- [ ] Add categories such as School, Visa, and ID
- [ ] Filter deadlines by category
- [ ] Track documents valid for N days from their issue date
- [ ] Add recurring deadlines such as weekly homework
- [ ] Export deadlines to an `.ics` file

## Demo

Video walkthrough: [link coming soon]
