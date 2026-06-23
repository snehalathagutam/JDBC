package com.my.inheritance.project;

public class Plan {
/*Parent Class (Base)
🔹 Student (Parent Class)
Fields:
studentId
name
age
phoneNumber
address
aadharNumber

👉 Common details shared by all students

🔽 Child Classes (Specialized Types)
🔹 1. EngineeringStudent (extends Student)
Fields:
twelfthMarks
entranceScore (EAMCET/JEE)
preferredBranch (CSE, ECE, IT)

👉 Logic:

High cutoff required
Entrance exam important
🔹 2. MedicalStudent (extends Student)
Fields:
twelfthMarks (Biology focus)
neetScore
category (General/OBC/SC/ST)

👉 Logic:

NEET score decides admission
🔹 3. ManagementStudent (extends Student)
Fields:
graduationMarks
entranceScore (CAT/MAT)
workExperience

👉 Logic:

MBA-type admissions
🔹 4. DiplomaStudent (extends Student)
Fields:
tenthMarks
polytechnicScore
preferredCourse

👉 Logic:

Based on 10th marks
🔹 5. ArtsStudent (extends Student)
Fields:
twelfthMarks
subjectInterest (History, Literature, etc.)

👉 Logic:

Lower cutoff, simple admission
🔷 Optional Common Class (Recommended)
🔹 Admission
Fields:
admissionId
status (Approved / Rejected)
allocatedCourse
fee

👉 Used by all student types

🔗 Relationship
          Student (Parent)
               |
   ---------------------------------
   |        |        |       |      |
Engineering Medical  Mgmt   Diploma Arts
Student    Student  Student Student Student
🔥 Why This Design is Powerful

✔ Shows Inheritance clearly
✔ Each child has different eligibility logic
✔ Easy to explain in viva/exam

💡 Real Understanding

👉 All students share:

Name
Age
Phone

👉 But differ in:

Marks
Exams
Admission criteria

That’s why:

Parent = common data
Child = specific behavior

🧠 Pro Tip (Exam Line)

👉
“A single parent class ‘Student’ is extended by multiple specialized child classes to represent different admission criteria using inheritance.”*/
}
