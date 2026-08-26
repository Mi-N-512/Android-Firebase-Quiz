# Android Firebase Quiz

An Android/Kotlin quiz prototype that reads questions and answer choices from Firebase Realtime Database.

## What it does

- Loads numbered questions from the `Questions` database node.
- Displays the question and four answer choices.
- Advances through the available question numbers when Next Question is pressed.
- Shows a completion toast after the final stored question.

Answer selection, correctness checking, timer behavior, score counters, and the Finish action are present in the layout but are not implemented in the current source.

## Expected Firebase data

Each numbered child should contain `q`, `a`, `b`, `c`, and `d` string fields:

```text
Questions
└── 1
    ├── q: "Question text"
    ├── a: "Answer A"
    ├── b: "Answer B"
    ├── c: "Answer C"
    └── d: "Answer D"
```

## Firebase setup

The original Firebase configuration was excluded because it contained a project API key. Register an Android app with package name `com.world.quizgame`, configure Realtime Database and rules, download `google-services.json`, and place it in `app/`.

`app/google-services.example.json` is a non-secret structural example only.

## Run and test

Open the project in Android Studio after adding Firebase configuration, or run:

```bash
./gradlew test
```

On Windows, use `gradlew.bat test`. The sanitized source was verified successfully using a non-secret placeholder configuration.
