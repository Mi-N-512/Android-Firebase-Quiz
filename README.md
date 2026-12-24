<p align="center">
  <picture>
    <source media="(prefers-color-scheme: dark)" srcset="docs/images/banner-dark.png">
    <img src="docs/images/banner-light.png" width="820" alt="Firebase Quiz: An Android/Kotlin quiz prototype that reads questions and answer choices from Firebase Realtime Database.">
  </picture>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Android-3ddc84?logo=android&logoColor=white" alt="Android">
  <img src="https://img.shields.io/badge/Kotlin-7f52ff?logo=kotlin&logoColor=white" alt="Kotlin">
  <img src="https://img.shields.io/badge/Firebase-6e7681?logo=firebase&logoColor=white" alt="Firebase">
</p>

<p align="center">
  <a href="#see-it-in-action">See it in action</a> ·
  <a href="#main-features">Features</a> ·
  <a href="#build-and-run">Build and run</a>
</p>

An Android/Kotlin quiz prototype that reads questions and answer choices from Firebase Realtime Database.

## See it in action

<table>
  <tr>
    <td align="center" width="100%"><img src="docs/screenshots/quiz.png" width="240" alt="Quiz screen: Timer and score counters on top, then the question, four answers and the Next and Finish buttons."></td>
  </tr>
  <tr>
    <td align="center"><b>Quiz screen.</b> Timer and score counters on top, then the question, four answers and the Next and Finish buttons.</td>
  </tr>
</table>

<details>
<summary><b>About these pictures</b></summary>

- The pictures come from the real app, running on an Android emulator.
- These builds use the placeholder Firebase settings, so the pictures show the screens only. Signing in and live data need your own Firebase project. That is why no question is filled in.

</details>

## Main features

- Loads numbered questions from the `Questions` database node.
- Displays the question and four answer choices.
- Advances through the available question numbers when Next Question is pressed.
- Shows a completion toast after the final stored question.

Answer selection, correctness checking, timer behavior, score counters, and the Finish action are present in the layout but are not implemented in the current source.

## Build and run

### Expected Firebase data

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

### Firebase setup

The original Firebase configuration was excluded because it contained a project API key. Register an Android app with package name `com.world.quizgame`, configure Realtime Database and rules, download `google-services.json`, and place it in `app/`.

`app/google-services.example.json` is a non-secret structural example only.

### Run and test

Open the project in Android Studio after adding Firebase configuration, or run:

```bash
./gradlew test
```

On Windows, use `gradlew.bat test`. The sanitized source was verified successfully using a non-secret placeholder configuration.
