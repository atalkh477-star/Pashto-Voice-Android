# پښتو غږ | Pashto Voice

Android offline Pashto text-to-speech app.

## Voice requirement
- Add exactly one general/default Pashto voice.
- No female/male voice selection and no extra voice packs.
- Keep the voice data separate from the APK.
- Download the voice data once; speech should work offline afterwards.
- Minimize the data download as much as practical.

## Model validation
The candidate Pashto YourTTS model is multi-speaker. Select one suitable speaker only after generating and checking a Pashto sample. Do not claim gender or voice quality without verification.
Do not ask users to download the original multi-speaker checkpoint. Convert and test an Android-compatible single-speaker model, then publish only that one voice pack.

## App identity
- Name: پښتو غږ / Pashto Voice
- Platform: Android


## Build status
Java and Kotlin compilation targets are aligned to JVM 17. GitHub Actions builds the Android debug APK on each push to the main branch.
