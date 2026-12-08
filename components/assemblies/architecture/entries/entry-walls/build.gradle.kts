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
        libraryCoordinate.set(GradleModuleCoordinate("artwork.thenali.components", "court-entry-walls", "1.0.0"))
        providerClass.set("artwork.thenali.assemblies.entry_walls.EntryWallsProvider")
        apiLibraries.add(GradleLibraries.project(":components:assemblies:architecture:entries:entry-wall", "components"))
        extensions.add(GradleExtensions.project("artwork.thenali.assemblies.entry_walls.EntryWallsLibrary",
            "artwork.thenali.court-entry-walls", "1.0.0"))
    }
}
