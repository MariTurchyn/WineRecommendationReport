# 🍷 Wine Recommendation & Manufacturer Management System

### 🎓 University Project — Department of Information Systems, University of Haifa  
**Course:** Design and Implementation of Information Systems  
**Submission Date:** January 2025  
**Authors:** Maria Abergel & Rema Naamneh  

---

## 📖 Overview

This Java-based desktop application was developed as part of a university assignment focused on **information system design and implementation** using the **Entity-Control-Boundary (ECB)** architectural pattern.  

The system enables users to **manage wines and manufacturers** and to **generate wine recommendation reports** based on user preferences such as *wine type*, *food pairing*, and *occasion*.  

The project integrates:
- GUI development with Swing  
- Database connectivity using UCanAccess  
- Dynamic report generation with JasperReports  
- Real-world data management via Microsoft Access  

---

## ✨ Key Features

### 🧾 1. Wine Recommendation Report
- Choose filters:
  - **Wine Type** — e.g., Red, White, Rosé  
  - **Food Pairing** — e.g., Seafood, Grilled Vegetables, Cheese  
  - **Occasion** — e.g., Wedding, Formal Dinner, Anniversary  
- Generate a **JasperReport** displaying wines that match the criteria  
- Filters irrelevant wines automatically  
- Outputs a clean tabular report:
- 
| Wine Name | Year | Price | Type | Food / Occasion|

---

### 🏭 2. Wine Manufacturer System
- Manage manufacturer records:
- Add / Update / Delete manufacturers  
- Display contact details (Name, Phone, Address, Email)  
- Integrated **Wines List** for each manufacturer:
- 
Name | Wine ID | Description | Production Year | Price | Sweetness Level

- Includes actions:
- **Add Wine**                                
- **Update Wine**
- **Delete Wine**
- **Add Manufacturer**
- **Delete Manufacturer**
- Import data or weekly purchase reports  
- Generate inventory reports  

---

### 🗂 3. Wine Management System
- Add, edit, and remove wine records  
- Manage attributes: type, description, year, price, sweetness, manufacturer, etc.  
- Syncs automatically with the Access database  

---

### 📊 4. JasperReports Integration
- `JasperReportEngine` compiles and fills `.jrxml` templates  
- Queries data dynamically via JDBC connection  
- Generates printable / PDF reports directly inside the app  
- Used for **Wine Recommendation Reports**  


---

## 🧩 System Architecture

The project follows the **Entity-Control-Boundary (ECB)** pattern for clear separation of layers.

### 🔹 Boundary Classes
- `InputWineDetails` — GUI form for selecting filters  
- `MainScreen` — main navigation interface  
- `ManufacturerManagerSystem` & `WineManagerSystem` — management GUIs  

### 🔹 Control Classes
- `WineRecommendationController` — orchestrates report generation  
- `ManufacturerManagement` & `WineManagement` — handle business logic and CRUD  
- `JasperReportEngine` — connects JasperReports with the database  

### 🔹 Entity Classes
`Wine`, `WineType`, `Manufacturer`, `Inventory`, `StorageLocation`, `SweetnessLevel`, `Consts`




---

## 🖥 User Interface

### Wine Manufacturer System
<img width="1134" height="954" alt="image" src="https://github.com/user-attachments/assets/0e6e1e56-ef4e-470a-a8f1-fe6bd93fcd85" />
<img width="706" height="605" alt="image" src="https://github.com/user-attachments/assets/7bcae0bc-38d2-44ce-a897-1422182d0d42" />


### 🏭 Wine Management System
<img width="941" height="833" alt="image" src="https://github.com/user-attachments/assets/d1b1790d-bb07-4332-8ef7-206c30c8c4df" />

### InputWineDetails Screen:

<img width="941" height="630" alt="image" src="https://github.com/user-attachments/assets/f4933582-0451-4d96-834e-98d524b12219" />
<img width="1919" height="1018" alt="image" src="https://github.com/user-attachments/assets/e2705d54-1ab1-4f1b-b546-63d05540db67" />
<img width="941" height="628" alt="image" src="https://github.com/user-attachments/assets/e7df0445-f904-4134-9256-82919752360e" />
<img width="1913" height="1011" alt="image" src="https://github.com/user-attachments/assets/38c95fcc-f827-4379-811f-78ab1f565cb9" />
<img width="941" height="617" alt="image" src="https://github.com/user-attachments/assets/c6e0e68a-1fdf-4780-b728-aec273d37c92" />
<img width="1919" height="1012" alt="image" src="https://github.com/user-attachments/assets/0fd0bda6-0282-4304-9015-1b1e48b9e128" />

---
## 🗺 UML & Design Diagrams

Created in **Visual Paradigm Standard**.

- **Class Diagram:** structure & relationships following ECB model  
- **Sequence Diagram:** process flow from user input to report output  
 ## Wine Recommendation Report:
### Class Diagram 
<img width="1233" height="663" alt="image" src="https://github.com/user-attachments/assets/99fdbeba-b7ad-4e48-a2ad-fb9af55d5d81" />
### Sequence Diagram
<img width="1239" height="1597" alt="image" src="https://github.com/user-attachments/assets/aaaee9f7-eeef-492f-aa8b-f2d954760ff6" />

## Wine Manufacturer  System:
### Class Diagram 
<img width="953" height="1613" alt="image" src="https://github.com/user-attachments/assets/76ab0613-9cdd-4fa6-979e-c347beb193fe" />
## ⚙️ Technologies Used

| Category | Tools & Libraries |
|-----------|------------------|
| **Language** | Java 17 |
| **IDE** | IntelliJ IDEA Community Edition |
| **Database** | Microsoft Access (.accdb) |
| **JDBC Driver** | UCanAccess 5.0.1 |
| **Reporting** | JasperReports 6.20.0, Jaspersoft Studio |
| **PDF Generation** | iText 2.1.7 |
| **Charts** | JFreeChart 1.0.19 |
| **Utilities** | Apache Commons (BeanUtils, Collections, Logging) |
| **UI Framework** | Java Swing |
| **Modeling Tool** | Visual Paradigm Standard (University of Haifa License) |

##  📁  Project Sctructure:
```bash
WineRecommendationReport/
│
├── data/
│   └── Database_ex1_2025_MariaRema.accdb
│
├── lib/                    # External libraries (UCanAccess, Jasper, etc.)
│
├── resources/
│   ├── WineReport.jrxml
│   ├── WineReport.jasper
│   ├── background2.jpg
│   └── GefenData.xml
│
├── src/
│   ├── boundary/
│   ├── control/
│   └── entity/
│
├── README.md
├── .gitignore
└── out/

```


## 💡 Notes

> 🗒 **Initial Commit Note:**  
> The project was fully implemented and tested at the university before being uploaded to GitHub.  
> Therefore, this repository contains the **final version** of the assignment, committed as a single, complete upload for documentation and academic reference.

---

## 🏁 How to Run

1. Ensure **Java 17** is installed.  
2. Clone the repository:
   ```bash
   https://github.com/MariTurchyn/WineRecommendationReport.git
   ```
3.Open the project in IntelliJ IDEA.

4.Add all JARs in /lib to the project classpath.

5.Run MainScreen.java.

6.Use the GUI to manage data or generate a report.

## 🧑‍🏫 Learning Outcomes Summary

- Developed a modular desktop system using ECB architecture
- Applied OOP principles (encapsulation, inheritance, abstraction)
- Designed relational data models in Access
- Integrated reporting tools (JasperReports) into a real application
- Practiced problem-solving, UI/UX logic, and data validation
