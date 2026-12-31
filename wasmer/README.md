# vardadieniai

An offline calendar of Lithuanian name days (*vardadieniai*) for the command line. Look up a date, a name or a whole month.

```
$ vardadieniai 11-09
lapkričio 9 d.: Dargintas, Estela, Skirtautė, Teodoras, Aurelijus, Paulina, Dargis, Stela
$ vardadieniai --vardas azuolas
azuolas vardadienį švenčia: birželio 2 d.
```

- No arguments: today and tomorrow in Lithuanian time.
- `MM-DD`: the names of one day.
- `--vardas NAME`: the dates of a name. Letters with or without diacritics give the same result.
- `--menuo 1-12`: a whole month.
- `--json`: output for scripts.

The output is in Lithuanian.

## Run

```
wasmer run ello-lithuania/vardadieniai -- 11-09
```

The tool is a few plain Python files that run on the `python/python` package. It has no other dependencies and needs no network.

## Data

The calendar comes from the Lithuanian Wikipedia and is licensed under CC BY-SA 4.0. The code is under the MIT licence.

Source: https://github.com/ello-lithuania/lietuviski-vardadieniai

Made for [dovanasuvardu.lt](https://dovanasuvardu.lt/vardadieniai/), a Lithuanian shop for personalised gifts, where the same calendar can be searched and printed.
