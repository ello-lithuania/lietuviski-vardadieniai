import XCTest
@testable import Vardadieniai

final class VardadieniaiTests: XCTestCase {
    func testLookups() {
        XCTAssertEqual(Vardadieniai.calendar.count, 366)
        XCTAssertFalse(Vardadieniai.names(month: 1, day: 1).isEmpty)
        XCTAssertTrue(Vardadieniai.days(for: "Kazimieras").contains("03-04"))
    }
}
