# Party Prep Tracker 



## Project Overview

Party Prep Tracker is an Android application developed in **Kotlin** using **Android Studio**.

The purpose of the app is to help users create and organize a shopping list for a party. Users can add items, categorize them, enter quantities, and include comments for each item.

The application demonstrates the use of:
- Parallel arrays
- Loops
- User input
- Multiple screens (Activities)
- Screen navigation
- Basic error handling

---

## Features

- Splash Screen displayed for 3 seconds
- Add new party items
- Enter:
  - Item Name
  - Category
  - Quantity
  - Comments
- View the total number of items
- Display all party items on a detailed screen
- Navigate back to the main screen
- Basic input validation to prevent empty fields

---

## Technologies Used

- Android Studio
- Kotlin
- XML Layouts
- Android SDK

---

## Screens

### Splash Screen
- Displays the Party Prep Tracker logo and title.
- Automatically opens the Main Screen after 3 seconds.

### Main Screen
- Allows the user to add new party items.
- Displays the total quantity of items using a loop.
- Contains a button to view all items.

### Detailed View Screen
- Displays every item with:
  - Name
  - Category
  - Quantity
  - Comments
- Includes a Back button to return to the Main Screen.

---

## Data Storage

The application uses **parallel ArrayLists** to store information.

```kotlin
itemNames
categories
quantities
comments
```

Each index represents one party item.

Example:

| Item | Category | Quantity | Comment |
|------|----------|----------|---------|
| Paper Cups | Supplies | 50 | Red ones |
| Soda Bottles | Beverages | 10 | Cola and Orange |
| Potato Chips | Snacks | 5 | Large bags |

---

## How the App Works

1. The Splash Screen loads.
2. The Main Screen opens.
3. The user enters party item information.
4. Press **Add Item** to save the item.
5. The total quantity is updated using a loop.
6. Press **View Items** to see the detailed shopping list.
7. Press **Back** to return to the Main Screen.


## Error Handling

The application checks that all input fields have been completed before adding an item.

If a field is empty, the app displays a Toast message asking the user to complete all fields.



## Author
# Gezani Chauke

## AI Disclosure:

#Title: Chat GPT
 Portions of this assignment were developed with the assistance of OpenAI's ChatGPT (GPT-5.5). The AI tool was used to generate code examples, explain Kotlin programming concepts, and improve documentation
#purpose:Used for brainstorming

#Date: 28 july 2026


Harvard Reference

OpenAI. (2026) ChatGPT (GPT-5.5) [Large language model]. Available at: https://chatgpt.com/ (Accessed: 28 July 2026).

Harvard Reference

OpenAI. (2026) ChatGPT (GPT-5.5) [Large language model]. Available at: https://chatgpt.com/ (Accessed: 28 July 2026).
