# FitTrack · Планировщик тренировок

Приложение на Kotlin и Jetpack Compose для одной тренировки. Выберите упражнение, чтобы прочитать инструкцию. Флажок отмечает выполненное задание. Счётчик хранит число подходов при повороте экрана. В справочнике девять упражнений с иллюстрациями.

## Запуск

Откройте корневую папку в Android Studio. Используйте JDK 17, Android SDK 34 и устройство с Android 8.0 или новее.

```sh
./gradlew assembleDebug
./gradlew testDebugUnitTest
./gradlew connectedDebugAndroidTest
```

UI-тесты рассчитаны на телефон в портретной ориентации. В GitHub Actions дополнительно проверяется переход к инструкции в широком окне. Архив FitTrack-results содержит снимки экрана, журнал FitLifecycle и результаты проверок.

## Структура

- [Data](app/src/main/java/ru/fittrack/data) загружает [три задания](app/src/main/assets/todos.json) и хранит отметки в памяти на время сеанса.
- [Domain](app/src/main/java/ru/fittrack/domain) определяет модель, интерфейс репозитория и операции чтения и переключения статуса.
- [Presentation](app/src/main/java/ru/fittrack/presentation) содержит ViewModel, экраны и тему Material 3.
- [Модульные тесты](app/src/test/java/ru/fittrack) и [проверки интерфейса](app/src/androidTest/java/ru/fittrack).

Шрифт Manrope распространяется по [SIL Open Font License](OFL.txt).
