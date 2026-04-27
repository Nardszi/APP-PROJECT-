# TaskFlow Pro

An advanced Android task manager app built with Kotlin, MVVM architecture, and Material Design 3.

## Screenshots

| Add / Edit Task | Settings (Dark) | Completed Tab (Dark) | Navigation Drawer |
|---|---|---|---|
| ![Add/Edit Task](screenshots/screenshot_add_edit.png) | ![Settings](screenshots/screenshot_settings_dark.png) | ![Completed](screenshots/screenshot_completed_dark.png) | ![Drawer](screenshots/screenshot_drawer_dark.png) |

## Features

- **Navigation Drawer** — slide-out panel for quick access to task categories and settings
- **Bottom Navigation Bar** — persistent bar for Home, Add Task, and Settings
- **TabLayout + ViewPager2** — swipeable tabs for All, Completed, and Pending tasks
- **Full CRUD** — create, read, update, and delete tasks
- **Completion Toggle** — mark tasks done directly from the list with strikethrough styling
- **Dark Mode** — toggle via Settings, persisted across app restarts
- **Material Design 3** — consistent theming with light and dark palettes

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Kotlin |
| Architecture | MVVM |
| Navigation | Jetpack Navigation Component + Safe Args |
| Database | Room (KSP) |
| UI State | LiveData + ViewModel |
| UI Components | Material Design 3, ViewPager2, RecyclerView, CardView |
| Async | Kotlin Coroutines |
| Preferences | SharedPreferences |
| Testing | Kotest (property-based) |

## Project Structure

```
app/src/main/java/com/example/taskflowpro/
├── MainActivity.kt
├── data/
│   ├── Task.kt              # Room entity
│   ├── TaskDao.kt           # DAO interface
│   ├── TaskDatabase.kt      # Room database singleton
│   └── TaskRepository.kt    # Repository abstraction
├── viewmodel/
│   └── TaskViewModel.kt     # Shared ViewModel
└── ui/
    ├── home/
    │   └── HomeFragment.kt  # TabLayout + ViewPager2 host
    ├── tasklist/
    │   ├── TaskListFragment.kt
    │   └── TaskAdapter.kt
    ├── taskdetail/
    │   └── TaskDetailFragment.kt
    ├── addedit/
    │   └── AddEditFragment.kt
    └── settings/
        └── SettingsFragment.kt
```

## Getting Started

### Prerequisites

- Android Studio Hedgehog (2023.1.1) or later
- Android SDK 34
- JDK 8+

### Running the App

1. Clone or download the project
2. Open in Android Studio — **File → Open** → select the project folder
3. Wait for Gradle sync to complete (downloads dependencies and generates Safe Args classes)
4. Connect a device or start an emulator (API 24+)
5. Click **Run** or press `Shift+F10`

### Build from CLI

After opening in Android Studio once (to generate the Gradle wrapper):

```bash
./gradlew assembleDebug
```

## Architecture

```
UI Layer (Fragments)
      ↕  observe / call
ViewModel (TaskViewModel)
      ↕  read / write
Repository (TaskRepository)
      ↕
Room Database (TaskDao)
```

All fragments share a single `TaskViewModel` scoped to `MainActivity`. LiveData streams keep the UI in sync automatically.

## Navigation Graph

```
homeFragment (start)
  ├── → taskDetailFragment  (action_home_to_detail, arg: taskId)
  └── → addEditFragment     (action_home_to_addedit, arg: taskId = -1)

taskDetailFragment
  └── → addEditFragment     (action_detail_to_addedit, arg: taskId)

settingsFragment            (top-level, no outgoing actions)
```

> `TaskListFragment` lives inside `ViewPager2` and is **not** a nav graph destination.

## Requirements

- minSdk: **24** (Android 7.0)
- targetSdk: **34** (Android 14)
- compileSdk: **34**
