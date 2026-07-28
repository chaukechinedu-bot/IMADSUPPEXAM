# Fix Unresolved Reference 'txtTotal' and Runtime Issues

The user is experiencing a build error `Unresolved reference 'txtTotal'` in `MainActivity.kt`. Investigation reveals that the `TextView` with ID `txtTotal` is missing from `activity_main.xml`. Additionally, several other issues were identified that will cause runtime crashes or further build errors.

## Proposed Changes

### [Layouts]

#### [MODIFY] [activity_main.xml](file:///C:/Users/chauk/IMADSUPPEXAM/PartyPrepApp/app/src/main/res/layout/activity_main.xml)
- Add a `TextView` with `android:id="@+id/txtTotal"` to display the total items count.
- Change input fields (`edtItem`, `edtCategory`, `edtQuantity`, `edtComments`) from `TextView` to `EditText` to allow user input and avoid `ClassCastException` in `MainActivity`.

### [App Logic]

#### [MODIFY] [MainActivity.kt](file:///C:/Users/chauk/IMADSUPPEXAM/PartyPrepApp/app/src/main/java/com/example/partyprepapp/MainActivity.kt)
- Fix the intent extra for `quantities`. Since `quantities` is an `ArrayList<Int>`, `putIntegerArrayListExtra` should be used instead of `putStringArrayListExtra`.

#### [MODIFY] [DetailedActivity.kt](file:///C:/Users/chauk/IMADSUPPEXAM/PartyPrepApp/app/src/main/java/com/example/partyprepapp/DetailedActivity.kt)
- Update intent extra retrieval to match `MainActivity`:
    - Use `getStringArrayListExtra` for `names`, `categories`, and `comments`.
    - Use `getIntegerArrayListExtra` for `quantities`.
- Update the display logic to iterate over the `ArrayList`s correctly.

## Verification Plan

### Automated Tests
- Run `./gradlew :app:assembleDebug` to ensure the project builds successfully.

### Manual Verification
- Deploy the app to a device/emulator.
- Add items and verify the "Total Items" updates.
- Click "View" and verify that the `DetailedActivity` displays all added items correctly.
