# Suitmedia Mobile Intern Test

Native Android application (Kotlin + XML Views) built for the Suitmedia Mobile Intern technical test. It covers three screens: palindrome checking, welcome/selected user display, and a paginated user list fetched from [reqres.in](https://reqres.in).

## Screenshots

### Screen 1 - Palindrome Check
| First Screen | Name Validation | Palindrome | Not Palindrome |
|---|---|---|---|
| ![First Screen](docs/screenshots/layar-pertama.png) | ![Name Required](docs/screenshots/layar-pertama-wajib-isi-nama.png) | ![Palindrome](docs/screenshots/palindrome.png) | ![Not Palindrome](docs/screenshots/not-palindrome.png) |

### Screen 2 - Welcome
| Second Screen | Selected User |
|---|---|
| ![Second Screen](docs/screenshots/layar-kedua.png) | ![Selected User](docs/screenshots/layar-kedua-user-terpilih.png) |

### Screen 3 - User List
| User List | Load Error |
|---|---|
| ![Third Screen](docs/screenshots/layar-ketiga.png) | ![Load Error](docs/screenshots/layar-ketiga-gagal.png) |

## Features

- **Screen 1 (MainActivity)**: Name and phrase inputs, *Check* button displaying `is palindrome` / `not palindrome` in a dialog, and *Next* button passing the required name to Screen 2.
- **Screen 2 (SecondActivity)**: Displays the name from Screen 1, back navigation, *Choose a User* launcher, and the selected user's full name returned via `ActivityResultContracts`.
- **Screen 3 (ThirdActivity)**: Displays users from `GET https://reqres.in/api/users` with `RecyclerView`, Glide avatars, pull-to-refresh, scroll pagination, empty/error handling, and result return to Screen 2.

## Tech Stack

- **Language & UI:** Kotlin, XML Views, ViewBinding
- **SDK:** `minSdk 23`, `targetSdk 34`, `compileSdk 36`
- **AndroidX:** AppCompat, Activity KTX, Core KTX, ConstraintLayout, RecyclerView, SwipeRefreshLayout, Material Components
- **Networking:** Retrofit 2, Gson Converter, OkHttp Logging Interceptor
- **Async:** Kotlin Coroutines
- **Image Loading:** Glide
- **Testing:** JUnit 4

> **Note:** The test brief specifies `minSdk 21` and `targetSdk 34`. This project uses `minSdk 23` due to dependency minimums and `compileSdk 36` for library compatibility, while keeping `targetSdk 34`.

## Prerequisites

- Android Studio (AGP 9.5.3, Gradle 9.6.0 via wrapper)
- JDK 11+
- Android device/emulator running API 23+
- Internet connection
- [reqres.in](https://reqres.in) API key for the `x-api-key` header

## Configuration

Add your reqres.in API key to `local.properties` at the project root (excluded from Git):

```properties
sdk.dir=/path/to/android/sdk
REQRES_API_KEY=your_api_key