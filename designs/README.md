# Дизајни на екраните — Близу

Сите екрани го користат заедничкиот дизајн систем (`android/core/designsystem`): палета FINKI, фонт Montserrat,
минимална големина на контрола 56dp, SOS 72dp, светла и темна тема.

| # | Екран | Статус | Датотека |
| --- | --- | --- | --- |
| 0 | Системски splash (Android 12+) | ✅ имплементиран | [`screens/00-system-splash.png`](screens/00-system-splash.png) |
| 1 | Splash на апликацијата (Близу + лого ФИНКИ) | ✅ имплементиран | [`screens/01-splash.png`](screens/01-splash.png) |
| 2 | Најава (+ порака за грешка) | ✅ имплементиран | [`screens/02-login.png`](screens/02-login.png), [`screens/02b-login-error.png`](screens/02b-login-error.png) |
| 3 | Регистрација (+ валидација) | ✅ имплементиран | [`screens/03-register.png`](screens/03-register.png), [`screens/03b-register-validation.png`](screens/03b-register-validation.png) |
| 4 | Почетен екран (плочки, SOS, одјава) | ✅ имплементиран | [`screens/04-home.png`](screens/04-home.png) |
| 5 | Заборавена лозинка | 🎨 дизајн | [`mockups/05-forgot-password.svg`](mockups/05-forgot-password.svg) |
| 6 | Профил | 🎨 дизајн | [`mockups/06-profile.svg`](mockups/06-profile.svg) |
| 7 | Уреди профил | ⏳ следно | — |
| 8 | Поставки (тема, големина на фонт) | ⏳ следно | — |

**Покриеност:** 7 од 9 екрани имаат дизајн (≈ 78 %).

Логото и иконите се во [`brand/`](brand/).
