import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleExtensions
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleLibraries
import aurora.dreamiverse.sarga.gradle.plugin.dsl.GradleModuleCoordinate
import aurora.dreamiverse.sarga.gradle.plugin.dsl.TargetKind

plugins { id("aurora.dreamiverse.sarga") }

group = "artwork.thenali.components"
version = "1.0.0"

sarga {
    targets.register("components") {
        kind.set(TargetKind.LIBRARY)
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-entry-wall", "1.0.0"))
        providerClass.set("artwork.thenali.assemblies.entry_wall.EntryWallProvider")
        apiLibraries.add(GradleLibraries.project(":components:models:architecture:entries:entry-wall-shell", "components"))
        apiLibraries.add(GradleLibraries.project(":components:models:architecture:entries:entry-wall-trim", "components"))
        apiLibraries.add(GradleLibraries.project(":components:assemblies:architecture:entries:entry-door-portal", "components"))
        apiLibraries.add(GradleLibraries.project(":components:models:architecture:walls:wall-window-screen", "components"))
        apiLibraries.add(GradleLibraries.project(":components:models:architecture:walls:wall-mural-panel", "components"))
        apiLibraries.add(GradleLibraries.project(":components:models:architecture:walls:wall-frieze-register", "components"))
        extensions.add(GradleExtensions.project("artwork.thenali.assemblies.entry_wall.EntryWallLibrary",
            "artwork.thenali.court-entry-wall", "1.0.0"))
    }
}
