# ☕ Java Scenario-Based Design

A collection of real-world, scenario-based Java applications built to practice **Object-Oriented Programming (OOP)**, data structures, the **Java Collections Framework**, and clean modular software design.

---

## 📂 Included Scenarios

| Module | Domain | Description |
| :--- | :--- | :--- |
| 🎓 **`Employee_Certification_Management_System`** | HR & Compliance | Tracks employee profiles, earned certifications, validity/renewal statuses, and qualification records. |
| 🚌 **`Passenger_Payment_Tracker`** | Transit & Billing | Manages passenger fare transactions, payment statuses, and travel billing records. |
| 📊 **`Program_Popularity_Tracker`** | Analytics & Engagement | Monitors program enrollment and usage metrics to rank and evaluate popularity trends. |

---

## ✨ Key Concepts Demonstrated

- 🧩 **Object-Oriented Principles:** Encapsulation, abstraction, modular class design, and domain modeling
- 🗂️ **Java Collections Framework:** Efficient lookups, grouping, sorting, and filtering using `List`, `Map`, and `Set`
- ⚙️ **Business Rule Implementation:** Validation, status tracking, and aggregation logic tailored to real-world workflows
- 🏗️ **Clean Separation of Concerns:** Self-contained packages for each scenario under `src/`

---

## 🌳 Project Structure

```text
java-scenario-based-design/
├── src/
│   ├── Employee_Certification_Management_System/
│   ├── Passenger_Payment_Tracker/
│   └── Program_Popularity_Tracker/
├── .gitignore
└── README.md
```

---

## 🛠️ Tech Stack & Prerequisites

- **Language:** Java (JDK 17 or higher)
- **IDE:** IntelliJ IDEA (or any Java-compatible IDE / CLI)

---

## 🚀 Getting Started

1. **Clone the repository:**
   ```bash
   git clone [https://github.com/iamHaneef/java-scenario-based-design.git](https://github.com/iamHaneef/java-scenario-based-design.git)
   cd java-scenario-based-design
   ```

2. **Compile and run any scenario:**
    - **Using IntelliJ IDEA:** Open the project folder and run the main driver class inside `Employee_Certification_Management_System`, `Passenger_Payment_Tracker`, or `Program_Popularity_Tracker`.
    - **Using Terminal / CLI:**
      ```bash
      javac -d out src/<ScenarioFolder>/*.java
      java -cp out <ScenarioFolder>.<MainClassName>
      ```

---

## 🤝 Contributing

Contributions, new scenario ideas, and improvements are welcome! Feel free to fork the repository and submit a pull request.

---

## 📄 License

This project is open-source and available for learning and reference.