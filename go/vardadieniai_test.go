package vardadieniai

import (
	"slices"
	"testing"
)

func TestCalendar(t *testing.T) {
	if n := len(Days()); n != 366 {
		t.Fatalf("days = %d, want 366", n)
	}
	want := []int{31, 29, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31}
	for m := 1; m <= 12; m++ {
		if n := len(Month(m)); n != want[m-1] {
			t.Errorf("month %d has %d days, want %d", m, n, want[m-1])
		}
	}
}

func TestLookups(t *testing.T) {
	if !slices.Contains(NamesOn(11, 9), "Teodoras") {
		t.Error("Teodoras not on November 9")
	}
	if NamesOn(2, 30) != nil {
		t.Error("February 30 should be empty")
	}
	if !slices.Contains(DaysFor("TEODORAS"), Day{11, 9}) {
		t.Error("DaysFor(TEODORAS) misses November 9")
	}
	if DaysFor("nera-tokio-vardo") != nil {
		t.Error("unknown name should have no days")
	}
	if got := Fold(" Ąžuolas "); got != "azuolas" {
		t.Errorf("Fold = %q", got)
	}
	if got := FormatDate(1, 1); got != "sausio 1 d." {
		t.Errorf("FormatDate = %q", got)
	}
	if got := (Day{11, 9}).String(); got != "lapkričio 9 d." {
		t.Errorf("Day.String = %q", got)
	}
	if len(Today()) == 0 || len(Tomorrow()) == 0 {
		t.Error("today or tomorrow has no names")
	}
}
