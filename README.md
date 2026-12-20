# Playlist Maker

Android-приложение для поиска треков в каталоге iTunes, сохранения избранного и создания плейлистов с обложками. Поиск передаёт текст запроса в iTunes. Данные библиотеки остаются на устройстве.

## Запуск

1. Выберите `feature/sprint-11` для варианта 2 или `feature/sprint-06` для промежуточного среза.
2. Откройте корень проекта в Android Studio Narwhal 2025.1.1 или новее. Установите SDK Platform 35 и Build Tools 35.0.0, выберите Gradle JDK 17 или 23.
3. Выполните Gradle Sync и запустите конфигурацию app на устройстве или эмуляторе Android 10 (API 29) или новее. Для поиска и загрузки обложек нужен интернет.

Из PowerShell в корне проекта выполните `.\gradlew.bat testDebugUnitTest assembleDebug`. В Linux и macOS используйте `./gradlew testDebugUnitTest assembleDebug`. Результат сборки находится в `app/build/outputs/apk/debug/app-debug.apk`.

## Технологии

Kotlin 2.2.0, Gradle 8.13, Android Gradle Plugin 8.11.1, compileSdk и targetSdk 35, minSdk 29. Интерфейс на Jetpack Compose и Material 3. Navigation Compose управляет переходами, Retrofit выполняет запросы, Room хранит библиотеку, Preferences DataStore сохраняет последние десять запросов.

## Проверка варианта 2

Создайте два плейлиста. Найдите трек, добавьте его в оба плейлиста и в избранное. Откройте первый плейлист и удерживайте строку трека. Экран остаётся открытым, количество треков уменьшается. Проверьте второй плейлист и избранное после перезапуска. Последняя ссылка на трек удаляется вместе с его записью в Room.

Контрольные списки находятся в [checklists](checklists/sprint-12.md).
