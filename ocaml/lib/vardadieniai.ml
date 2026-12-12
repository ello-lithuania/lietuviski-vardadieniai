let homepage = "https://dovanasuvardu.lt/vardadieniai/"

let months_lt =
  [| "sausio"; "vasario"; "kovo"; "balandžio"; "gegužės"; "birželio"; "liepos";
     "rugpjūčio"; "rugsėjo"; "spalio"; "lapkričio"; "gruodžio" |]

let replacements =
  [ ("ą", "a"); ("Ą", "a"); ("č", "c"); ("Č", "c"); ("ę", "e"); ("Ę", "e");
    ("ė", "e"); ("Ė", "e"); ("į", "i"); ("Į", "i"); ("š", "s"); ("Š", "s");
    ("ų", "u"); ("Ų", "u"); ("ū", "u"); ("Ū", "u"); ("ž", "z"); ("Ž", "z") ]

let replace_all s sub by =
  let ls = String.length s and lsub = String.length sub in
  let b = Buffer.create ls in
  let rec go i =
    if i >= ls then ()
    else if i + lsub <= ls && String.sub s i lsub = sub then (
      Buffer.add_string b by;
      go (i + lsub))
    else (
      Buffer.add_char b s.[i];
      go (i + 1))
  in
  go 0;
  Buffer.contents b

let fold name =
  let s = String.trim name in
  let s = List.fold_left (fun acc (a, b) -> replace_all acc a b) s replacements in
  String.lowercase_ascii s

let names_on m d =
  let r = ref [] in
  Array.iter (fun (m', d', names) -> if m' = m && d' = d then r := names) Data.days;
  !r

let days_for name =
  let f = fold name in
  Array.fold_right
    (fun (m, d, names) acc ->
      if List.exists (fun n -> fold n = f) names then (m, d) :: acc else acc)
    Data.days []

let month m =
  Array.fold_right
    (fun (m', d, names) acc -> if m' = m then (d, names) :: acc else acc)
    Data.days []

let all_days () = Array.to_list Data.days

let format_date m d =
  if m < 1 || m > 12 then Printf.sprintf "%d-%d" m d
  else Printf.sprintf "%s %d d." months_lt.(m - 1) d

(* Civil date from days since 1970-01-01 (H. Hinnant's algorithm). *)
let civil_of_days z =
  let z = z + 719468 in
  let era = (if z >= 0 then z else z - 146096) / 146097 in
  let doe = z - (era * 146097) in
  let yoe = (doe - (doe / 1460) + (doe / 36524) - (doe / 146096)) / 365 in
  let y = yoe + (era * 400) in
  let doy = doe - ((365 * yoe) + (yoe / 4) - (yoe / 100)) in
  let mp = ((5 * doy) + 2) / 153 in
  let d = doy - (((153 * mp) + 2) / 5) + 1 in
  let m = if mp < 10 then mp + 3 else mp - 9 in
  ((if m <= 2 then y + 1 else y), m, d)

let days_of_civil y m d =
  let y = if m <= 2 then y - 1 else y in
  let era = (if y >= 0 then y else y - 399) / 400 in
  let yoe = y - (era * 400) in
  let mp = if m > 2 then m - 3 else m + 9 in
  let doy = (((153 * mp) + 2) / 5) + d - 1 in
  let doe = (yoe * 365) + (yoe / 4) - (yoe / 100) + doy in
  (era * 146097) + doe - 719468

(* Unix time of the last Sunday of the month at 01:00 UTC. *)
let last_sunday_1am y m =
  let last = days_of_civil y m 31 in
  let wd = (last + 4) mod 7 (* 0 = Sunday; 1970-01-01 was a Thursday *) in
  float_of_int (((last - wd) * 86400) + 3600)

let vilnius_date t =
  let day = int_of_float (Float.floor (t /. 86400.)) in
  let y, _, _ = civil_of_days day in
  let summer = t >= last_sunday_1am y 3 && t < last_sunday_1am y 10 in
  let local = t +. (if summer then 10800. else 7200.) in
  let _, m, d = civil_of_days (int_of_float (Float.floor (local /. 86400.))) in
  (m, d)
