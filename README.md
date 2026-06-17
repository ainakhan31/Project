Semester Project Report
Gym Management System
Software Construction and Development

Introduction:
The Gym Management System is a desktop-based Java Swing application developed for managing gym member records. It provides a graphical interface for registering members, logging in with a membership number and password, viewing member information on a dashboard, searching records, updating member details, and deleting members when required.
The system uses Core Java concepts such as classes, encapsulation, collections, exception handling, validation, and GUI event handling. Member data is stored in memory using an ArrayList through the GymManager service class, which is suitable for the semester project scope.

Objectives:
To replace manual or spreadsheet-based gym member handling with a simple digital system.
To register members with automatically generated membership numbers.
To provide member login using membership number and password.
To allow searching, updating, and deleting member records through separate GUI screens.
To validate user input such as required fields, age, phone number, password, and fee amounts.
To calculate gym fees by combining monthly fee and cardio fee.
To apply object-oriented programming concepts in a practical Java Swing application.

Project Overview:
The completed project is organized into model, service, utility, and user-interface classes. The Member class stores member attributes, GymManager performs member operations, ValidationUtil checks input correctness, FeeCalculator calculates fee totals and balances, and the Swing panels provide the screens used by the user.
Main implemented modules:
Registration: collects member details, validates the form, calculates fee information, and creates an automatic membership number.
Login: authenticates the member using membership number and password.
Dashboard: displays membership number, personal details, joining date, and fee/payment information.
Search Members: searches by membership number or member name and displays results in a table.
Update Member: loads an existing record and saves edited contact, password, and fee details.
Delete Member: finds an existing member and removes the record after confirmation.
