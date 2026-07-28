# Implementation Plan - Fix Unresolved Reference and Build Errors

The project fails to build due to a missing `txtTotal` ID in the layout and several other issues in `MainActivity.kt`, including missing imports and type mismatches.

## Proposed Changes

### [Layout]

#### [MODIFY] [activity_main.xml](file:///C:/Users/chauk/IMADSUPPEXAM/PartyPrepApp/app/src/main/res/layout/activity_main.xml)
- Add a `TextView` with `android:id="@+id/txtTotal"` to display the total count.
- Change `edtItem`, `edtCategory`, `edtQuantity`, and `edtComments` from `TextView` to `EditText` so users can input data.
- Adjust the layout to ensure all elements are visible and properly constrained.

### [Code]

#### [MODIFY] [MainActivity.kt](file:///C:/Users/chauk/IMADSUPPEXAM/PartyPrepApp/app/src/main/java/com/example/partyprepapp/MainActivity.kt)
- Add missing imports: `android.widget.Button` and `android.widget.EditText`.
- Update `findViewById` calls to use `EditText` for input fields.
- Move the `calculateTotal` function outside of `onCreate` to be a member function for better visibility and structure.
- Fix the `quantities.add()` call to convert the input string to an `Int`.
- Update `Intent` extras for `quantities` and `comments` to match their types (e.g., `putIntegerArrayListExtra` for quantities).

## Verification Plan

### Automated Tests
- Run `./gradlew :app:assembleDebug` to verify the build completes successfully.

### Manual Verification
- Deploy the app to a device/emulator.
- Add a few items and verify the total count updates correctly.
- Click "View" and ensure it navigates to the detailed activity (even if it's currently blank).
