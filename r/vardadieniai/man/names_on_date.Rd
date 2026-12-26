\name{names_on_date}
\alias{names_on_date}
\title{Names celebrated on a date}
\usage{names_on_date(date = Sys.Date())}
\arguments{
\item{date}{A Date or a string in the format YYYY-MM-DD.}
}
\value{A character vector of names.}
\description{Names celebrated on a date (today by default). Data: \url{https://dovanasuvardu.lt/vardadieniai/}.}
\examples{
names_on_date("2026-03-04")
}
