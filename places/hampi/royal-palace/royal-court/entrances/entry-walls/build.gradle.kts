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
        apiLibraries.add(GradleLibraries.project(":places:hampi:royal-palace:royal-court:entrances:entry-wall", "components"))
    }
}
