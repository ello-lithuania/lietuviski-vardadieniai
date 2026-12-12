let check name cond = if not cond then failwith ("test failed: " ^ name)

let () =
  let open Vardadieniai in
  check "366 days" (List.length (all_days ()) = 366);
  List.iteri
    (fun i n -> check ("month " ^ string_of_int (i + 1)) (List.length (month (i + 1)) = n))
    [ 31; 29; 31; 30; 31; 30; 31; 31; 30; 31; 30; 31 ];
  check "Teodoras" (List.mem "Teodoras" (names_on 11 9));
  check "Feb 30" (names_on 2 30 = []);
  check "days_for" (List.mem (11, 9) (days_for "TEODORAS"));
  check "unknown" (days_for "nera-tokio-vardo" = []);
  check "fold" (fold " Ąžuolas " = "azuolas");
  check "format" (format_date 1 1 = "sausio 1 d.");
  (* 2026-07-01 00:30 Vilnius = 2026-06-30 21:30 UTC (summer time) *)
  check "summer" (vilnius_date 1782855000. = (7, 1));
  (* 2026-01-01 01:30 Vilnius = 2025-12-31 23:30 UTC (winter time) *)
  check "winter" (vilnius_date 1767223800. = (1, 1));
  print_endline "ok"
