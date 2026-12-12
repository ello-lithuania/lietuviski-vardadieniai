# vardadieniai (Java)

Lithuanian name day calendar for Java 11+: names by date, dates by name and today's names in Europe/Vilnius time. Data is embedded, no dependencies.

```xml
<dependency>
  <groupId>io.github.ello-lithuania</groupId>
  <artifactId>vardadieniai</artifactId>
  <version>1.0.0</version>
</dependency>
```

```java
import lt.dovanasuvardu.vardadieniai.Vardadieniai;

Vardadieniai.namesOn(11, 9);     // names on November 9
Vardadieniai.daysFor("azuolas"); // days of Ąžuolas (case and diacritics ignored)
Vardadieniai.today();            // names celebrated today in Lithuania
```

The online calendar: [dovanasuvardu.lt/vardadieniai](https://dovanasuvardu.lt/vardadieniai/). Code – MIT, data – CC BY-SA 4.0 (source: Lithuanian Wikipedia, compiled by dovanasuvardu.lt).
