# Міста й пам'ятки

Android-путівник Україною на даних української Вікіпедії. Показує обласні центри й пам'ятки архітектури національного значення з фото й вступом до статті, шукає за назвою, знаходить статті про місця поруч і веде власну добірку, яка зберігається на пристрої.

Версія 1.0.0 (versionCode 1), minSdk 24, targetSdk 37.

## Скріншоти

| Каталог | Сторінка місця | Моя добірка |
|---|---|---|
| ![Каталог](docs/screenshots/1-catalog.png) | ![Сторінка місця](docs/screenshots/2-details.png) | ![Моя добірка](docs/screenshots/3-favorites.png) |

| Нічого не знайдено | Темна тема | Без мережі |
|---|---|---|
| ![Нічого не знайдено](docs/screenshots/4-search-empty.png) | ![Темна тема](docs/screenshots/5-details-dark.png) | ![Без мережі](docs/screenshots/6-offline-dark.png) |

Тексти для сторінки в магазині: [docs/store-listing.md](docs/store-listing.md).

## Екрани
1. **Каталог** — пошук, фільтри «Усі / Місто / Пам'ятка / Поруч», картки з фото, оновлення жестом.
2. **Сторінка місця** — фото, опис і вступ до статті, кнопка додавання до добірки.
3. **Моя добірка** — збережені місця, прибирання з можливістю повернути.
4. **Налаштування** — показувати чи ні опис на картках каталогу.

Кожен список має порожній стан, а мережеві помилки й відмова в дозволі на геолокацію показуються зрозумілим текстом із кнопкою повтору. У ландшафті нижня навігація перетворюється на бокову, а пошук переходить у верхню панель.

## Стек
- Kotlin 2.2, Jetpack Compose (BOM 2026.02), Material 3 із власною світлою й темною схемою
- Navigation Compose, ViewModel + StateFlow
- Retrofit 3 + kotlinx.serialization, OkHttp
- Coil 3 для зображень
- DataStore Preferences для добірки й налаштувань
- AndroidX SplashScreen, адаптивна іконка з монохромним шаром
- R8 для release-збірки

## Джерело даних
API української Вікіпедії, ключ не потрібен. Кожен запит іде із заголовком `User-Agent`, як того вимагає Вікіпедія.

- Список: `https://uk.wikipedia.org/w/rest.php/v1/search/page?q=incategory:"Обласні центри України"&limit=50`
  - «Місто» — `incategory:"Обласні центри України"`
  - «Пам'ятка» — `incategory:"Пам'ятки архітектури України національного значення"`
  - «Усі» — обидва запити паралельно
- Деталі за id: `https://uk.wikipedia.org/w/api.php?action=query&pageids=3624&prop=extracts|pageimages|description&exintro=1&explaintext=1&pithumbsize=960&format=json&formatversion=2`
- Поруч: `generator=geosearch` у радіусі 10 км від приблизного місцезнаходження.

## Як зібрати

### Debug
Потрібні Android Studio (або JDK 17+) і Android SDK 37.

```
./gradlew assembleDebug
```

Для debug-збірки в `local.properties` достатньо рядка, який Android Studio додає сама:

```
sdk.dir=C\:\\Users\\<ви>\\AppData\\Local\\Android\\Sdk
```

### Release
Release підписується власним ключем. Keystore і паролі зберігаються поза репозиторієм, а в `local.properties` (його ігнорує git) треба дописати чотири рядки:

```
release.storeFile=C\:/шлях/до/mista-pamyatky-release.jks
release.storePassword=<пароль сховища>
release.keyAlias=mista-pamyatky
release.keyPassword=<пароль ключа>
```

Якщо цих рядків немає, release збереться непідписаним.

Новий ключ (RSA 4096, строк дії 10 000 днів, тобто понад 27 років) створюється однією командою, яка працює і в PowerShell, і в bash. Запускайте її поза папкою проєкту, щоб keystore не опинився в репозиторії:

```
keytool -genkeypair -v -keystore mista-pamyatky-release.jks -storetype PKCS12 -alias mista-pamyatky -keyalg RSA -keysize 4096 -validity 10000
```

Збірка APK і AAB:

```
./gradlew assembleRelease bundleRelease
```

- APK: `app/build/outputs/apk/release/app-release.apk`
- AAB: `app/build/outputs/bundle/release/app-release.aab`
- Файл відповідності імен R8: `app/build/outputs/mapping/release/mapping.txt`. Зберігайте його разом з кожною випущеною версією: без нього стектрейс із release не прочитати.

## Зберігається локально
Добірка місць і налаштування показу опису на картках.
