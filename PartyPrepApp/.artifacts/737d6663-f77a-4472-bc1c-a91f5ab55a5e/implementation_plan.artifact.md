# Implementation Plan - Fix Unresolved Reference 'txtTotal' and Build Errors

The goal is to fix the build error `Unresolved reference 'txtTotal'` in `MainActivity.kt` and resolve other potential build and runtime issues discovered during research.

## Proposed Changes

### [Layouts]

#### [MODIFY] [activity_main.xml](file:///C:/Users/chauk/IMADSUPPEXAM/PartyPrepApp/app/src/main/res/layout/activity_main.xml)
- Add a `TextView` with `android:id="@+id/txtTotal"` to display the total count of items.
- Change `edtItem`, `edtCategory`, `edtQuantity`, and `edtComments` from `TextView` to `EditText` to allow user input and support the `.text.clear()` method used in the code.
- Improve constraints to ensure views are visible and properly aligned.

### [Activities]

#### [MODIFY] [MainActivity.kt](file:///C:/Users/chauk/IMADSUPPEXAM/PartyPrepApp/app/src/main/java/com/example/partyprepapp/MainActivity.kt)
- Add missing imports: `android.widget.Button` and `android.widget.EditText`.
- Update `findViewById` calls to use `EditText` for input fields.
- Fix type mismatch when adding to `quantities` list: convert the input string to an integer.
- Fix the `Intent` extras: use `putIntegerArrayListExtra` for the `quantities` list.

## Verification Plan

### Automated Tests
- Run `./gradlew :app:assembleDebug` to ensure the project builds successfully.

### Manual Verification
- Deploy the app to a device or emulator.
- Add an item and verify the "Total Items" count updates.
- Click "View" and ensure it navigates to the next screen (though it's currently empty).
