# SafePath UK

An Android app that shows real UK Police crime data for any area. Type a postcode, see a chart of the crimes near it, and keep your own places behind a fingerprint lock.

Built for the CIS4034-N Mobile App Development ICA at Teesside University.

## Screenshots

| Home | Crime chart | Saved places |
|:---:|:---:|:---:|
| <img src="screenshots/02_home.png" width="230"> | <img src="screenshots/03_area_chart.png" width="230"> | <img src="screenshots/05_saved_places.png" width="230"> |

| Locked | Offline | About |
|:---:|:---:|:---:|
| <img src="screenshots/04_locked.png" width="230"> | <img src="screenshots/06_offline.png" width="230"> | <img src="screenshots/07_about.png" width="230"> |

## What it does

- **Search by postcode.** Type a UK postcode and get the crimes recorded near it.
- **Crime chart.** The crimes are counted by type and drawn as a bar chart, biggest first.
- **Works offline.** The last result for each search is saved on the phone and shown when there is no internet.
- **Saved places.** Add your current GPS location with one tap. Tap a saved place to see the crimes near it.
- **Fingerprint lock.** The saved places list stays hidden until your fingerprint or PIN is accepted.
- **About.** Credits data.police.uk and the Open Government Licence v3.0, and explains each permission.

Saved places stay on the phone. There is no account and no cloud.

## How it works

1. The postcode is checked on the phone first.
2. postcodes.io turns the postcode into a latitude and longitude.
3. data.police.uk returns the street crimes near that point.
4. The app saves the result in a Room database and draws the chart.
5. With no internet, the app reads the saved result instead.

## Tech

| Area | What is used |
|---|---|
| Language | Kotlin |
| UI | Jetpack Compose, Material 3, Canvas for the chart |
| Pattern | MVVM with ViewModel and StateFlow |
| Navigation | Navigation Compose |
| Network | Retrofit and Gson |
| Database | Room |
| Lock | AndroidX Biometric |
| Location | Google Play Services FusedLocationProvider |
| Android | Min SDK 26 (Android 8), Target SDK 36 (Android 16) |

## Project layout

All code is under `app/src/main/java/uk/ac/tees/mad/s3654526/`.

| Folder | What is inside |
|---|---|
| `data` | Retrofit API, Room database, postcode and counting rules |
| `navigation` | Routes and the NavHost |
| `ui/splash`, `ui/home`, `ui/about` | The simple screens |
| `ui/areadetail` | Postcode search, ViewModel and the crime chart |
| `ui/saved` | Saved places, fingerprint lock and GPS |
| `ui/theme` | Colours and type |

## Run it

1. Clone the repo.
   ```
   git clone https://github.com/maheshregalla2001/SafePathUK.git
   ```
2. Open the `SafePathUK` folder in Android Studio.
3. Wait for the Gradle sync to finish.
4. Pick an emulator or a phone and press Run.

To try Saved places, the emulator or phone needs a screen lock (PIN or fingerprint) and location turned on.

No API key is needed.

## Test it

Run the unit tests from a terminal in the project folder:

```
./gradlew testDebugUnitTest
```

The tests cover the postcode check, the crime counting and the category names.

Every screen was also tested by hand on an Android 16 emulator:

| Test | Result |
|---|---|
| Splash opens Home | Pass |
| Search `TS1 3BA` | Chart of crimes shown |
| Search `ZZ99` | "That does not look like a UK postcode." |
| Search `ZZ99 9ZZ` | "Postcode not found. Check it and try again." |
| Same search with internet off | Saved result shown with an offline note |
| New search with internet off | "No internet" message |
| Saved places, cancel the lock | List stays hidden |
| Saved places, correct PIN | List opens |
| Add my current location | Place saved |
| Tap a saved place | Crimes near it shown |
| Delete a place | Place removed |
| Rotate the phone | Screen and data stay |
| About, version | Shows 1.0.0 |

## Security

- HTTPS only. Cleartext traffic is turned off.
- No API keys, passwords or tokens in the code.
- The postcode is checked on the phone before it is sent.
- Only a postcode, or a latitude and longitude, is ever sent. No name and no device ID.
- Saved places are behind the phone's fingerprint or PIN.
- App backup is turned off, so saved places are not copied to the cloud.

Known limits: the local database is not encrypted (it relies on the Android app sandbox), and code shrinking is off.

## Sprints

| Sprint | What it added | Tag |
|---|---|---|
| 1 | Splash, home, navigation | `sprint-1` |
| 2 | About screen with the OGL v3.0 credit | `sprint-2` |
| 3 | Saved places, fingerprint lock, GPS, Room database | `sprint-3` |
| 4 | Postcode search, live crime data, offline cache | `sprint-4` |
| 5 | Crime chart, crimes for a saved place, postcode check, tests | `sprint-5` |

## Data source

Crime records come from [data.police.uk](https://data.police.uk) and are licensed under the [Open Government Licence v3.0](https://www.nationalarchives.gov.uk/doc/open-government-licence/version/3/).

Postcodes are turned into coordinates by [postcodes.io](https://postcodes.io).

## Author

Mahesh (S3654526)

CIS4034-N Mobile App Development, Teesside University

Tutor: Julien Cordry
