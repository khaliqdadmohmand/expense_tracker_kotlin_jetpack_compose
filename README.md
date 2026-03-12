# Expense Tracker App - Kotlin + MVVM + Room + LiveData + Jetpack Compose

## Overview

This is a professional Android Expense Tracker App built with Kotlin, MVVM architecture, Room database, LiveData, and Jetpack Compose. The app allows users to add, view, and delete expenses while keeping track of the total expense in real-time.

**Features:**

* Add new expenses with title, amount, and date.
* Display a list of all expenses in a modern UI.
* Delete expenses.
* View total expense dynamically.
* MVVM architecture for clean and maintainable code.
* Jetpack Compose for beautiful, reactive UI.
* Room database for persistent storage.
* LiveData integration for real-time UI updates.


## Technologies Used

* Kotlin
* Jetpack Compose
* MVVM Architecture
* Room Database
* LiveData
* Android Studio

## Installation

1. Clone the repository:

   ```bash
   git clone https://github.com/khaliqdadmohmand/expense_tracker_kotlin_jetpack_compose
   ```
2. Open the project in **Android Studio**.
3. Build the project and run on an emulator or physical device.

## Usage

* Click the **floating '+' button** to add a new expense.
* Fill in the **title** and **amount** fields, then press **Add**.
* View all expenses in the list.
* Delete an expense by tapping the **trash icon** next to it.
* The total expense is displayed at the top of the screen.

## Folder Structure

```
├── data
│   ├── Expense.kt       # Expense entity
│   ├── ExpenseDao.kt    # Room DAO
│   └── ExpenseDatabase.kt # Room Database
├── repository
│   └── ExpenseRepository.kt # Repository for Room operations
├── ui
│   ├── ExpenseScreen.kt  # Main Compose UI
│   ├── ExpenseItem.kt    # Single expense card
│   └── AddExpenseDialog.kt # Dialog to add new expense
├── viewmodel
│   └── ExpenseViewModel.kt # MVVM ViewModel
└── MainActivity.kt       # App entry point
```

## Contributing

Contributions are welcome! Feel free to open an issue or submit a pull request.

## License

This project is licensed under the MIT License.

## YouTube Tutorial

Watch the full tutorial here:
[![Watch the tutorial](https://img.youtube.com/vi/eHCzGVup74o/0.jpg)](https://www.youtube.com/watch?v=eHCzGVup74o)

Or click this link to watch directly: [How to Build a Professional Expense Tracker App]([https://www.youtube.com/watch?v=eHCzGVup74o](https://www.youtube.com/watch?v=eHCzGVup74o)
