// Package vardadieniai is the Lithuanian name day calendar (vardadieniai):
// the names celebrated on each of the 366 days of the year, the days of a
// given name, and the names celebrated today in Lithuania.
//
// The calendar with all twelve months, today's names and greetings is published
// at https://dovanasuvardu.lt/vardadieniai/ and the names of the day at
// https://dovanasuvardu.lt/vardadieniai-siandien/.
//
// The same data as CSV and JSON (CC BY-SA 4.0) is available at
// https://dovanasuvardu.lt/duomenys/vardadieniai.csv and
// https://dovanasuvardu.lt/duomenys/vardadieniai.json.
//
// Example:
//
//	names := vardadieniai.NamesOn(11, 9)        // [... Teodoras ...]
//	days := vardadieniai.DaysFor("azuolas")     // case and diacritics are ignored
//	fmt.Println(vardadieniai.FormatDate(11, 9)) // lapkričio 9 d.
//	fmt.Println(vardadieniai.Today())
package vardadieniai

import (
	_ "embed"
	"encoding/json"
	"fmt"
	"sort"
	"strings"
	"time"
	_ "time/tzdata"
)

// Homepage is the online Lithuanian name day calendar.
const Homepage = "https://dovanasuvardu.lt/vardadieniai/"

// MonthsLT are the Lithuanian month names in the genitive case (sausio … gruodžio).
var MonthsLT = [12]string{"sausio", "vasario", "kovo", "balandžio", "gegužės", "birželio",
	"liepos", "rugpjūčio", "rugsėjo", "spalio", "lapkričio", "gruodžio"}

// Day is a calendar day (Month 1–12, Day 1–31).
type Day struct {
	Month int
	Day   int
}

// String returns the Lithuanian date label, e.g. "lapkričio 9 d.".
func (d Day) String() string { return FormatDate(d.Month, d.Day) }

//go:embed vardadieniai.json
var raw []byte

var (
	byDay  map[Day][]string
	days   []Day
	byName map[string][]Day
)

func init() {
	var m map[string][]string
	if err := json.Unmarshal(raw, &m); err != nil {
		panic("vardadieniai: " + err.Error())
	}
	byDay = make(map[Day][]string, len(m))
	byName = make(map[string][]Day)
	for k, names := range m {
		var d Day
		if _, err := fmt.Sscanf(k, "%d-%d", &d.Month, &d.Day); err != nil {
			panic("vardadieniai: bad key " + k)
		}
		byDay[d] = names
		days = append(days, d)
	}
	sort.Slice(days, func(i, j int) bool {
		if days[i].Month != days[j].Month {
			return days[i].Month < days[j].Month
		}
		return days[i].Day < days[j].Day
	})
	for _, d := range days {
		for _, n := range byDay[d] {
			f := Fold(n)
			byName[f] = append(byName[f], d)
		}
	}
}

var folder = strings.NewReplacer(
	"ą", "a", "à", "a", "á", "a", "â", "a", "ä", "a", "ã", "a", "å", "a", "ā", "a",
	"č", "c", "ç", "c", "ć", "c",
	"ę", "e", "ė", "e", "è", "e", "é", "e", "ê", "e", "ë", "e", "ē", "e",
	"į", "i", "ì", "i", "í", "i", "î", "i", "ï", "i", "ī", "i",
	"š", "s", "ś", "s",
	"ų", "u", "ū", "u", "ù", "u", "ú", "u", "û", "u", "ü", "u",
	"ž", "z", "ź", "z", "ż", "z",
	"ò", "o", "ó", "o", "ô", "o", "ö", "o", "õ", "o", "ō", "o",
	"ñ", "n", "ń", "n", "ł", "l",
)

// Fold lowercases the text and removes Lithuanian diacritics ("Ąžuolas" -> "azuolas").
func Fold(text string) string {
	return folder.Replace(strings.ToLower(strings.TrimSpace(text)))
}

// NamesOn returns the names celebrated on the given day (month 1–12, day 1–31),
// or nil for a date that is not in the calendar.
func NamesOn(month, day int) []string {
	return append([]string(nil), byDay[Day{month, day}]...)
}

// DaysFor returns the days on which the name is celebrated. Case and diacritics
// are ignored, so "azuolas" finds Ąžuolas.
func DaysFor(name string) []Day {
	return append([]Day(nil), byName[Fold(name)]...)
}

// Month returns all days of a month (1–12) in calendar order.
func Month(month int) []Day {
	var out []Day
	for _, d := range days {
		if d.Month == month {
			out = append(out, d)
		}
	}
	return out
}

// Days returns all 366 days of the calendar in order (February 29 included).
func Days() []Day { return append([]Day(nil), days...) }

func vilniusNow() time.Time {
	loc, err := time.LoadLocation("Europe/Vilnius")
	if err != nil {
		return time.Now().UTC()
	}
	return time.Now().In(loc)
}

// Today returns the names celebrated today in Lithuania (Europe/Vilnius time).
func Today() []string {
	t := vilniusNow()
	return NamesOn(int(t.Month()), t.Day())
}

// Tomorrow returns the names celebrated tomorrow in Lithuania.
func Tomorrow() []string {
	t := vilniusNow().AddDate(0, 0, 1)
	return NamesOn(int(t.Month()), t.Day())
}

// FormatDate returns the Lithuanian date label, e.g. FormatDate(11, 9) = "lapkričio 9 d.".
func FormatDate(month, day int) string {
	if month < 1 || month > 12 {
		return fmt.Sprintf("%d-%d", month, day)
	}
	return fmt.Sprintf("%s %d d.", MonthsLT[month-1], day)
}
