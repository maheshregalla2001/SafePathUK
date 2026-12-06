# SafePath UK

Android app that shows UK Police crime data for any area and lets you save personal places behind a fingerprint.

Built for CIS4034-N Mobile App Development ICA, Teesside University.

## What it does

- Area detail: type a UK postcode and see the crimes recorded near it, counted by type. The last result is saved, so it still shows without internet.
- Saved places: your own list of areas, locked with the phone fingerprint or PIN. You can add your current GPS location with one tap.
- About: credits data.police.uk and the Open Government Licence v3.0.

All saved places stay on the phone. No account, no cloud.

## Tech

- Kotlin + Jetpack Compose + Material 3
- MVVM with ViewModel and StateFlow
- Navigation: androidx.navigation.compose
- Network: Retrofit + Gson (data.police.uk and postcodes.io)
- Local database: Room
- Fingerprint: androidx.biometric
- Location: Google Play Services FusedLocationProvider
- Min SDK 26 (Android 8), Target SDK 36 (Android 16)

## Run it

1. `git clone https://github.com/maheshregalla2001/SafePathUK.git`
2. Open the `SafePathUK` folder in Android Studio.
3. Let Gradle sync finish.
4. Pick an emulator and hit Run.

## Sprints

| Sprint | Status | What it adds |
|---|---|---|
| 1 | Done | Splash, home, navigation |
| 2 | Done | About screen with OGL v3.0 credit |
| 3 | Done | Saved places, fingerprint lock, GPS, Room DB |
| 4 | Done | Postcode search, live crime data, offline cache |
| 5 | Planned | Crime chart, security audit, polish |

Tags: `sprint-1`, `sprint-2`, `sprint-3`, `sprint-4`.

## Data source

Crime records come from data.police.uk and are licensed under the Open Government Licence v3.0. Postcodes are turned into coordinates by postcodes.io.

Full licence: https://www.nationalarchives.gov.uk/doc/open-government-licence/version/3/

## Author

Mahesh (S3654526)
CIS4034-N Mobile App Development, Teesside University
Tutor: Julien Cordry
