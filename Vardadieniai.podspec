Pod::Spec.new do |s|
  s.name          = 'Vardadieniai'
  s.version       = '1.2.0'
  s.summary       = 'Lithuanian name days: the names celebrated on every day of the year.'
  s.description   = <<-DESC
    Lithuanian name day calendar (vardadieniai) for iOS and macOS apps: 366 days including
    29 February and 2 381 first names, lookups by date and by name. No dependencies. The same
    data as the name day calendar at dovanasuvardu.lt/vardadieniai.
  DESC
  s.homepage      = 'https://dovanasuvardu.lt/vardadieniai/'
  s.license       = { :type => 'MIT', :file => 'LICENSE' }
  s.author        = { 'Dovanos su vardu' => 'labas@dovanasuvardu.lt' }
  s.source        = { :git => 'https://github.com/ello-lithuania/lietuviski-vardadieniai.git', :tag => "swift-v#{s.version}" }
  s.swift_versions = ['5.0']
  s.ios.deployment_target = '13.0'
  s.osx.deployment_target = '10.15'
  s.source_files  = 'swift/Sources/Vardadieniai/**/*.swift'
end
