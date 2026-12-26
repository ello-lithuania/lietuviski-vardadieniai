# vardadieniai – Lithuanian name days for R

Lithuanian name days (vardadieniai): the names celebrated on every day of the year, 366 days, 2 381 first names. The same data as the [Lithuanian name day calendar](https://dovanasuvardu.lt/vardadieniai/) by [Dovanos su vardu](https://dovanasuvardu.lt/).

## Install

```r
install.packages("vardadieniai", repos = c("https://ello-lithuania.r-universe.dev", "https://cloud.r-project.org"))
```

## Usage

```r
library(vardadieniai)
names_on(3, 4)          # names on 4 March
names_on_date()         # today
days_for("Kazimieras")  # when is the name day
```

## Data

- 366 days (including 29 February), 3177 name–day pairs, 2381 different first names;
- within a day, the names listed by every checked calendar come first, rarer (mostly Baltic) names follow;
- names are in the nominative case, with Lithuanian letters (ą, č, ę, ė, į, š, ų, ū, ž).

## License

CC BY-SA 4.0. Source of the names: Lithuanian Wikipedia, compiled by [dovanasuvardu.lt](https://dovanasuvardu.lt/vardadieniai/).
