(** Lithuanian name day calendar (vardadieniai).

    The names celebrated on each of the 366 days of the year, the days of a
    given name and the names celebrated today in Lithuania. The online
    calendar: {{:https://dovanasuvardu.lt/vardadieniai/}dovanasuvardu.lt/vardadieniai};
    the same data as CSV and JSON (CC BY-SA 4.0):
    {{:https://dovanasuvardu.lt/duomenys/vardadieniai.csv}vardadieniai.csv}. *)

val homepage : string
(** The online Lithuanian name day calendar. *)

val months_lt : string array
(** Lithuanian month names in the genitive case ([sausio] … [gruodžio]). *)

val fold : string -> string
(** Lowercases the name and removes Lithuanian diacritics
    ([fold "Ąžuolas" = "azuolas"]). *)

val names_on : int -> int -> string list
(** [names_on month day] are the names celebrated on that day,
    or [[]] for a date that is not in the calendar. *)

val days_for : string -> (int * int) list
(** [days_for name] are the [(month, day)] pairs of the name, in calendar
    order. Case and Lithuanian diacritics are ignored. *)

val month : int -> (int * string list) list
(** [month m] are all days of month [m] (1–12) with their names. *)

val all_days : unit -> (int * int * string list) list
(** All 366 days of the calendar (February 29 included). *)

val format_date : int -> int -> string
(** [format_date 11 9 = "lapkričio 9 d."]. *)

val vilnius_date : float -> int * int
(** [vilnius_date t] is the [(month, day)] in Lithuania (Europe/Vilnius,
    EU summer time rules) for the Unix time [t]. *)
