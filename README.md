# User Profile Registration Application

This project is an Android application designed to demonstrate the implementation of a user registration flow. It encompasses the collection of user data through various input components, the validation of that data, and the transmission of information between different Activities within the application lifecycle.

## Project Overview

The primary objective of this application is to serve as a customizable template for Android form handling. It illustrates how to manage different types of user input—text, single-choice selections, multiple-choice selections, and dropdown lists—and process that data for display in a subsequent view.

## Functional Description

The application workflow consists of two primary stages:

### 1. Data Collection (MainActivity)
The initial activity presents a comprehensive form to the user, utilizing specific UI components for different data types:
* **Text Input:** An `EditText` field captures the user's name.
* **Single Selection:** A `RadioGroup` containing `RadioButtons` enforces a single choice for gender selection (Male/Female).
* **Multiple Selection:** `CheckBox` components allow users to select multiple hobbies (e.g., Sketching, Gaming). The application logic concatenates these selections into a single string.
* **Dropdown Selection:** A `Spinner` populated via an `ArrayAdapter` allows the user to select a country from a predefined list in `strings.xml`.
* **Interaction Feedback:** An `ImageView` implementing an `OnTouchListener` provides immediate feedback (Toast message) upon user interaction.

### 2. Data Summary (Second Activity)
Upon clicking the "Submit" button, the application validates the input (checking if the name field is not empty) and constructs an `Intent`. The user's input data is attached to this Intent as extra parameters. The second activity retrieves these parameters and displays a formatted summary of the user's profile using `TextView` components.

## Technical Implementation

### Architecture
* **Language:** Java
* **Minimum SDK:** 24
* **Layouts:** Utilizes `ConstraintLayout` for responsive form design in the main activity and `LinearLayout` for the vertical arrangement of data in the summary activity.

### Customization
This project is structured to be highly modular. Developers can customize the form by:
1.  **Modifying Resources:** The `strings.xml` file contains all label text and the country list array (`countries_array`). Updating this file allows for easy localization or content changes without altering the Java code.
2.  **Extending Logic:** The `HomeActivity` serves as a placeholder for post-login or post-registration features, allowing for easy expansion of the app's navigation flow.

## Installation and Execution

1.  Clone the repository to your local development environment.
2.  Open the project directory in Android Studio.
3.  Sync the project with Gradle files to resolve dependencies.
4.  Run the application on an Android Emulator or physical device.

## License
This project is open-source.
