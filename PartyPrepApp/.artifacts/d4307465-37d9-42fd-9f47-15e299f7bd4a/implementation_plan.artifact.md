# Implementation Plan - Fix Build Errors in PartyPrepApp

The project has multiple build errors, primarily centered around `MainActivity.kt` and `activity_main.xml`. The main issue reported by the user is the unresolved reference `txtTotal`.

## User Review Required

> [!IMPORTANT]
> I will be changing the input fields in `activity_main.xml` from `TextView` to `EditText` because the code attempts to use `.clear()` and expects user input.
> I will also be adding a missing `TextView` for `txtTotal`.

## Proposed Changes

### [Component: UI Layout]

#### [MODIFY] [activity_main.xml](file:///C:/Users/chauk/IMADSUPPEXAM/PartyPrepApp/app/src/main/res/layout/activity_main.xml)
- Change `edtItem`, `edtCategory`, `edtQuantity`, `edtComments` from `TextView` to `EditText`.
- Add a `TextView` with id `txtTotal` to display the total quantity.

### [Component: App Logic]

#### [MODIFY] [MainActivity.kt](file:///C:/Users/chauk/IMADSUPPEXAM/PartyPrepApp/app/src/main/java/com/example/partyprepapp/MainActivity.kt)
- Add missing imports: `android.widget.Button`, `android.widget.EditText`.
- Update `findViewById` calls to use `EditText` for the input fields.
- Fix `quantities.add(...)` to convert string input to `Int`.
- Move `calculateTotal` function declaration to the class level (outside `onCreate`) to ensure it's visible.
- Use `putIntegerArrayListExtra` for the `quantities` list in the intent.

## Verification Plan

### Automated Tests
- Run `./gradlew :app:compileDebugKotlin` to verify the project builds without errors.

### Manual Verification
- The user can deploy the app to see the UI changes and verify that adding items updates the total.
