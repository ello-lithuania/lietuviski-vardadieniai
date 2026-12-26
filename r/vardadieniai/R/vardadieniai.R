# Lithuanian name days. Source of the names: Lithuanian Wikipedia, compiled by
# https://dovanasuvardu.lt/vardadieniai/ (CC BY-SA 4.0)

.vd <- new.env(parent = emptyenv())

name_days <- function() {
  if (is.null(.vd$data)) {
    f <- system.file("extdata", "vardadieniai.csv", package = "vardadieniai")
    .vd$data <- read.csv(f, encoding = "UTF-8", stringsAsFactors = FALSE,
                         colClasses = c("character", "integer", "integer", "character"))
  }
  .vd$data
}

names_on <- function(month, day) {
  d <- name_days()
  d$vardas[d$menuo == as.integer(month) & d$diena == as.integer(day)]
}

names_on_date <- function(date = Sys.Date()) {
  date <- as.Date(date)
  names_on(as.integer(format(date, "%m")), as.integer(format(date, "%d")))
}

days_for <- function(name) {
  d <- name_days()
  out <- d[d$vardas == name, c("menuo", "diena")]
  rownames(out) <- NULL
  out
}
