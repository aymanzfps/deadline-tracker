# Deadline Tracker

A simple Java desktop app that shows all of my important deadlines in one place, with how many days are left, sorted and color-coded by urgency.

## Project Goal

I use a calendar app to keep track of my daily schedule, but it falls short when it comes to important deadlines: it doesn't show how many days are left or give me one table of everything that's due. Because of this, I've missed some Calc homework assignments and had to scramble to meet deadlines for important documents like my visa and ID paperwork.

So this will be an app that runs locally on my laptop and supplements my calendar app. I add deadlines, and it shows them in a table sorted by urgency so nothing slips through the cracks.

## MVP Scope (Version 1.0)

- Add a deadline (name and due date)
- Delete a deadline
- Show days left for each deadline
- Sort deadlines by urgency (most urgent first)
- Save and load deadlines from a CSV file
- Color-code by urgency
  - 🔴 Red: less than 7 days left (or overdue)
  - 🟡 Yellow: less than 30 days left
  - 🟢 Green: 30+ days left
 
## Tech Stack

- **Language:** Java
- **GUI:** Java Swing (`javax.swing`)
- **Date calculations:** `java.time.LocalDate`, `java.time.temporal.ChronoUnit`
- **File I/O:** `java.io` (`BufferedReader`, `PrintWriter`)
- **Data structures & sorting:** `java.util` (`ArrayList`, `Collections`, `Comparator`)
- **Data storage:** CSV file (`data/deadlines.csv`)
- **Data source:** None, deadlines are entered by the user
- **External libraries:** None, everything is built into Java

## Future Plans (Version 2.0+)

- Edit an existing deadline
- Mark a deadline as done
- Categories (School, Visa, ID, …)
- Filter deadlines by category
- "Valid for N days" documents (issue date + N days, e.g. proof of residency valid for 60 days)
- Recurring deadlines (e.g. weekly homework)
- Export deadlines to a `.ics` file to import into a calendar app
