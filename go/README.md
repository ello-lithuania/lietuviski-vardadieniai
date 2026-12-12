# vardadieniai (Go)

Lithuanian name day calendar for Go: names by date, dates by name and today's names in Europe/Vilnius time. Data is embedded, no network access.

```sh
go get github.com/ello-lithuania/lietuviski-vardadieniai/go
```

```go
import "github.com/ello-lithuania/lietuviski-vardadieniai/go"

vardadieniai.NamesOn(11, 9)    // names on November 9
vardadieniai.DaysFor("azuolas") // days of Ąžuolas (case and diacritics ignored)
vardadieniai.Today()            // names celebrated today in Lithuania
```

The online calendar: [dovanasuvardu.lt/vardadieniai](https://dovanasuvardu.lt/vardadieniai/). Code – MIT, data – CC BY-SA 4.0 (source: Lithuanian Wikipedia, compiled by dovanasuvardu.lt).
