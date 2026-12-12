# vardadieniai – Lithuanian name days for Swift (SwiftPM and CocoaPods)

Lithuanian name days (vardadieniai): the names celebrated on every day of the year, 366 days, 2 381 first names. The same data as the [Lithuanian name day calendar](https://dovanasuvardu.lt/vardadieniai/) by [Dovanos su vardu](https://dovanasuvardu.lt/).

## Install

```ruby
pod 'Vardadieniai', '~> 1.2.0'
```

or SwiftPM: `.package(url: "https://github.com/ello-lithuania/lietuviski-vardadieniai", from: "1.2.0")`.

## Usage

```swift
import Vardadieniai
Vardadieniai.names(month: 3, day: 4)   // names on 4 March
Vardadieniai.today()
Vardadieniai.days(for: "Kazimieras")
```

## Data

- 366 days (including 29 February), 3177 name–day pairs, 2381 different first names;
- within a day, the names listed by every checked calendar come first, rarer (mostly Baltic) names follow;
- names are in the nominative case, with Lithuanian letters (ą, č, ę, ė, į, š, ų, ū, ž).

Name days by month: [Sausio](https://dovanasuvardu.lt/vardadieniai-sausio/) · [Vasario](https://dovanasuvardu.lt/vardadieniai-vasario/) · [Kovo](https://dovanasuvardu.lt/vardadieniai-kovo/) · [Balandzio](https://dovanasuvardu.lt/vardadieniai-balandzio/) · [Geguzes](https://dovanasuvardu.lt/vardadieniai-geguzes/) · [Birzelio](https://dovanasuvardu.lt/vardadieniai-birzelio/) · [Liepos](https://dovanasuvardu.lt/vardadieniai-liepos/) · [Rugpjucio](https://dovanasuvardu.lt/vardadieniai-rugpjucio/) · [Rugsejo](https://dovanasuvardu.lt/vardadieniai-rugsejo/) · [Spalio](https://dovanasuvardu.lt/vardadieniai-spalio/) · [Lapkricio](https://dovanasuvardu.lt/vardadieniai-lapkricio/) · [Gruodzio](https://dovanasuvardu.lt/vardadieniai-gruodzio/).
Today's and tomorrow's name days: [dovanasuvardu.lt/vardadieniai-siandien](https://dovanasuvardu.lt/vardadieniai-siandien/).
Name day greetings: [sveikinimai su vardadieniu](https://dovanasuvardu.lt/sveikinimai-su-vardadieniu/).
Name day gifts with a name: [dovanos su vardu](https://dovanasuvardu.lt/parduotuve/).

## License

Code – MIT. Data – CC BY-SA 4.0, source: [Dovanos su vardu – Lietuvos vardadienių kalendorius](https://dovanasuvardu.lt/vardadieniai/).
