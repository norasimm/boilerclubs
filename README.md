# boilerclubs
## Problem
It can be difficult to handle the workload/organization of events when you’re in multiple clubs at once. Club meetings can be posted across all sorts of different platforms such as Discord, GroupMe, Slack, etc. 

## Plan
I'm going to build a Java terminal app for Purdue students that are in multiple clubs or choosing between clubs to join. You can search for clubs, sort by category, mark clubs that you’re active in, and print a weekly schedule. It also alerts you when club meetings overlap.

I'm going to use Java with no external libraries and store information and data in a CSV file. Java with no external libraries allows it to run anywhere with a JDK. CSV files are used so that they remain easy to read and edit by hand.

## How It Works / The Logic
File for the data: clubs.csv
- One club per line following this format: name,category,day,start,end,location
File for club objects: club.java
- Holds information about each individual club
  - Name, category, location, meeting times
- toString, overlaps,
Writing and reading the data file (club.csv): ClubStorage.java
- load() method: reads the file text and stores the information inside the program in Java
  - Turns each line into a club object and returns it all in an ArrayList
- save() method: takes the program’s Java info and puts it into readable text in the csv
  - Overwrites the entire file
Actual program/menu: main.java
- Uses clubstorage.java to create and print club objects
- List clubs, add club, search by category, delete a club, weekly schedule, quit

## Milestones
- [x] 1. GitHub and README
- [x] 2. Club data model
- [x] 3. Save and load clubs from a CSV
- [x] 4. Add and list clubs from menu
- [x] 5. Club search function
- [x] 6. Removing clubs
- [ ] 7. Print a schedule function
- [ ] 8. Schedule conflict function
- [ ] 9. Tests
- [ ] 10. Final README and video