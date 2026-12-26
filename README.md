# Task Manager

A JavaFX desktop app for keeping a simple task list. Enter a description, pick a due date and time, and click Add Task. Select a task in the list and click Mark as Completed to flip it from Pending to Completed.

This is a small learning project. Tasks live in memory only, so they are gone when you close the window. There is no editing, deleting, sorting, or reminder feature.

## Build and run

You need a JDK (17 or newer) and the [JavaFX SDK](https://openjfx.io/) for your
operating system. There is no Maven or Gradle build file in this repository,
so compile and run it directly with `javac` and `java`.

Set `PATH_TO_FX` to the `lib` folder of your JavaFX SDK, then run these
commands from the root of this repository.

Windows (PowerShell):

```powershell
$env:PATH_TO_FX = "C:\path\to\javafx-sdk\lib"
javac --module-path $env:PATH_TO_FX --add-modules javafx.controls -d out TaskManagerApp\TaskManager\src\application\TaskManagerFX.java
java --module-path $env:PATH_TO_FX --add-modules javafx.controls -cp out application.TaskManagerFX
```

macOS or Linux:

```bash
export PATH_TO_FX=/path/to/javafx-sdk/lib
javac --module-path "$PATH_TO_FX" --add-modules javafx.controls -d out TaskManagerApp/TaskManager/src/application/TaskManagerFX.java
java --module-path "$PATH_TO_FX" --add-modules javafx.controls -cp out application.TaskManagerFX
```

## Project layout

- `TaskManagerApp/TaskManager/src/application/TaskManagerFX.java` - the whole app: the form, the task list, and the `Task` and `TaskList` classes.
