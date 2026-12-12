# vardadieniai (OCaml)

Lithuanian name day calendar for OCaml: names by date, dates by name and the date in Lithuania. Data is embedded, no dependencies.

```
opam install vardadieniai
```

```ocaml
Vardadieniai.names_on 11 9          (* names on November 9 *)
Vardadieniai.days_for "azuolas"     (* days of Ąžuolas *)
Vardadieniai.format_date 11 9       (* "lapkričio 9 d." *)
```

The online calendar: [dovanasuvardu.lt/vardadieniai](https://dovanasuvardu.lt/vardadieniai/). Code – MIT, data – CC BY-SA 4.0 (source: Lithuanian Wikipedia, compiled by dovanasuvardu.lt).
