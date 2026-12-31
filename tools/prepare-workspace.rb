require "fileutils"
require "tempfile"
require "yaml"

mode, directory = ARGV
abort "Usage: ruby tools/prepare-workspace.rb <run|presentation> <workspace-directory>" unless
  ARGV.size == 2 && %w[run presentation].include?(mode)

checkout = File.realpath("..", __dir__)
workspace = File.realpath(directory)
if workspace == checkout || workspace.start_with?(checkout + "/")
  abort "Choose a workspace directory outside the Tenali checkout."
end

def sync(*arguments)
  abort "Could not prepare the Tenali workspace." unless system("rsync", "-a", *arguments)
end

if mode == "run"
  project = File.join(workspace, "project")
  FileUtils.mkdir_p(project)
  root_files = %w[
    settings.gradle.kts build.gradle.kts gradle.properties settings-gradle.lockfile
    gradlew gradlew.bat sarga.build.json sarga.project.json sarga.run.json
  ]
  sync(*root_files.map { |name| File.join(checkout, name) }, project + "/")
  %w[components assemblies scenes shared tools gradle].each do |owner|
    sync("--delete", "--exclude=storyboards/", "--exclude=build/", "--exclude=.gradle/",
         "--exclude=.sarga-local/", "--exclude=.DS_Store",
         File.join(checkout, owner) + "/", File.join(project, owner) + "/")
  end
  FileUtils.mkdir_p([File.join(project, "build", "royal-court"), File.join(project, "video")])
  puts project
else
  project = File.join(workspace, "presentation")
  destination = File.join(project, "src", "main", "storyboards")
  FileUtils.mkdir_p(destination)
  catalogues = Dir.chdir(checkout) do
    Dir.glob("{components,assemblies,scenes}/**/storyboards/library.yaml").sort
  end
  modules = {}
  boards = []
  library = nil
  Tempfile.create("tenali-storyboards") do |sources|
    catalogues.each do |path|
      owner = File.dirname(path)
      catalogue = YAML.safe_load(File.read(File.join(checkout, path)))
      library ||= catalogue.fetch("library")
      catalogue.fetch("modules").each { |entry| modules[entry.fetch("id")] = entry }
      catalogue.fetch("boards").each do |board|
        boards << board.merge("document" => File.join(owner, board.fetch("document")))
      end
      sources.puts(owner + "/")
    end
    sources.flush
    sync("-r", "--delete", "--files-from=#{sources.path}",
         "--exclude=library.yaml", "--exclude=.DS_Store", checkout + "/", destination + "/")
  end
  File.write(File.join(destination, "library.yaml"), YAML.dump(
    "schemaVersion" => 2, "library" => library, "modules" => modules.values, "boards" => boards
  ))
  puts project
end
