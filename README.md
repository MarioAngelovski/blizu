# Близу — „Тука сме за Вас.“

Апликација за поддршка на пациенти/постари лица и нивните негуватели, изработена во рамките на предметот
**Мобилни платформи и програмирање** на ФИНКИ, УКИМ. Апликацијата е заедничка за седум тимови: секој тим
изработува свој модул, а сите го користат истиот дизајн систем (`core/designsystem`) и истите верзии на зависностите.

## Автор

**Марио Ангеловски (Mario Angelovski)**, индекс **231207**

## Гранка `week1` — што содржи

| # | Барање | Каде |
| --- | --- | --- |
| 1 | Автор (име и индекс) | овој README |
| 2 | Основен Android Studio проект (Kotlin, Jetpack Compose) | [`android/`](android/) |
| 3 | Дизајн систем + Splash screen | [`android/core/designsystem`](android/core/designsystem), системски splash (`core-splashscreen`) + `FinkiSplashScreen` |
| 4 | Дизајни на екраните (≥ 50 %) | [`designs/`](designs/) |
| 5 | Порамнети зависности | [`android/gradle/libs.versions.toml`](android/gradle/libs.versions.toml) |
| 6 | Најава / регистрација | Firebase Authentication (е-пошта и лозинка) |

## Структура на проектот

```
android/
├── app/                                  # апликацијата
│   └── src/main/java/mk/ukim/finki/blizu/
│       ├── BlizuApplication.kt           # го креира AppContainer
│       ├── MainActivity.kt               # splash → навигација
│       ├── di/AppContainer.kt            # рачно вбризгување на зависности
│       ├── domain/                       # чист Kotlin, без Android/Firebase
│       │   ├── model/User.kt
│       │   ├── repository/AuthRepository.kt
│       │   └── validation/AuthValidator.kt
│       ├── data/repository/              # имплементации (Firebase)
│       │   ├── FirebaseAuthRepository.kt
│       │   └── UnconfiguredAuthRepository.kt
│       └── ui/                           # Compose екрани + ViewModel-и (MVVM)
│           ├── MainViewModel.kt
│           ├── navigation/BlizuNavHost.kt
│           ├── auth/login/ · auth/register/ · auth/components/
│           └── home/
└── core/designsystem/                    # заеднички дизајн систем (бои, типографија, компоненти)
designs/                                  # дизајни на екраните + лого
```

Архитектура: **MVVM** со слоеви `ui → domain ← data`. ViewModel-ите зависат само од интерфејсот
`AuthRepository`, а Firebase е скриен во `data`.

## Технологии и верзии

| | Верзија |
| --- | --- |
| Android Gradle Plugin | 9.5.3 (Gradle 9.6.0) |
| Kotlin | 2.5.0 |
| Compose BOM | 2026.09.00 (Material 3) |
| Navigation Compose | 2.10.2 |
| Lifecycle | 2.11.1 |
| Core Splashscreen | 1.2.0 |
| Firebase BOM | 35.3.0 (`firebase-auth`) |
| compileSdk / targetSdk / minSdk | 37 / 36 / 26 |
| JDK | 17+ |

## Покренување

1. Отворете ја папката `android/` во Android Studio.
2. **Firebase:** во [Firebase Console](https://console.firebase.google.com) направете проект →
   *Authentication → Sign-in method → Email/Password: Enable* → додадете Android апликација со
   package name `mk.ukim.finki.blizu` → преземете `google-services.json` и ставете го во `android/app/`.
   (Датотеката не се качува на GitHub. Без неа апликацијата се гради, но најавата јавува дека Firebase не е поставен.)
3. Run ▶ `app`.

## Лиценци

Фонтот Montserrat е под SIL Open Font License 1.1 ([`LICENSE-Montserrat-OFL.txt`](LICENSE-Montserrat-OFL.txt)).
Иконата „рака со срце“ е од Material Symbols Rounded (Apache License 2.0).
