# WorldConnect

WorldConnect is a Java project that helps people keep track of friends and family who live in different time zones. It uses a simple map with colored pins to show if it is a good time to call someone.

## The Problem

A lot of my friends and family live in different countries, so I end up checking different time zones pretty often. Sometimes it is hard to know if it is too early or too late to call someone. I wanted to make something simple that makes that easier.


## How It Works

The user enters a person's name and city through the graphical user interface. The program uses the Open-Meteo Geocoding API to retrieve the city's latitude, longitude and time zone.

Using the Java Date and Time API, the program calculates the person's local time and determines whether it is a good time to call. The person is then displayed as a green or red pin on the world map.

Clicking on a pin displays the person's information, local time and availability. The program also saves previously added people in a local text file so that their information is not lost when the application is closed.

### System Diagram

![System Diagram](systems%20diagram.png)

## Tech Stack

- **Language:** Java
- **Libraries:** Java Swing, AWT, java.time, java.io, java.net, java.util
- **External tools:** Git, Github, and VS Code
- **API:** Open-Meteo Geocoding API using URLConnection to retrieve coordinates and time zones
- **Data storage:** text file

## Setup Instructions

### Requirements
- Java JDK 17 or above
- Git
- Internet connection
- A computer that supports Java Swing

### Steps

1. Clone the repository and open the project folder:
   ```bash
   git clone https://github.com/Shreshthabasu7/WorldConnect.git
   cd WorldConnect
   ```

2. Compile the Java files:
   ```bash
   javac src/*.java
   ```

3. Run the application:
   ```bash
   java -cp src Main
   ```

### Example Usage

Enter a person's name and city and click "Add Contact".

**Example Input:**
- Name: Monalisa
- City: Kuwait City

**Example Output:**
- Name: Monalisa
- City: Kuwait City
- Local time: 14:30:00
- Availability: Good time to call

A green or red pin will appear on the world map depending on the person's local time. Clicking the pin displays their information.

All added people are saved locally and loaded automatically when the application is reopened.
<img width="793" height="497" alt="image" src="https://github.com/user-attachments/assets/181c0313-7d3d-4712-8a18-693f5719a034" />




## Roadmap

### MVP
- [x] Add a person with their name, location and time zone
- [x] Calculate and display each person's local time
- [x] Display people as pins on a world map
- [x] Change pin colors based on call availability
- [x] Display person details by clicking on a pin
- [x] Save and load previously added people

### V2.0 and Future Features
- [ ] Find the best time for a group call
- [ ] Add birthdays and important dates
- [ ] Send availability reminders
- [ ] Allow users to customize their availability hours

## Demo

[WorldConnect Video Walkthrough](https://youtu.be/NYv-1htrqp4)

## Author

Shreshtha Basu  
https://github.com/Shreshthabasu7
