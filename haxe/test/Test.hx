import vardadieniai.Vardadieniai;

class Test {
	static function main() {
		if (Vardadieniai.namesOn(1, 1).length == 0) throw "names_on";
		if (Vardadieniai.daysFor("Kazimieras").indexOf("03-04") < 0) throw "days_for";
		trace("ok " + Vardadieniai.today().length);
	}
}
