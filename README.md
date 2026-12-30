# Опера

Учебная модель театра на Java 21. Точка входа — `ru.yandex.practicum.theatre.Theatre`.

Классы `Actor` и `Director` наследуют общие данные человека от `Person`.
Классы `Opera` и `Ballet` наследуют музыкальные признаки от `MusicalShow`,
а общие данные постановки и работу с актёрами — от `Show`.

`Theatre.main` создаёт три постановки, распределяет актёров, проверяет повторное
добавление, заменяет актёра, показывает сообщение об отсутствующей фамилии
и печатает либретто оперы и балета.

В IntelliJ IDEA откройте папку проекта, выберите JDK 21, отметьте `src` как
Sources Root и запустите `Theatre.main`.

Запуск из PowerShell:

```powershell
$sources = Get-ChildItem src -Recurse -Filter *.java | ForEach-Object FullName
javac --release 21 -encoding UTF-8 -d bin $sources
java -Dfile.encoding=UTF-8 -cp bin ru.yandex.practicum.theatre.Theatre
```
