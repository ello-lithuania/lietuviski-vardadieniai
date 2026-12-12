package vardadieniai_test

import (
	"fmt"

	"github.com/ello-lithuania/lietuviski-vardadieniai/go"
)

func ExampleDaysFor() {
	for _, d := range vardadieniai.DaysFor("teodoras") {
		if d == (vardadieniai.Day{Month: 11, Day: 9}) {
			fmt.Println(d)
		}
	}
	// Output: lapkričio 9 d.
}
