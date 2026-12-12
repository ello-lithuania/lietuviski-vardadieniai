# Installs vardadieniai.json, vardai.json and vardadieniai.csv into node['vardadieniai']['dir'].
directory node['vardadieniai']['dir'] do
  recursive true
end

%w(vardadieniai.json vardai.json vardadieniai.csv).each do |f|
  cookbook_file ::File.join(node['vardadieniai']['dir'], f) do
    source f
    mode '0644' unless platform?('windows')
  end
end
