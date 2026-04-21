========================================================================
PROJECT TITLE:    Furzefield Leisure Centre Booking System
========================================================================

PURPOSE OF PROJECT:
    A self-contained Java application for managing group exercise lesson
    bookings at the Furzefield Leisure Centre (FLC). Members can view
    the timetable, book and change lessons, and submit post-lesson
    reviews with ratings. End-of-period reports show attendance, average
    ratings, and highest-income exercise type.

VERSION:          1.0
DATE:             April 2026

MODULE:           7COM1025 - Programming for Software Engineers
                  University of Hertfordshire

AUTHOR:           Sai Veerendra Patibandla

========================================================================
HOW TO RUN THIS PROJECT:
========================================================================

  Option A - Executable JAR (no IDE needed):
    java -jar FurzefieldBookingSystem.jar

  Option B - BlueJ:
    Open this folder in BlueJ, then right-click Runner and call main().

  Option C - Command line (compile from source):
    javac *.java
    java Runner

========================================================================
PROJECT STRUCTURE:
========================================================================

  Source files (src):
    LeisureCentre.java          - Core controller and data store
    Member.java                 - Member entity
    ExerciseType.java           - Exercise type with fixed price
    Lesson.java                 - Scheduled lesson slot
    Booking.java                - Links a member to a lesson
    Review.java                 - Member rating and comment
    ReportGenerator.java        - Generates attendance and income reports
    Runner.java                 - Application entry point
    TimeSlot.java               - Enum: MORNING, AFTERNOON, EVENING
    DayOfWeekSlot.java          - Enum: SATURDAY, SUNDAY
    BookingStatus.java          - Enum: BOOKED, CHANGED, CANCELLED

  Test files:
    LeisureCentreJUnitTest.java - JUnit 5 test suite (19 tests)
    LeisureCentreTest.java      - Manual test runner

========================================================================
KEY FEATURES:
========================================================================

  - View timetable by day (Saturday / Sunday)
  - View timetable by exercise type
  - Book a lesson (capacity and time-conflict checks enforced)
  - Change an existing booking
  - Submit a review with rating 1-5 after attending a lesson
  - Report 1: Members per lesson and average rating across 8 weekends
  - Report 2: Highest income exercise type across all sessions

========================================================================
SAMPLE DATA:
========================================================================

  5 exercise types  : Yoga (12), Zumba (10), Aquacise (15),
                      Box Fit (14), Body Blitz (13)
  10 members        : M01 Asha Patel ... M10 Jade Lewis
  48 lessons        : 8 weekends x 2 days x 3 time slots
  20+ reviews       : Ratings 1-5 distributed across first 20 lessons

========================================================================
