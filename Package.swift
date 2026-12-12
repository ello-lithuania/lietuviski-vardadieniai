// swift-tools-version:5.5
import PackageDescription

let package = Package(
    name: "Vardadieniai",
    products: [.library(name: "Vardadieniai", targets: ["Vardadieniai"])],
    targets: [
        .target(name: "Vardadieniai", path: "swift/Sources/Vardadieniai"),
        .testTarget(name: "VardadieniaiTests", dependencies: ["Vardadieniai"], path: "swift/Tests/VardadieniaiTests"),
    ]
)
