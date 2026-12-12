# 📋 Menu-Driven Attendance Management System (Java)

A lightweight, **menu-driven Attendance Management System** developed in Java. Built using `HashMap` for constant-time record lookups and custom exception handling for robust input validation, the application tracks attendance records against customizable minimum percentage thresholds through an interactive console menu.

---

## ✨ Key Features

- 🧭 **Interactive Menu-Driven Interface:** Clean, loop-based 7-option CLI menu for seamless navigation across all operations.
- 🗂️ **Full CRUD Operations:** Add, view, search, update, and delete student or employee attendance records using unique IDs.
- 🎯 **Custom Attendance Thresholds:** Set and modify individual minimum attendance percentage limits (`minRequiredPercent`) per record.
- 🚨 **Automated Eligibility Alerts:** Dynamically calculates attendance percentages and flags records as `ELIGIBLE` or `SHORTAGE WARNING`.
- 🔍 **Department / Subject Filtering:** Quickly filter and display all records belonging to a specific department or subject.
- 🛡️ **Input Validation & Custom Exceptions:** Handles invalid IDs, duplicate entries, out-of-range attendance figures, malformed text inputs, and type mismatches gracefully without crashing.

---

## 📁 Project Structure

```text
program9/
└── AttendanceManagementSystem.java
