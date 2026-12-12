name 'vardadieniai'
maintainer 'Dovanos su vardu'
maintainer_email 'labas@dovanasuvardu.lt'
license 'MIT'
description 'Installs the Lithuanian name day calendar (vardadieniai) as JSON and CSV files'
version '1.2.0'
chef_version '>= 15.0'
source_url 'https://github.com/ello-lithuania/lietuviski-vardadieniai'
issues_url 'https://github.com/ello-lithuania/lietuviski-vardadieniai/issues'

%w(ubuntu debian redhat centos almalinux rocky amazon fedora mac_os_x windows).each do |os|
  supports os
end
