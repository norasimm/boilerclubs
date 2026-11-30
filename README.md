# BoilerClubs
For Purdue students to keep track of their clubs and their meeting times.

## The Problem
It can be difficult to handle the workload/organization of events when you’re in multiple clubs at once. Club meetings can be posted across all sorts of different platforms such as Discord, GroupMe, Slack, etc. 

## How It Works (need system dieagram)
The program uses data from a text file: clubs.csv. Through the command line, the user enters numbers into the program to conduct different actions such as listing, adding, searching, deleting, or viewing the schedule. The file updates with changes made by the user.

![System diagram](diagram.png)

- Main.java: This provides the menu for the user and handles the user's interactions. It also checks for invalid input.
- Club.java: Holds the information for one club. Also has a method to check for time conflicts
- ClubStorage.java: Handles the reading and writing to the clubs.csv file
- clubs.csv: The file to hold the data. It holds one club per line following the format: name,category,day,start,end,location

## Tech Stack
- **Language:** Java (JDK 17 or newer)
- **Libraries:** Java standard library
- **Data storage:** a CSV file (clubs.csv)
- **Tools:** Git/GitHub, Visual Studio Code, Ubuntu 

## How to Use
1. Install Java 
2. Clone the repo:
    - git clone https://github.com/norasimm/boilerclubs.git
    - cd boilerclubs
3. Compile and run:
    - javac src/*.java
    - java -cp src Main

Be sure to run from the boilerclubs folder, which holds clubs.csv

### Example
```
BoilerClubs
1) List clubs    2) Add club    3) Search by category    4) Delete a club    5) Weekly schedule    6) Quit
-- 1
1. Purdue Hackers (Tech) - WEDNESDAY 19:00-21:00 @ WALC 1018
2. Purdue Outing Club (Outdoors) - TUESDAY 20:00-21:00 @ LWSN B151
3. Boiler Gold Rush Mentors (Service) - MONDAY 18:00-19:00 @ PMU East
4. Purdue Climbing Club (Sports) - THURSDAY 19:00-21:00 @ CoRec
5. Data Mine Club (Tech) - WEDNESDAY 20:00-21:00 @ Hillenbrand

BoilerClubs
1) List clubs    2) Add club    3) Search by category    4) Delete a club    5) Weekly schedule    6) Quit
-- 2
Name: CS193
Category: Tech
Day (ex. Monday): Tuesday
Start time (HH:MM, 24-hour): 17:00
End time (HH:MM, 24-hour): 17:50
Location: PHYS 112
Club added

BoilerClubs
1) List clubs    2) Add club    3) Search by category    4) Delete a club    5) Weekly schedule    6) Quit
-- 5
MONDAY:
  18:00-19:00  Boiler Gold Rush Mentors @ PMU East
TUESDAY:
  17:00-17:50  CS193 @ PHYS 112
  20:00-21:00  Purdue Outing Club @ LWSN B151
WEDNESDAY:
  19:00-21:00  Purdue Hackers @ WALC 1018
  20:00-21:00  Data Mine Club @ Hillenbrand
THURSDAY:
  19:00-21:00  Purdue Climbing Club @ CoRec
```

## Milestones
- [x] 1. GitHub and README
- [x] 2. Club data model
- [x] 3. Save and load clubs from a CSV
- [x] 4. Add and list clubs from menu
- [x] 5. Club search function
- [x] 6. Removing clubs
- [x] 7. Print a schedule function
- [x] 8. Schedule conflict function
- [x] 9. Tests
- [x] 10. Final README and video

## Demo
https://youtu.be/hwBRZUVFdcs