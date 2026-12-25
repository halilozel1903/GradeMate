# GradeMate

[![CI](https://github.com/halilozel1903/GradeMate/actions/workflows/ci.yml/badge.svg)](https://github.com/halilozel1903/GradeMate/actions/workflows/ci.yml)

A grade calculator in Jetpack Compose. Enter a midterm and a final grade, choose how much the midterm counts, and get the average with its letter grade.

| Result | Input check |
| :---: | :---: |
| <img src="docs/screenshots/result.png" width="220" alt="Result"> | <img src="docs/screenshots/error.png" width="220" alt="Input check"> |

## Grading scale

| Average | Grade |
| --- | --- |
| 90 to 100 | AA |
| 85 to 89.99 | BA |
| 80 to 84.99 | BB |
| 70 to 79.99 | CB |
| 60 to 69.99 | CC |
| 50 to 59.99 | DC |
| 40 to 49.99 | DD |
| Below 40 | FF |

The scale is the `LetterGrade` enum in [`Grade.kt`](app/src/main/java/com/halil/ozel/grademate/Grade.kt). Schools use different limits, so change it there if yours does. The average is kept in whole hundredths, because with `Float` two grades of 100 could add up to slightly more than 100.

## Run it

Open the project in a current Android Studio and run the `app` configuration, or build it from the command line with JDK 21:

```bash
git clone https://github.com/halilozel1903/GradeMate.git
cd GradeMate
./gradlew installDebug
```

The app needs Android 8.0 (API 26) or newer. `./gradlew testDebugUnitTest` runs the unit tests.
