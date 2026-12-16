# Svenski – rozbudowana aplikacja do nauki szwedzkiego

## Co zawiera wersja 2.0
- ponad 100 haseł startowych: szwedzki codzienny, środowisko pracy, inżynieria, nauki ścisłe i potoczna mowa;
- fiszki z tłumaczeniem i orientacyjną wymową zapisaną polskimi literami;
- odsłuch przez Android Text-to-Speech z językiem `sv-SE`;
- tryb testu wielokrotnego wyboru z punktami XP;
- system powtórek: po oznaczeniu „Znam” karta wraca po 3 dniach, a „Powtórz” ustawia ją ponownie po 10 minutach;
- pasek opanowania, poziomy, osiągnięcia, seria dni nauki;
- zapis lokalny postępu, XP, serii i terminów powtórek;
- słownik do przeglądania i odsłuchiwania wszystkich haseł.

## Budowanie APK
W tym środowisku nie ma Android SDK ani Gradle, dlatego przekazuję kompletny projekt źródłowy, a nie skompilowany APK.

1. Zainstaluj Android Studio i Android SDK 35.
2. Rozpakuj ZIP i otwórz folder `SvenskiFiszki` w Android Studio.
3. Poczekaj na synchronizację Gradle.
4. Wybierz **Build → Build Bundle(s) / APK(s) → Build APK(s)**.
5. Plik debug APK będzie w `app/build/outputs/apk/debug/app-debug.apk`.
6. Przenieś go na telefon i uruchom instalację. Jeśli Android zapyta, zezwól na instalowanie z danego źródła.

## Wymowa i zawartość
Audio korzysta z głosu szwedzkiego `sv-SE` dostępnego w systemie Android. Jeśli go nie ma, doinstaluj szwedzki głos w ustawieniach syntezy mowy. Zapis polskimi literami jest tylko przybliżeniem — nie oddaje w pełni szwedzkich samogłosek, długości głosek ani akcentu tonalnego.

Hasła są dobrane pod współczesny szwedzki używany w Szwecji. Terminy specjalistyczne mogą zależeć od branży i kontekstu; warto uczyć się ich również w zdaniach i dokumentacji technicznej.

## Ważne ograniczenia
- Postęp jest lokalny na urządzeniu, bez konta i synchronizacji.
- System powtórek jest prostym harmonogramem opartym o interwały, a nie pełnym algorytmem adaptacyjnym.
- Seria dni nauki nalicza się przy pierwszej zdobytej tego dnia nagrodzie XP.
- Projekt wymaga kompilacji w Android Studio; nie został tutaj uruchomiony na fizycznym telefonie.
