# 3rd-PRD - CampusTrack Student Semester Report System

CampusTrack is a Java-based Student Semester Reporting application that processes student academic performance, attendance, assignment scores, and fee details to generate comprehensive semester clearance reports and recommendations.

## Project Structure
```
3rd-PRD/
├── README.md
├── src/
│   └── Main.java
├── pseudocode/
│   └── pseudocode.txt
└── output/
    ├── test-case-1.txt
    ├── test-case-2.txt
    ├── test-case-3.txt
    └── test-case-4.txt
```

## Features
- **Student Details Validation**: Input validation for Age (15-35) and Semester (1-8).
- **Course Selection**: Choice between B.E/B.Tech, BCA, and MCA with pre-defined fee structures.
- **Academic Assessment**: Calculates overall percentage, grade (A+, A, B, C, D, F), and pass/fail status (minimum 40 marks per subject).
- **Attendance Tracking**: Calculates attendance percentage and flags shortage (<75%).
- **Assignment Scoring**: Dynamic assignment entry with stop condition (`-1`) and average threshold validation.
- **Scholarship & Fee Management**: Automatic scholarship calculation based on academic percentage and fee balance status.
- **Final Clearance & Recommendations**: Summary of semester clearance status and actionable recommendations for improvement.

## How to Run
```bash
javac -encoding UTF-8 src/Main.java
java -cp src Main
```
