library(vardadieniai)
stopifnot(length(names_on(1, 1)) > 0)
stopifnot(nrow(days_for("Kazimieras")) >= 1)
stopifnot(nrow(name_days()) == 3177)
